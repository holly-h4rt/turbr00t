package com.dropbox.core.v2.openid;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UserInfoErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UserInfoError errorValue;

    public UserInfoErrorException(String str, String str2, LocalizedText localizedText, UserInfoError userInfoError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, userInfoError));
        if (userInfoError != null) {
            this.errorValue = userInfoError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
