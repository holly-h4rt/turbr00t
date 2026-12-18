package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PreviewErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final PreviewError errorValue;

    public PreviewErrorException(String str, String str2, LocalizedText localizedText, PreviewError previewError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, previewError));
        if (previewError != null) {
            this.errorValue = previewError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
