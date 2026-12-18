package com.dropbox.core.v2.filerequests;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateFileRequestErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final CreateFileRequestError errorValue;

    public CreateFileRequestErrorException(String str, String str2, LocalizedText localizedText, CreateFileRequestError createFileRequestError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, createFileRequestError));
        if (createFileRequestError != null) {
            this.errorValue = createFileRequestError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
