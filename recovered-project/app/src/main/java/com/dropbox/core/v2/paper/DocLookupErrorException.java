package com.dropbox.core.v2.paper;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DocLookupErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final DocLookupError errorValue;

    public DocLookupErrorException(String str, String str2, LocalizedText localizedText, DocLookupError docLookupError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, docLookupError));
        if (docLookupError != null) {
            this.errorValue = docLookupError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
