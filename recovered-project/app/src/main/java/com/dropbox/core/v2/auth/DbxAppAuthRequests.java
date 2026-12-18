package com.dropbox.core.v2.auth;

import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.v2.DbxRawClientV2;
import com.dropbox.core.v2.auth.TokenFromOAuth1Arg;
import com.dropbox.core.v2.auth.TokenFromOAuth1Error;
import com.dropbox.core.v2.auth.TokenFromOAuth1Result;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxAppAuthRequests {
    private final DbxRawClientV2 client;

    public DbxAppAuthRequests(DbxRawClientV2 dbxRawClientV2) {
        this.client = dbxRawClientV2;
    }

    public TokenFromOAuth1Result tokenFromOauth1(TokenFromOAuth1Arg tokenFromOAuth1Arg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (TokenFromOAuth1Result) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/auth/token/from_oauth1", tokenFromOAuth1Arg, false, TokenFromOAuth1Arg.Serializer.INSTANCE, TokenFromOAuth1Result.Serializer.INSTANCE, TokenFromOAuth1Error.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new TokenFromOAuth1ErrorException("2/auth/token/from_oauth1", e.getRequestId(), e.getUserMessage(), (TokenFromOAuth1Error) e.getErrorValue());
        }
    }

    public TokenFromOAuth1Result tokenFromOauth1(String str, String str2) {
        return tokenFromOauth1(new TokenFromOAuth1Arg(str, str2));
    }
}
