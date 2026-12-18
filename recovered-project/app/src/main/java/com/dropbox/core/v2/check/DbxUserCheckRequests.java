package com.dropbox.core.v2.check;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.v2.DbxRawClientV2;
import com.dropbox.core.v2.check.EchoArg;
import com.dropbox.core.v2.check.EchoResult;
import i.ab2;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxUserCheckRequests {
    private final DbxRawClientV2 client;

    public DbxUserCheckRequests(DbxRawClientV2 dbxRawClientV2) {
        this.client = dbxRawClientV2;
    }

    public EchoResult user() {
        return user(new EchoArg());
    }

    public EchoResult user(EchoArg echoArg) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (EchoResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/check/user", echoArg, false, EchoArg.Serializer.INSTANCE, EchoResult.Serializer.INSTANCE, StoneSerializers.void_());
        } catch (DbxWrappedException e) {
            throw new DbxApiException(e.getRequestId(), e.getUserMessage(), ab2.AnonymousClass0.m("Unexpected error response for \"user\":", e));
        }
    }

    public EchoResult user(String str) {
        String str2;
        if (str == null) {
            str2 = "Required value for 'query' is null";
        } else {
            if (str.length() <= 500) {
                return user(new EchoArg(str));
            }
            str2 = "String 'query' is longer than 500";
        }
        jk.m6316(str2);
        return null;
    }
}
