package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadSessionAppendErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UploadSessionAppendError errorValue;

    public UploadSessionAppendErrorException(String str, String str2, LocalizedText localizedText, UploadSessionAppendError uploadSessionAppendError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, uploadSessionAppendError));
        if (uploadSessionAppendError != null) {
            this.errorValue = uploadSessionAppendError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
