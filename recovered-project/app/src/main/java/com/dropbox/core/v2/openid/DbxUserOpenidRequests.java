package com.dropbox.core.v2.openid;

import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.v2.DbxRawClientV2;
import com.dropbox.core.v2.openid.UserInfoArgs;
import com.dropbox.core.v2.openid.UserInfoError;
import com.dropbox.core.v2.openid.UserInfoResult;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxUserOpenidRequests {
    private final DbxRawClientV2 client;

    public DbxUserOpenidRequests(DbxRawClientV2 dbxRawClientV2) {
        this.client = dbxRawClientV2;
    }

    public UserInfoResult userinfo() {
        return userinfo(new UserInfoArgs());
    }

    public UserInfoResult userinfo(UserInfoArgs userInfoArgs) {
        try {
            DbxRawClientV2 dbxRawClientV2 = this.client;
            return (UserInfoResult) dbxRawClientV2.rpcStyle(dbxRawClientV2.getHost().getApi(), "2/openid/userinfo", userInfoArgs, false, UserInfoArgs.Serializer.INSTANCE, UserInfoResult.Serializer.INSTANCE, UserInfoError.Serializer.INSTANCE);
        } catch (DbxWrappedException e) {
            throw new UserInfoErrorException("2/openid/userinfo", e.getRequestId(), e.getUserMessage(), (UserInfoError) e.getErrorValue());
        }
    }
}
