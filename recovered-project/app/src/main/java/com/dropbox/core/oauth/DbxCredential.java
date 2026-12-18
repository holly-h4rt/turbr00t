package com.dropbox.core.oauth;

import com.dropbox.core.DbxHost;
import com.dropbox.core.DbxRequestConfig;
import com.dropbox.core.DbxRequestUtil;
import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.json.JsonWriter;
import com.dropbox.core.util.StringUtil;
import com.dropbox.core.v2.DbxRawClientV2;
import i.cu1;
import i.f61;
import i.jk;
import i.mw;
import i.o61;
import i.w51;
import i.z51;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxCredential {
    public static final long EXPIRE_MARGIN = 300000;
    public static final JsonReader<DbxCredential> Reader = new JsonReader<DbxCredential>() { // from class: com.dropbox.core.oauth.DbxCredential.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.json.JsonReader
        public final DbxCredential read(f61 f61Var) {
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            String str = null;
            Long l = null;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                try {
                    if (mo4081.equals("access_token")) {
                        str = JsonReader.StringReader.readField(f61Var, mo4081, str);
                    } else if (mo4081.equals("expires_at")) {
                        l = JsonReader.Int64Reader.readField(f61Var, mo4081, l);
                    } else if (mo4081.equals("refresh_token")) {
                        str2 = JsonReader.StringReader.readField(f61Var, mo4081, str2);
                    } else if (mo4081.equals("app_key")) {
                        str3 = JsonReader.StringReader.readField(f61Var, mo4081, str3);
                    } else if (mo4081.equals("app_secret")) {
                        str4 = JsonReader.StringReader.readField(f61Var, mo4081, str4);
                    } else {
                        JsonReader.skipValue(f61Var);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (str != null) {
                return new DbxCredential(str, l, str2, str3, str4);
            }
            mw.m7329("missing field \"access_token\"", expectObjectStart);
            return null;
        }
    };
    public static final JsonWriter<DbxCredential> Writer = new JsonWriter<DbxCredential>() { // from class: com.dropbox.core.oauth.DbxCredential.3
        @Override // com.dropbox.core.json.JsonWriter
        public void write(DbxCredential dbxCredential, w51 w51Var) {
            w51Var.mo5816();
            w51Var.m9772("access_token", dbxCredential.accessToken);
            if (dbxCredential.expiresAt != null) {
                long longValue = dbxCredential.expiresAt.longValue();
                w51Var.mo5803("expires_at");
                w51Var.mo5806(longValue);
            }
            if (dbxCredential.refreshToken != null) {
                w51Var.m9772("refresh_token", dbxCredential.refreshToken);
            }
            if (dbxCredential.appKey != null) {
                w51Var.m9772("app_key", dbxCredential.appKey);
            }
            if (dbxCredential.appSecret != null) {
                w51Var.m9772("app_secret", dbxCredential.appSecret);
            }
            w51Var.mo5798();
        }
    };
    private String accessToken;
    private final String appKey;
    private final String appSecret;
    private Long expiresAt;
    private final String refreshToken;

    public DbxCredential(String str) {
        this(str, null, null, null, null);
    }

    public DbxCredential(String str, Long l, String str2, String str3) {
        this(str, l, str2, str3, null);
    }

    public DbxCredential(String str, Long l, String str2, String str3, String str4) {
        if (str == null) {
            jk.m6316("Missing access token.");
            throw null;
        }
        if (str2 != null) {
            if (str3 == null) {
                jk.m6316("Can't refresh without app Key.");
                throw null;
            }
            if (l == null) {
                jk.m6316("Missing expireAt.");
                throw null;
            }
        }
        this.accessToken = str;
        this.expiresAt = l;
        this.refreshToken = str2;
        this.appKey = str3;
        this.appSecret = str4;
    }

    public boolean aboutToExpire() {
        return getExpiresAt() != null && System.currentTimeMillis() + EXPIRE_MARGIN > getExpiresAt().longValue();
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getAppSecret() {
        return this.appSecret;
    }

    public Long getExpiresAt() {
        return this.expiresAt;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public DbxRefreshResult refresh(DbxRequestConfig dbxRequestConfig) {
        return refresh(dbxRequestConfig, DbxHost.DEFAULT, null);
    }

    public DbxRefreshResult refresh(DbxRequestConfig dbxRequestConfig, DbxHost dbxHost, Collection<String> collection) {
        DbxRefreshResult dbxRefreshResult = null;
        if (this.refreshToken == null) {
            throw new DbxOAuthException(null, new DbxOAuthError(DbxOAuthError.INVALID_REQUEST, "Cannot refresh becasue there is no refresh token"));
        }
        if (this.appKey != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("grant_type", "refresh_token");
            hashMap.put("refresh_token", this.refreshToken);
            hashMap.put("locale", dbxRequestConfig.getUserLocale());
            ArrayList arrayList = new ArrayList();
            String str = this.appSecret;
            String str2 = this.appKey;
            if (str == null) {
                hashMap.put("client_id", str2);
            } else {
                DbxRequestUtil.addBasicAuthHeader(arrayList, str2, str);
            }
            if (collection != null) {
                hashMap.put("scope", StringUtil.join(collection, " "));
            }
            dbxRefreshResult = (DbxRefreshResult) DbxRequestUtil.doPostNoAuth(dbxRequestConfig, DbxRawClientV2.USER_AGENT_ID, dbxHost.getApi(), "oauth2/token", DbxRequestUtil.toParamsArray(hashMap), arrayList, new DbxRequestUtil.ResponseHandler<DbxRefreshResult>() { // from class: com.dropbox.core.oauth.DbxCredential.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
                public DbxRefreshResult handle(HttpRequestor.Response response) {
                    if (response.getStatusCode() == 200) {
                        return (DbxRefreshResult) DbxRequestUtil.readJsonFromResponse(DbxRefreshResult.Reader, response);
                    }
                    throw new DbxOAuthException(DbxRequestUtil.getRequestId(response), (DbxOAuthError) DbxRequestUtil.readJsonFromResponse(DbxOAuthError.Reader, response));
                }
            });
            synchronized (this) {
                this.accessToken = dbxRefreshResult.getAccessToken();
                this.expiresAt = dbxRefreshResult.getExpiresAt();
            }
        } else {
            jk.m6318("DbxCredential's constructor should always guarantee appKey is not null if refreshToken is not null.");
        }
        return dbxRefreshResult;
    }

    public DbxRefreshResult refresh(DbxRequestConfig dbxRequestConfig, Collection<String> collection) {
        return refresh(dbxRequestConfig, DbxHost.DEFAULT, collection);
    }

    public String toString() {
        return Writer.writeToString(this);
    }
}
