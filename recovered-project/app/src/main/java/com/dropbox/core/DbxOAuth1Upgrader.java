package com.dropbox.core;

import com.dropbox.core.DbxRequestUtil;
import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.json.JsonReadException;
import com.dropbox.core.json.JsonReader;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v1.DbxClientV1;
import i.cu1;
import i.f61;
import i.jk;
import i.mw;
import i.o61;
import i.vs1;
import i.z51;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class DbxOAuth1Upgrader {
    public static final JsonReader<String> ResponseReader = new JsonReader<String>() { // from class: com.dropbox.core.DbxOAuth1Upgrader.3
        @Override // com.dropbox.core.json.JsonReader
        public String read(f61 f61Var) {
            String str;
            z51 expectObjectStart = JsonReader.expectObjectStart(f61Var);
            String str2 = null;
            String str3 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                JsonReader.nextToken(f61Var);
                try {
                    if (mo4081.equals("token_type")) {
                        str2 = DbxAuthFinish.BearerTokenTypeReader.readField(f61Var, mo4081, str2);
                    } else if (mo4081.equals("access_token")) {
                        str3 = DbxAuthFinish.AccessTokenReader.readField(f61Var, mo4081, str3);
                    } else {
                        JsonReader.skipValue(f61Var);
                    }
                } catch (JsonReadException e) {
                    throw e.addFieldContext(mo4081);
                }
            }
            JsonReader.expectObjectEnd(f61Var);
            if (str2 == null) {
                str = "missing field \"token_type\"";
            } else {
                if (str3 != null) {
                    return str3;
                }
                str = "missing field \"access_token\"";
            }
            mw.m7329(str, expectObjectStart);
            return null;
        }
    };
    private final DbxAppInfo appInfo;
    private final DbxRequestConfig requestConfig;

    public DbxOAuth1Upgrader(DbxRequestConfig dbxRequestConfig, DbxAppInfo dbxAppInfo) {
        if (dbxRequestConfig == null) {
            jk.m6316("'requestConfig' is null");
            throw null;
        }
        if (dbxAppInfo == null) {
            jk.m6316("'appInfo' is null");
            throw null;
        }
        this.requestConfig = dbxRequestConfig;
        this.appInfo = dbxAppInfo;
    }

    private String buildOAuth1Header(DbxOAuth1AccessToken dbxOAuth1AccessToken) {
        StringBuilder sb = new StringBuilder("OAuth oauth_version=\"1.0\", oauth_signature_method=\"PLAINTEXT\", oauth_consumer_key=\"");
        sb.append(encode(this.appInfo.getKey()));
        sb.append("\", oauth_token=\"");
        sb.append(encode(dbxOAuth1AccessToken.getKey()));
        sb.append("\", oauth_signature=\"");
        sb.append(encode(this.appInfo.getSecret()));
        sb.append("&");
        return vs1.m9757(sb, encode(dbxOAuth1AccessToken.getSecret()), "\"");
    }

    private static String encode(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw LangUtil.mkAssert("UTF-8 should always be supported", e);
        }
    }

    private ArrayList<HttpRequestor.Header> getHeaders(DbxOAuth1AccessToken dbxOAuth1AccessToken) {
        ArrayList<HttpRequestor.Header> arrayList = new ArrayList<>(1);
        arrayList.add(new HttpRequestor.Header("Authorization", buildOAuth1Header(dbxOAuth1AccessToken)));
        return arrayList;
    }

    public String createOAuth2AccessToken(DbxOAuth1AccessToken dbxOAuth1AccessToken) {
        if (dbxOAuth1AccessToken != null) {
            return (String) DbxRequestUtil.doPostNoAuth(this.requestConfig, DbxClientV1.USER_AGENT_ID, this.appInfo.getHost().getApi(), "1/oauth2/token_from_oauth1", null, getHeaders(dbxOAuth1AccessToken), new DbxRequestUtil.ResponseHandler<String>() { // from class: com.dropbox.core.DbxOAuth1Upgrader.1
                @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
                public String handle(HttpRequestor.Response response) {
                    if (response.getStatusCode() == 200) {
                        return (String) DbxRequestUtil.readJsonFromResponse(DbxOAuth1Upgrader.ResponseReader, response);
                    }
                    throw DbxRequestUtil.unexpectedStatus(response);
                }
            });
        }
        jk.m6316("'token' can't be null");
        return null;
    }

    public void disableOAuth1AccessToken(DbxOAuth1AccessToken dbxOAuth1AccessToken) {
        if (dbxOAuth1AccessToken != null) {
            DbxRequestUtil.doPostNoAuth(this.requestConfig, DbxClientV1.USER_AGENT_ID, this.appInfo.getHost().getApi(), "1/disable_access_token", null, getHeaders(dbxOAuth1AccessToken), new DbxRequestUtil.ResponseHandler<Void>() { // from class: com.dropbox.core.DbxOAuth1Upgrader.2
                @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
                public Void handle(HttpRequestor.Response response) {
                    if (response.getStatusCode() == 200) {
                        return null;
                    }
                    throw DbxRequestUtil.unexpectedStatus(response);
                }
            });
        } else {
            jk.m6316("'token' can't be null");
        }
    }
}
