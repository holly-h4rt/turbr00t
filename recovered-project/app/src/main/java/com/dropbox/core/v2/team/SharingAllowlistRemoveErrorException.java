package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharingAllowlistRemoveErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SharingAllowlistRemoveError errorValue;

    public SharingAllowlistRemoveErrorException(String str, String str2, LocalizedText localizedText, SharingAllowlistRemoveError sharingAllowlistRemoveError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, sharingAllowlistRemoveError));
        if (sharingAllowlistRemoveError != null) {
            this.errorValue = sharingAllowlistRemoveError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
