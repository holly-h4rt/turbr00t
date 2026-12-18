package com.dropbox.core;

import com.dropbox.core.DbxWebAuth;
import i.jk;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxPKCEWebAuth {
    private final DbxAppInfo appInfo;
    private boolean consumed;
    private final DbxPKCEManager dbxPKCEManager;
    private final DbxWebAuth dbxWebAuth;
    private final DbxRequestConfig requestConfig;
    private boolean started;

    public DbxPKCEWebAuth(DbxRequestConfig dbxRequestConfig, DbxAppInfo dbxAppInfo) {
        if (dbxAppInfo.hasSecret()) {
            jk.m6318("PKCE cdoe flow doesn't require app secret, if you decide to embed it in your app, please use regular DbxWebAuth instead.");
            throw null;
        }
        this.requestConfig = dbxRequestConfig;
        this.appInfo = dbxAppInfo;
        this.dbxWebAuth = new DbxWebAuth(dbxRequestConfig, dbxAppInfo);
        this.dbxPKCEManager = new DbxPKCEManager();
        this.started = false;
        this.consumed = false;
    }

    public String authorize(DbxWebAuth.Request request) {
        if (this.consumed) {
            jk.m6318("This DbxPKCEWebAuth instance has been consumed already. To start a new PKCE OAuth flow, please create a new instance.");
            return null;
        }
        this.started = true;
        HashMap hashMap = new HashMap();
        hashMap.put("code_challenge", this.dbxPKCEManager.getCodeChallenge());
        hashMap.put("code_challenge_method", DbxPKCEManager.CODE_CHALLENGE_METHODS);
        return this.dbxWebAuth.authorizeImpl(request, hashMap);
    }

    public DbxAuthFinish finish(String str, String str2, String str3) {
        String str4;
        if (str == null) {
            jk.m6313("code");
            return null;
        }
        if (!this.started) {
            str4 = "Must initialize the PKCE flow by calling authorize first.";
        } else {
            if (!this.consumed) {
                DbxAuthFinish makeTokenRequest = this.dbxPKCEManager.makeTokenRequest(this.requestConfig, str, this.appInfo.getKey(), str2, this.appInfo.getHost());
                this.consumed = true;
                return makeTokenRequest.withUrlState(str3);
            }
            str4 = "This DbxPKCEWebAuth instance has been consumed already. To start a new PKCE OAuth flow, please create a new instance.";
        }
        jk.m6318(str4);
        return null;
    }

    public DbxAuthFinish finishFromCode(String str) {
        return finish(str, null, null);
    }

    public DbxAuthFinish finishFromRedirect(String str, DbxSessionStore dbxSessionStore, Map<String, String[]> map) {
        return finish(DbxWebAuth.getParam(map, "code"), str, DbxWebAuth.validateRedirectUri(str, dbxSessionStore, map));
    }
}
