package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFoldersContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListFoldersContinueError errorValue;

    public ListFoldersContinueErrorException(String str, String str2, LocalizedText localizedText, ListFoldersContinueError listFoldersContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listFoldersContinueError));
        if (listFoldersContinueError != null) {
            this.errorValue = listFoldersContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
