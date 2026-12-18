package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateFolderErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final CreateFolderError errorValue;

    public CreateFolderErrorException(String str, String str2, LocalizedText localizedText, CreateFolderError createFolderError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, createFolderError));
        if (createFolderError != null) {
            this.errorValue = createFolderError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
