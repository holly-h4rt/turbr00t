package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharingUserErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SharingUserError errorValue;

    public SharingUserErrorException(String str, String str2, LocalizedText localizedText, SharingUserError sharingUserError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, sharingUserError));
        if (sharingUserError != null) {
            this.errorValue = sharingUserError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
