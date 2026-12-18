package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ExportErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ExportError errorValue;

    public ExportErrorException(String str, String str2, LocalizedText localizedText, ExportError exportError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, exportError));
        if (exportError != null) {
            this.errorValue = exportError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
