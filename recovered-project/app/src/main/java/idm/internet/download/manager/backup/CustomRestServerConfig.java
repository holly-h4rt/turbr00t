package idm.internet.download.manager.backup;

import android.text.TextUtils;
import android.util.Patterns;
import i.f30;
import java.net.URI;
import java.net.URISyntaxException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class CustomRestServerConfig {
    static final long TOKEN_EXPIRY_MARGIN_SECONDS = 60;
    private String apiBaseUrl = "";
    private String apiPrefix = "";
    private transient String cachedToken;
    private String password;
    private transient long tokenExpiresAt;
    private String username;

    public String buildUrl(String str) {
        String str2 = this.apiBaseUrl;
        if (str2.endsWith("/")) {
            str2 = f30.m5277(1, 0, str2);
        }
        String apiPrefix = getApiPrefix();
        if (!apiPrefix.isEmpty() && !apiPrefix.startsWith("/")) {
            apiPrefix = "/".concat(apiPrefix);
        }
        if (apiPrefix.endsWith("/")) {
            apiPrefix = f30.m5277(1, 0, apiPrefix);
        }
        if (str != null && !str.startsWith("/")) {
            str = "/".concat(str);
        }
        StringBuilder m5294 = f30.m5294(str2, apiPrefix);
        if (str == null) {
            str = "";
        }
        m5294.append(str);
        return m5294.toString();
    }

    public synchronized void clearToken() {
        this.cachedToken = null;
        this.tokenExpiresAt = 0L;
    }

    public String getApiBaseUrl() {
        return this.apiBaseUrl;
    }

    public String getApiPrefix() {
        String str = this.apiPrefix;
        return str == null ? "" : str;
    }

    public synchronized String getCachedToken() {
        return this.cachedToken;
    }

    public String getPassword() {
        return this.password;
    }

    public synchronized long getTokenExpiresAt() {
        return this.tokenExpiresAt;
    }

    public String getUsername() {
        return this.username;
    }

    public synchronized boolean isTokenValid() {
        return isTokenValidFor(TOKEN_EXPIRY_MARGIN_SECONDS);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [int, boolean] */
    public synchronized boolean isTokenValidFor(long j) {
        String str = this.cachedToken;
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (this.tokenExpiresAt == 0) {
            return true;
        }
        return ((System.currentTimeMillis() / 1000) > (this.tokenExpiresAt - j) ? 1 : ((System.currentTimeMillis() / 1000) == (this.tokenExpiresAt - j) ? 0 : -1)) >>> 31;
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.apiBaseUrl)) {
            try {
                URI parseServerAuthority = new URI(this.apiBaseUrl).parseServerAuthority();
                String host = parseServerAuthority.getHost();
                if (!TextUtils.isEmpty(host) && parseServerAuthority.getRawUserInfo() == null && parseServerAuthority.getRawQuery() == null && parseServerAuthority.getRawFragment() == null && parseServerAuthority.getPort() >= -1 && parseServerAuthority.getPort() <= 65535) {
                    if ("https".equalsIgnoreCase(parseServerAuthority.getScheme())) {
                        return true;
                    }
                    if ("http".equalsIgnoreCase(parseServerAuthority.getScheme())) {
                        if ("localhost".equalsIgnoreCase(host) || "127.0.0.1".equals(host) || "10.0.2.2".equals(host)) {
                            return true;
                        }
                        if (host.startsWith("192.168.")) {
                            if (Patterns.IP_ADDRESS.matcher(host).matches()) {
                                return true;
                            }
                        }
                    }
                }
            } catch (URISyntaxException unused) {
            }
        }
        return false;
    }

    public boolean requiresAuth() {
        String str;
        String str2 = this.username;
        return ((str2 == null || str2.isEmpty()) && ((str = this.password) == null || str.isEmpty())) ? false : true;
    }

    public void setApiBaseUrl(String str) {
        this.apiBaseUrl = str;
    }

    public void setApiPrefix(String str) {
        this.apiPrefix = str;
    }

    public synchronized void setCachedToken(String str) {
        this.cachedToken = str;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public synchronized void setTokenExpiresAt(long j) {
        this.tokenExpiresAt = j;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
