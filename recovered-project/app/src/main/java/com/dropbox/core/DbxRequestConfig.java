package com.dropbox.core;

import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.http.StandardHttpRequestor;
import i.jk;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxRequestConfig {
    private final String clientIdentifier;
    private final HttpRequestor httpRequestor;
    private final int maxRetries;
    private final String userLocale;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Builder {
        private final String clientIdentifier;
        private HttpRequestor httpRequestor;
        private int maxRetries;
        private String userLocale;

        private Builder(String str) {
            this.clientIdentifier = str;
            this.userLocale = null;
            this.httpRequestor = StandardHttpRequestor.INSTANCE;
            this.maxRetries = 0;
        }

        private Builder(String str, String str2, HttpRequestor httpRequestor, int i2) {
            this.clientIdentifier = str;
            this.userLocale = str2;
            this.httpRequestor = httpRequestor;
            this.maxRetries = i2;
        }

        public DbxRequestConfig build() {
            return new DbxRequestConfig(this.clientIdentifier, this.userLocale, this.httpRequestor, this.maxRetries);
        }

        public Builder withAutoRetryDisabled() {
            this.maxRetries = 0;
            return this;
        }

        public Builder withAutoRetryEnabled() {
            return withAutoRetryEnabled(3);
        }

        public Builder withAutoRetryEnabled(int i2) {
            if (i2 > 0) {
                this.maxRetries = i2;
                return this;
            }
            jk.m6316("maxRetries must be positive");
            return null;
        }

        public Builder withHttpRequestor(HttpRequestor httpRequestor) {
            if (httpRequestor != null) {
                this.httpRequestor = httpRequestor;
                return this;
            }
            jk.m6313("httpRequestor");
            return null;
        }

        public Builder withUserLocale(String str) {
            this.userLocale = str;
            return this;
        }

        public Builder withUserLocaleFrom(Locale locale) {
            this.userLocale = DbxRequestConfig.toLanguageTag(locale);
            return this;
        }

        public Builder withUserLocaleFromPreferences() {
            this.userLocale = null;
            return this;
        }
    }

    public DbxRequestConfig(String str) {
        this(str, null);
    }

    public DbxRequestConfig(String str, String str2) {
        this(str, str2, StandardHttpRequestor.INSTANCE);
    }

    public DbxRequestConfig(String str, String str2, HttpRequestor httpRequestor) {
        this(str, str2, httpRequestor, 0);
    }

    private DbxRequestConfig(String str, String str2, HttpRequestor httpRequestor, int i2) {
        if (str == null) {
            jk.m6313("clientIdentifier");
            throw null;
        }
        if (httpRequestor == null) {
            jk.m6313("httpRequestor");
            throw null;
        }
        if (i2 < 0) {
            jk.m6316("maxRetries");
            throw null;
        }
        this.clientIdentifier = str;
        this.userLocale = toLanguageTag(str2);
        this.httpRequestor = httpRequestor;
        this.maxRetries = i2;
    }

    public static Builder newBuilder(String str) {
        if (str != null) {
            return new Builder(str);
        }
        jk.m6313("clientIdentifier");
        return null;
    }

    private static String toLanguageTag(String str) {
        if (str == null) {
            return null;
        }
        if (!str.contains("_") || str.startsWith("_")) {
            return str;
        }
        String[] split = str.split("_", 3);
        return toLanguageTag(new Locale(split[0], split[1], split.length == 3 ? split[2] : ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String toLanguageTag(Locale locale) {
        if (locale == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(locale.getLanguage().toLowerCase());
        if (!locale.getCountry().isEmpty()) {
            sb.append("-");
            sb.append(locale.getCountry().toUpperCase());
        }
        return sb.toString();
    }

    public Builder copy() {
        return new Builder(this.clientIdentifier, this.userLocale, this.httpRequestor, this.maxRetries);
    }

    public String getClientIdentifier() {
        return this.clientIdentifier;
    }

    public HttpRequestor getHttpRequestor() {
        return this.httpRequestor;
    }

    public int getMaxRetries() {
        return this.maxRetries;
    }

    public String getUserLocale() {
        return this.userLocale;
    }

    public boolean isAutoRetryEnabled() {
        return this.maxRetries > 0;
    }
}
