package com.dropbox.core.v2.account;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SetProfilePhotoErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SetProfilePhotoError errorValue;

    public SetProfilePhotoErrorException(String str, String str2, LocalizedText localizedText, SetProfilePhotoError setProfilePhotoError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, setProfilePhotoError));
        if (setProfilePhotoError != null) {
            this.errorValue = setProfilePhotoError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
