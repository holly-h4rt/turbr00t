package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFileMembersContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListFileMembersContinueError errorValue;

    public ListFileMembersContinueErrorException(String str, String str2, LocalizedText localizedText, ListFileMembersContinueError listFileMembersContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listFileMembersContinueError));
        if (listFileMembersContinueError != null) {
            this.errorValue = listFileMembersContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
