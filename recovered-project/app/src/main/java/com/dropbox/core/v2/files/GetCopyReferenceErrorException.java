package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetCopyReferenceErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GetCopyReferenceError errorValue;

    public GetCopyReferenceErrorException(String str, String str2, LocalizedText localizedText, GetCopyReferenceError getCopyReferenceError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, getCopyReferenceError));
        if (getCopyReferenceError != null) {
            this.errorValue = getCopyReferenceError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
