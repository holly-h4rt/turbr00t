package com.dropbox.core.v2.contacts;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DeleteManualContactsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final DeleteManualContactsError errorValue;

    public DeleteManualContactsErrorException(String str, String str2, LocalizedText localizedText, DeleteManualContactsError deleteManualContactsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, deleteManualContactsError));
        if (deleteManualContactsError != null) {
            this.errorValue = deleteManualContactsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
