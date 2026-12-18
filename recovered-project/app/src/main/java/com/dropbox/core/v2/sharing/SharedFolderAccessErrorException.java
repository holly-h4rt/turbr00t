package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharedFolderAccessErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SharedFolderAccessError errorValue;

    public SharedFolderAccessErrorException(String str, String str2, LocalizedText localizedText, SharedFolderAccessError sharedFolderAccessError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, sharedFolderAccessError));
        if (sharedFolderAccessError != null) {
            this.errorValue = sharedFolderAccessError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
