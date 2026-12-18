package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperUpdateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final PaperUpdateError errorValue;

    public PaperUpdateErrorException(String str, String str2, LocalizedText localizedText, PaperUpdateError paperUpdateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, paperUpdateError));
        if (paperUpdateError != null) {
            this.errorValue = paperUpdateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
