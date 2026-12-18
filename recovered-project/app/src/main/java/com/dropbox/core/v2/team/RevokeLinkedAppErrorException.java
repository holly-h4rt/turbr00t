package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RevokeLinkedAppErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RevokeLinkedAppError errorValue;

    public RevokeLinkedAppErrorException(String str, String str2, LocalizedText localizedText, RevokeLinkedAppError revokeLinkedAppError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, revokeLinkedAppError));
        if (revokeLinkedAppError != null) {
            this.errorValue = revokeLinkedAppError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
