package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharingAllowlistListErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SharingAllowlistListError errorValue;

    public SharingAllowlistListErrorException(String str, String str2, LocalizedText localizedText, SharingAllowlistListError sharingAllowlistListError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, sharingAllowlistListError));
        if (sharingAllowlistListError != null) {
            this.errorValue = sharingAllowlistListError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
