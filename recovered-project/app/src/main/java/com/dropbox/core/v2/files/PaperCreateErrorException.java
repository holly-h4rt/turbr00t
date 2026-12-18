package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperCreateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final PaperCreateError errorValue;

    public PaperCreateErrorException(String str, String str2, LocalizedText localizedText, PaperCreateError paperCreateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, paperCreateError));
        if (paperCreateError != null) {
            this.errorValue = paperCreateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
