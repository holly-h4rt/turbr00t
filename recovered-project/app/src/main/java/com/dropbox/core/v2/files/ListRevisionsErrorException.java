package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListRevisionsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListRevisionsError errorValue;

    public ListRevisionsErrorException(String str, String str2, LocalizedText localizedText, ListRevisionsError listRevisionsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listRevisionsError));
        if (listRevisionsError != null) {
            this.errorValue = listRevisionsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
