package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderMembersContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListFolderMembersContinueError errorValue;

    public ListFolderMembersContinueErrorException(String str, String str2, LocalizedText localizedText, ListFolderMembersContinueError listFolderMembersContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listFolderMembersContinueError));
        if (listFolderMembersContinueError != null) {
            this.errorValue = listFolderMembersContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
