package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharingAllowlistAddErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SharingAllowlistAddError errorValue;

    public SharingAllowlistAddErrorException(String str, String str2, LocalizedText localizedText, SharingAllowlistAddError sharingAllowlistAddError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, sharingAllowlistAddError));
        if (sharingAllowlistAddError != null) {
            this.errorValue = sharingAllowlistAddError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
