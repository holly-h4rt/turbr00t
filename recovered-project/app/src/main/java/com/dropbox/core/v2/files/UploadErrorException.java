package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UploadError errorValue;

    public UploadErrorException(String str, String str2, LocalizedText localizedText, UploadError uploadError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, uploadError));
        if (uploadError != null) {
            this.errorValue = uploadError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
