package com.dropbox.core.v2.paper;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperDocCreateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final PaperDocCreateError errorValue;

    public PaperDocCreateErrorException(String str, String str2, LocalizedText localizedText, PaperDocCreateError paperDocCreateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, paperDocCreateError));
        if (paperDocCreateError != null) {
            this.errorValue = paperDocCreateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
