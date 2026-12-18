package com.dropbox.core.v2.users;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class UserFeaturesGetValuesBatchErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UserFeaturesGetValuesBatchError errorValue;

    public UserFeaturesGetValuesBatchErrorException(String str, String str2, LocalizedText localizedText, UserFeaturesGetValuesBatchError userFeaturesGetValuesBatchError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, userFeaturesGetValuesBatchError));
        if (userFeaturesGetValuesBatchError != null) {
            this.errorValue = userFeaturesGetValuesBatchError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
