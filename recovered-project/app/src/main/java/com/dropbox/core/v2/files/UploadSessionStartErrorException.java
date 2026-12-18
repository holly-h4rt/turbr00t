package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadSessionStartErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UploadSessionStartError errorValue;

    public UploadSessionStartErrorException(String str, String str2, LocalizedText localizedText, UploadSessionStartError uploadSessionStartError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, uploadSessionStartError));
        if (uploadSessionStartError != null) {
            this.errorValue = uploadSessionStartError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
