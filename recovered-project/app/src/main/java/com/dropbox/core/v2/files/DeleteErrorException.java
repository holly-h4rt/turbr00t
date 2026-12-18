package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DeleteErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final DeleteError errorValue;

    public DeleteErrorException(String str, String str2, LocalizedText localizedText, DeleteError deleteError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, deleteError));
        if (deleteError != null) {
            this.errorValue = deleteError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
