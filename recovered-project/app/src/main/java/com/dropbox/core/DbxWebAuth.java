package com.dropbox.core;

import com.dropbox.core.DbxRequestUtil;
import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.util.StringUtil;
import com.dropbox.core.v2.DbxRawClientV2;
import com.google.firebase.messaging.Constants;
import i.ab2;
import i.f30;
import i.jk;
import i.zw1;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxWebAuth {
    private static final int CSRF_BYTES_SIZE = 16;
    public static final String ROLE_PERSONAL = "personal";
    public static final String ROLE_WORK = "work";
    final DbxAppInfo appInfo;
    final Request deprecatedRequest;
    final DbxRequestConfig requestConfig;
    private static final SecureRandom RAND = new SecureRandom();
    private static final int CSRF_STRING_SIZE = StringUtil.urlSafeBase64Encode(new byte[16]).length();

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class BadRequestException extends Exception {
        private static final long serialVersionUID = 0;

        public BadRequestException(String str) {
            super(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class BadStateException extends Exception {
        private static final long serialVersionUID = 0;

        public BadStateException(String str) {
            super(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class CsrfException extends Exception {
        private static final long serialVersionUID = 0;

        public CsrfException(String str) {
            super(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static abstract class Exception extends java.lang.Exception {
        private static final long serialVersionUID = 0;

        public Exception(String str) {
            super(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class NotApprovedException extends Exception {
        private static final long serialVersionUID = 0;

        public NotApprovedException(String str) {
            super(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class ProviderException extends Exception {
        private static final long serialVersionUID = 0;

        public ProviderException(String str) {
            super(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static final class Request {
        private static final int MAX_STATE_SIZE = 500;
        private static final Charset UTF8 = Charset.forName("UTF-8");
        private final Boolean disableSignup;
        private final Boolean forceReapprove;
        private final IncludeGrantedScopes includeGrantedScopes;
        private final String redirectUri;
        private final String requireRole;
        private final String scope;
        private final DbxSessionStore sessionStore;
        private final String state;
        private final TokenAccessType tokenAccessType;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static final class Builder {
            private Boolean disableSignup;
            private Boolean forceReapprove;
            private IncludeGrantedScopes includeGrantedScopes;
            private String redirectUri;
            private String requireRole;
            private String scope;
            private DbxSessionStore sessionStore;
            private String state;
            private TokenAccessType tokenAccessType;

            private Builder() {
                this(null, null, null, null, null, null, null, null, null);
            }

            private Builder(String str, String str2, String str3, Boolean bool, Boolean bool2, DbxSessionStore dbxSessionStore, TokenAccessType tokenAccessType, String str4, IncludeGrantedScopes includeGrantedScopes) {
                this.redirectUri = str;
                this.state = str2;
                this.requireRole = str3;
                this.forceReapprove = bool;
                this.disableSignup = bool2;
                this.sessionStore = dbxSessionStore;
                this.tokenAccessType = tokenAccessType;
                this.scope = str4;
                this.includeGrantedScopes = includeGrantedScopes;
            }

            public Request build() {
                if (this.redirectUri == null && this.state != null) {
                    jk.m6318("Cannot specify a state without a redirect URI.");
                } else {
                    if (this.includeGrantedScopes == null || this.scope != null) {
                        return new Request(this.redirectUri, this.state, this.requireRole, this.forceReapprove, this.disableSignup, this.sessionStore, this.tokenAccessType, this.scope, this.includeGrantedScopes);
                    }
                    jk.m6316("If you are using includeGrantedScopes, you must ask for specific new scopes");
                }
                return null;
            }

            public Builder withDisableSignup(Boolean bool) {
                this.disableSignup = bool;
                return this;
            }

            public Builder withForceReapprove(Boolean bool) {
                this.forceReapprove = bool;
                return this;
            }

            public Builder withIncludeGrantedScopes(IncludeGrantedScopes includeGrantedScopes) {
                this.includeGrantedScopes = includeGrantedScopes;
                return this;
            }

            public Builder withNoRedirect() {
                this.redirectUri = null;
                this.sessionStore = null;
                return this;
            }

            public Builder withRedirectUri(String str, DbxSessionStore dbxSessionStore) {
                String str2;
                if (str == null) {
                    str2 = "redirectUri";
                } else {
                    if (dbxSessionStore != null) {
                        this.redirectUri = str;
                        this.sessionStore = dbxSessionStore;
                        return this;
                    }
                    str2 = "sessionStore";
                }
                jk.m6313(str2);
                return null;
            }

            public Builder withRequireRole(String str) {
                this.requireRole = str;
                return this;
            }

            public Builder withScope(Collection<String> collection) {
                if (collection != null) {
                    this.scope = StringUtil.join(collection, " ");
                }
                return this;
            }

            public Builder withState(String str) {
                if (str != null) {
                    if (DbxWebAuth.CSRF_STRING_SIZE + str.getBytes(Request.UTF8).length > 500) {
                        throw new IllegalArgumentException("UTF-8 encoded state cannot be greater than " + (500 - DbxWebAuth.CSRF_STRING_SIZE) + " bytes.");
                    }
                }
                this.state = str;
                return this;
            }

            public Builder withTokenAccessType(TokenAccessType tokenAccessType) {
                this.tokenAccessType = tokenAccessType;
                return this;
            }
        }

        private Request(String str, String str2, String str3, Boolean bool, Boolean bool2, DbxSessionStore dbxSessionStore, TokenAccessType tokenAccessType, String str4, IncludeGrantedScopes includeGrantedScopes) {
            this.redirectUri = str;
            this.state = str2;
            this.requireRole = str3;
            this.forceReapprove = bool;
            this.disableSignup = bool2;
            this.sessionStore = dbxSessionStore;
            this.tokenAccessType = tokenAccessType;
            this.scope = str4;
            this.includeGrantedScopes = includeGrantedScopes;
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public Builder copy() {
            return new Builder(this.redirectUri, this.state, this.requireRole, this.forceReapprove, this.disableSignup, this.sessionStore, this.tokenAccessType, this.scope, this.includeGrantedScopes);
        }
    }

    public DbxWebAuth(DbxRequestConfig dbxRequestConfig, DbxAppInfo dbxAppInfo) {
        if (dbxRequestConfig == null) {
            jk.m6313("requestConfig");
            throw null;
        }
        if (dbxAppInfo == null) {
            jk.m6313("appInfo");
            throw null;
        }
        this.requestConfig = dbxRequestConfig;
        this.appInfo = dbxAppInfo;
        this.deprecatedRequest = null;
    }

    public DbxWebAuth(DbxRequestConfig dbxRequestConfig, DbxAppInfo dbxAppInfo, String str, DbxSessionStore dbxSessionStore) {
        if (dbxRequestConfig == null) {
            jk.m6313("requestConfig");
            throw null;
        }
        if (dbxAppInfo == null) {
            jk.m6313("appInfo");
            throw null;
        }
        this.requestConfig = dbxRequestConfig;
        this.appInfo = dbxAppInfo;
        this.deprecatedRequest = newRequestBuilder().withRedirectUri(str, dbxSessionStore).build();
    }

    private static String appendCsrfToken(Request request) {
        byte[] bArr = new byte[16];
        RAND.nextBytes(bArr);
        String urlSafeBase64Encode = StringUtil.urlSafeBase64Encode(bArr);
        if (urlSafeBase64Encode.length() != CSRF_STRING_SIZE) {
            throw new AssertionError("unexpected CSRF token length: " + urlSafeBase64Encode.length());
        }
        if (request.sessionStore != null) {
            request.sessionStore.set(urlSafeBase64Encode);
        }
        if (request.state != null) {
            StringBuilder m10436 = zw1.m10436(urlSafeBase64Encode);
            m10436.append(request.state);
            urlSafeBase64Encode = m10436.toString();
            if (urlSafeBase64Encode.length() > 500) {
                throw new AssertionError("unexpected combined state length: " + urlSafeBase64Encode.length());
            }
        }
        return urlSafeBase64Encode;
    }

    private String authorizeImpl(Request request) {
        return authorizeImpl(request, null);
    }

    private DbxAuthFinish finish(String str) {
        return finish(str, null, null);
    }

    public static String getParam(Map<String, String[]> map, String str) {
        String[] strArr = map.get(str);
        if (strArr == null) {
            return null;
        }
        int length = strArr.length;
        if (length == 0) {
            jk.m6316(f30.m5288("Parameter \"", str, "\" missing value."));
            return null;
        }
        if (length == 1) {
            return strArr[0];
        }
        throw new BadRequestException(f30.m5288("multiple occurrences of \"", str, "\" parameter"));
    }

    public static Request.Builder newRequestBuilder() {
        return Request.newBuilder();
    }

    public static String validateRedirectUri(String str, DbxSessionStore dbxSessionStore, Map<String, String[]> map) {
        String str2;
        if (str == null) {
            str2 = "redirectUri";
        } else if (dbxSessionStore == null) {
            str2 = "sessionStore";
        } else {
            if (map != null) {
                String param = getParam(map, "state");
                if (param == null) {
                    throw new BadRequestException("Missing required parameter: \"state\".");
                }
                String param2 = getParam(map, Constants.IPC_BUNDLE_KEY_SEND_ERROR);
                String param3 = getParam(map, "code");
                String param4 = getParam(map, "error_description");
                if (param3 == null) {
                    if (param2 == null) {
                        throw new BadRequestException("Missing both \"code\" and \"error\".");
                    }
                } else {
                    if (param2 != null) {
                        throw new BadRequestException("Both \"code\" and \"error\" are set.");
                    }
                    if (param4 != null) {
                        throw new BadRequestException("Both \"code\" and \"error_description\" are set.");
                    }
                }
                String verifyAndStripCsrfToken = verifyAndStripCsrfToken(param, dbxSessionStore);
                if (param2 == null) {
                    return verifyAndStripCsrfToken;
                }
                if (param2.equals("access_denied")) {
                    throw new NotApprovedException(param4 == null ? "No additional description from Dropbox" : "Additional description from Dropbox: ".concat(param4));
                }
                if (param4 != null) {
                    param2 = f30.m5296(param2, ": ", param4);
                }
                throw new ProviderException(param2);
            }
            str2 = "params";
        }
        jk.m6313(str2);
        return null;
    }

    private static String verifyAndStripCsrfToken(String str, DbxSessionStore dbxSessionStore) {
        String str2 = dbxSessionStore.get();
        if (str2 == null) {
            throw new BadStateException("No CSRF Token loaded from session store.");
        }
        int length = str2.length();
        int i2 = CSRF_STRING_SIZE;
        if (length < i2) {
            throw new BadStateException("Token retrieved from session store is too small: ".concat(str2));
        }
        if (str.length() < i2) {
            throw new CsrfException("Token too small: ".concat(str));
        }
        String substring = str.substring(0, i2);
        if (!StringUtil.secureStringEquals(str2, substring)) {
            throw new CsrfException(ab2.AnonymousClass0.m("expecting ", StringUtil.jq(str2), ", got ", StringUtil.jq(substring)));
        }
        String substring2 = str.substring(i2, str.length());
        dbxSessionStore.clear();
        if (substring2.isEmpty()) {
            return null;
        }
        return substring2;
    }

    public String authorize(Request request) {
        String str;
        if (this.deprecatedRequest != null) {
            str = "Must create this instance using DbxWebAuth(DbxRequestConfig,DbxAppInfo) to call this method.";
        } else {
            if (this.appInfo.hasSecret()) {
                return authorizeImpl(request);
            }
            str = "For native apps, please use DbxPKCEWebAuth";
        }
        jk.m6318(str);
        return null;
    }

    public String authorizeImpl(Request request, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        hashMap.put("client_id", this.appInfo.getKey());
        hashMap.put("response_type", "code");
        if (request.redirectUri != null) {
            hashMap.put("redirect_uri", request.redirectUri);
            hashMap.put("state", appendCsrfToken(request));
        }
        if (request.requireRole != null) {
            hashMap.put("require_role", request.requireRole);
        }
        if (request.forceReapprove != null) {
            hashMap.put("force_reapprove", Boolean.toString(request.forceReapprove.booleanValue()).toLowerCase());
        }
        if (request.disableSignup != null) {
            hashMap.put("disable_signup", Boolean.toString(request.disableSignup.booleanValue()).toLowerCase());
        }
        if (request.tokenAccessType != null) {
            hashMap.put("token_access_type", request.tokenAccessType.toString());
        }
        if (request.scope != null) {
            hashMap.put("scope", request.scope);
        }
        if (request.includeGrantedScopes != null) {
            hashMap.put("include_granted_scopes", request.includeGrantedScopes.toString());
        }
        if (map != null) {
            for (String str : map.keySet()) {
                hashMap.put(str, map.get(str));
            }
        }
        return DbxRequestUtil.buildUrlWithParams(this.requestConfig.getUserLocale(), this.appInfo.getHost().getWeb(), "oauth2/authorize", DbxRequestUtil.toParamsArray(hashMap));
    }

    public DbxAuthFinish finish(String str, String str2, final String str3) {
        if (str == null) {
            jk.m6313("code");
            return null;
        }
        if (!this.appInfo.hasSecret()) {
            jk.m6318("For native apps, please use DbxPKCEWebAuth");
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("grant_type", "authorization_code");
        hashMap.put("code", str);
        hashMap.put("locale", this.requestConfig.getUserLocale());
        if (str2 != null) {
            hashMap.put("redirect_uri", str2);
        }
        ArrayList arrayList = new ArrayList();
        DbxRequestUtil.addBasicAuthHeader(arrayList, this.appInfo.getKey(), this.appInfo.getSecret());
        return (DbxAuthFinish) DbxRequestUtil.doPostNoAuth(this.requestConfig, DbxRawClientV2.USER_AGENT_ID, this.appInfo.getHost().getApi(), "oauth2/token", DbxRequestUtil.toParamsArray(hashMap), arrayList, new DbxRequestUtil.ResponseHandler<DbxAuthFinish>() { // from class: com.dropbox.core.DbxWebAuth.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxAuthFinish handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 200) {
                    return ((DbxAuthFinish) DbxRequestUtil.readJsonFromResponse(DbxAuthFinish.Reader, response)).withUrlState(str3);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }

    public DbxAuthFinish finish(Map<String, String[]> map) {
        Request request = this.deprecatedRequest;
        if (request != null) {
            return finishFromRedirect(request.redirectUri, this.deprecatedRequest.sessionStore, map);
        }
        jk.m6318("Must use DbxWebAuth.finishFromRedirect(..) instead.");
        return null;
    }

    public DbxAuthFinish finishFromCode(String str) {
        return finish(str);
    }

    public DbxAuthFinish finishFromCode(String str, String str2) {
        return finish(str, str2, null);
    }

    public DbxAuthFinish finishFromRedirect(String str, DbxSessionStore dbxSessionStore, Map<String, String[]> map) {
        return finish(getParam(map, "code"), str, validateRedirectUri(str, dbxSessionStore, map));
    }

    public String start(String str) {
        Request request = this.deprecatedRequest;
        if (request != null) {
            return authorizeImpl(request.copy().withState(str).build());
        }
        jk.m6318("Must use DbxWebAuth.authorize instead.");
        return null;
    }
}
