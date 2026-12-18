package com.dropbox.core.v2.filerequests;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetFileRequestErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetFileRequestError errorValue;

    public GetFileRequestErrorException(String str, String str2, LocalizedText localizedText, GetFileRequestError getFileRequestError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getFileRequestError));
        if (getFileRequestError != null) {
            this.errorValue = getFileRequestError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
