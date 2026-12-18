package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UnmountFolderErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UnmountFolderError errorValue;

    public UnmountFolderErrorException(String str, String str2, LocalizedText localizedText, UnmountFolderError unmountFolderError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, unmountFolderError));
        if (unmountFolderError != null) {
            this.errorValue = unmountFolderError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
