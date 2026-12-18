package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListFolderContinueError errorValue;

    public ListFolderContinueErrorException(String str, String str2, LocalizedText localizedText, ListFolderContinueError listFolderContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listFolderContinueError));
        if (listFolderContinueError != null) {
            this.errorValue = listFolderContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
