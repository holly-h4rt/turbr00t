package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MountFolderErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MountFolderError errorValue;

    public MountFolderErrorException(String str, String str2, LocalizedText localizedText, MountFolderError mountFolderError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, mountFolderError));
        if (mountFolderError != null) {
            this.errorValue = mountFolderError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
