package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharingAllowlistListContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SharingAllowlistListContinueError errorValue;

    public SharingAllowlistListContinueErrorException(String str, String str2, LocalizedText localizedText, SharingAllowlistListContinueError sharingAllowlistListContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, sharingAllowlistListContinueError));
        if (sharingAllowlistListContinueError != null) {
            this.errorValue = sharingAllowlistListContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
