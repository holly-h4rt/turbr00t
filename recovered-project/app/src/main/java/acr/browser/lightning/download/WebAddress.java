package acr.browser.lightning.download;

import i.f30;
import i.jk;
import i.vs1;
import i.zw1;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class WebAddress {
    private static final int MATCH_GROUP_AUTHORITY = 2;
    private static final int MATCH_GROUP_HOST = 3;
    private static final int MATCH_GROUP_PATH = 5;
    private static final int MATCH_GROUP_PORT = 4;
    private static final int MATCH_GROUP_SCHEME = 1;
    private static final Pattern sAddressPattern = Pattern.compile("(?:(http|https|file)://)?(?:([-A-Za-z0-9$_.+!*'(),;?&=]+(?::[-A-Za-z0-9$_.+!*'(),;?&=]+)?)@)?([a-zA-Z0-9 -\ud7ff豈-﷏ﷰ-\uffef%_-][a-zA-Z0-9 -\ud7ff豈-﷏ﷰ-\uffef%_\\.-]*|\\[[0-9a-fA-F:\\.]+\\])?(?::([0-9]*))?(/?[^#]*)?.*", 2);
    private String mAuthInfo;
    private String mHost;
    private String mPath;
    private int mPort;
    private String mScheme;

    public WebAddress(String str) {
        String str2;
        if (str == null) {
            jk.m6316("address can't be null");
            throw null;
        }
        this.mScheme = "";
        this.mHost = "";
        this.mPort = -1;
        this.mPath = "/";
        this.mAuthInfo = "";
        Matcher matcher = sAddressPattern.matcher(str);
        if (!matcher.matches()) {
            jk.m6316(f30.m5288("Parsing of address '", str, "' failed"));
            throw null;
        }
        String group = matcher.group(1);
        if (group != null) {
            this.mScheme = group.toLowerCase(Locale.ROOT);
        }
        String group2 = matcher.group(2);
        if (group2 != null) {
            this.mAuthInfo = group2;
        }
        String group3 = matcher.group(3);
        if (group3 != null) {
            this.mHost = group3;
        }
        String group4 = matcher.group(4);
        if (group4 != null && !group4.isEmpty()) {
            try {
                this.mPort = Integer.parseInt(group4);
            } catch (NumberFormatException e) {
                jk.m6320("Parsing of port number failed", e);
                throw null;
            }
        }
        String group5 = matcher.group(5);
        if (group5 != null && !group5.isEmpty()) {
            this.mPath = group5.charAt(0) != '/' ? "/".concat(group5) : group5;
        }
        if (this.mPort == 443 && (str2 = this.mScheme) != null && str2.isEmpty()) {
            this.mScheme = "https";
        } else if (this.mPort == -1) {
            if ("https".equals(this.mScheme)) {
                this.mPort = 443;
            } else {
                this.mPort = 80;
            }
        }
        String str3 = this.mScheme;
        if (str3 == null || !str3.isEmpty()) {
            return;
        }
        this.mScheme = "http";
    }

    public String getAuthInfo() {
        return this.mAuthInfo;
    }

    public String getHost() {
        return this.mHost;
    }

    public String getPath() {
        return this.mPath;
    }

    public int getPort() {
        return this.mPort;
    }

    public String getScheme() {
        return this.mScheme;
    }

    public void setAuthInfo(String str) {
        this.mAuthInfo = str;
    }

    public void setHost(String str) {
        this.mHost = str;
    }

    public void setPath(String str) {
        this.mPath = str;
    }

    public void setPort(int i2) {
        this.mPort = i2;
    }

    public void setScheme(String str) {
        this.mScheme = str;
    }

    public String toString() {
        String str;
        if ((this.mPort == 443 || !"https".equals(this.mScheme)) && (this.mPort == 80 || !"http".equals(this.mScheme))) {
            str = "";
        } else {
            str = ":" + Integer.toString(this.mPort);
        }
        String m10446 = this.mAuthInfo.isEmpty() ? "" : zw1.m10446(new StringBuilder(), this.mAuthInfo, '@');
        StringBuilder sb = new StringBuilder();
        vs1.m9756(sb, this.mScheme, "://", m10446);
        sb.append(this.mHost);
        sb.append(str);
        sb.append(this.mPath);
        return sb.toString();
    }
}
