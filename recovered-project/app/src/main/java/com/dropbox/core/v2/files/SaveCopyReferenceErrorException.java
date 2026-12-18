package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SaveCopyReferenceErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SaveCopyReferenceError errorValue;

    public SaveCopyReferenceErrorException(String str, String str2, LocalizedText localizedText, SaveCopyReferenceError saveCopyReferenceError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, saveCopyReferenceError));
        if (saveCopyReferenceError != null) {
            this.errorValue = saveCopyReferenceError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
