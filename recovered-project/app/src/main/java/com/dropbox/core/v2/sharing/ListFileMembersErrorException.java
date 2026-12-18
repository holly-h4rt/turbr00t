package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFileMembersErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListFileMembersError errorValue;

    public ListFileMembersErrorException(String str, String str2, LocalizedText localizedText, ListFileMembersError listFileMembersError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listFileMembersError));
        if (listFileMembersError != null) {
            this.errorValue = listFileMembersError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
