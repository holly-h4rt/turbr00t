package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UpdateFolderMemberErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UpdateFolderMemberError errorValue;

    public UpdateFolderMemberErrorException(String str, String str2, LocalizedText localizedText, UpdateFolderMemberError updateFolderMemberError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, updateFolderMemberError));
        if (updateFolderMemberError != null) {
            this.errorValue = updateFolderMemberError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
