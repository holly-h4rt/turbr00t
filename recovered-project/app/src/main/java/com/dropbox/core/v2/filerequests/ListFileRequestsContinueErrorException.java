package com.dropbox.core.v2.filerequests;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFileRequestsContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListFileRequestsContinueError errorValue;

    public ListFileRequestsContinueErrorException(String str, String str2, LocalizedText localizedText, ListFileRequestsContinueError listFileRequestsContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listFileRequestsContinueError));
        if (listFileRequestsContinueError != null) {
            this.errorValue = listFileRequestsContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
