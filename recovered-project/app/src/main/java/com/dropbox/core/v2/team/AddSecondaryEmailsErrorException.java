package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddSecondaryEmailsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final AddSecondaryEmailsError errorValue;

    public AddSecondaryEmailsErrorException(String str, String str2, LocalizedText localizedText, AddSecondaryEmailsError addSecondaryEmailsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, addSecondaryEmailsError));
        if (addSecondaryEmailsError != null) {
            this.errorValue = addSecondaryEmailsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
