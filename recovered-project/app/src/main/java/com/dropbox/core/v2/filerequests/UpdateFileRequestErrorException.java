package com.dropbox.core.v2.filerequests;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UpdateFileRequestErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UpdateFileRequestError errorValue;

    public UpdateFileRequestErrorException(String str, String str2, LocalizedText localizedText, UpdateFileRequestError updateFileRequestError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, updateFileRequestError));
        if (updateFileRequestError != null) {
            this.errorValue = updateFileRequestError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
