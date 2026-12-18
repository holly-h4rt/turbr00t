package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadSessionFinishErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UploadSessionFinishError errorValue;

    public UploadSessionFinishErrorException(String str, String str2, LocalizedText localizedText, UploadSessionFinishError uploadSessionFinishError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, uploadSessionFinishError));
        if (uploadSessionFinishError != null) {
            this.errorValue = uploadSessionFinishError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
