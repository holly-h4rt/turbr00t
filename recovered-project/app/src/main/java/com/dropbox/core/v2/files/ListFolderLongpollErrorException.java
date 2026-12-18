package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderLongpollErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListFolderLongpollError errorValue;

    public ListFolderLongpollErrorException(String str, String str2, LocalizedText localizedText, ListFolderLongpollError listFolderLongpollError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listFolderLongpollError));
        if (listFolderLongpollError != null) {
            this.errorValue = listFolderLongpollError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
