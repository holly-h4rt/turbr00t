package com.dropbox.core;

import com.dropbox.core.DbxRequestUtil;
import com.dropbox.core.http.HttpRequestor;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.util.StringUtil;
import com.dropbox.core.v2.DbxRawClientV2;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxPKCEManager {
    public static final String CODE_CHALLENGE_METHODS = "S256";
    private static final String CODE_VERIFIER_CHAR_SET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-._~";
    public static final int CODE_VERIFIER_SIZE = 128;
    private static final SecureRandom RAND = new SecureRandom();
    private String codeChallenge;
    private String codeVerifier;

    public DbxPKCEManager() {
        String generateCodeVerifier = generateCodeVerifier();
        this.codeVerifier = generateCodeVerifier;
        this.codeChallenge = generateCodeChallenge(generateCodeVerifier);
    }

    public DbxPKCEManager(String str) {
        this.codeVerifier = str;
        this.codeChallenge = generateCodeChallenge(str);
    }

    public static String generateCodeChallenge(String str) {
        try {
            return StringUtil.urlSafeBase64Encode(MessageDigest.getInstance("SHA-256").digest(str.getBytes("US-ASCII"))).replaceAll("=+$", "");
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e) {
            throw LangUtil.mkAssert("Impossible", e);
        }
    }

    public String generateCodeVerifier() {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 128; i2++) {
            sb.append(CODE_VERIFIER_CHAR_SET.charAt(RAND.nextInt(66)));
        }
        return sb.toString();
    }

    public String getCodeChallenge() {
        return this.codeChallenge;
    }

    public String getCodeVerifier() {
        return this.codeVerifier;
    }

    public DbxAuthFinish makeTokenRequest(DbxRequestConfig dbxRequestConfig, String str, String str2, String str3, DbxHost dbxHost) {
        HashMap hashMap = new HashMap();
        hashMap.put("grant_type", "authorization_code");
        hashMap.put("code", str);
        hashMap.put("locale", dbxRequestConfig.getUserLocale());
        hashMap.put("client_id", str2);
        hashMap.put("code_verifier", this.codeVerifier);
        if (str3 != null) {
            hashMap.put("redirect_uri", str3);
        }
        return (DbxAuthFinish) DbxRequestUtil.doPostNoAuth(dbxRequestConfig, DbxRawClientV2.USER_AGENT_ID, dbxHost.getApi(), "oauth2/token", DbxRequestUtil.toParamsArray(hashMap), null, new DbxRequestUtil.ResponseHandler<DbxAuthFinish>() { // from class: com.dropbox.core.DbxPKCEManager.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.dropbox.core.DbxRequestUtil.ResponseHandler
            public DbxAuthFinish handle(HttpRequestor.Response response) {
                if (response.getStatusCode() == 200) {
                    return (DbxAuthFinish) DbxRequestUtil.readJsonFromResponse(DbxAuthFinish.Reader, response);
                }
                throw DbxRequestUtil.unexpectedStatus(response);
            }
        });
    }
}
