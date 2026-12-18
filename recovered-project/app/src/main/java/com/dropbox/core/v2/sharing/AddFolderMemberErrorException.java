package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddFolderMemberErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final AddFolderMemberError errorValue;

    public AddFolderMemberErrorException(String str, String str2, LocalizedText localizedText, AddFolderMemberError addFolderMemberError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, addFolderMemberError));
        if (addFolderMemberError != null) {
            this.errorValue = addFolderMemberError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
