package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListFolderError errorValue;

    public ListFolderErrorException(String str, String str2, LocalizedText localizedText, ListFolderError listFolderError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listFolderError));
        if (listFolderError != null) {
            this.errorValue = listFolderError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
