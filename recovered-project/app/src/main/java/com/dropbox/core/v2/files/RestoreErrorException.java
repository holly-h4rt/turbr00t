package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RestoreErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RestoreError errorValue;

    public RestoreErrorException(String str, String str2, LocalizedText localizedText, RestoreError restoreError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, restoreError));
        if (restoreError != null) {
            this.errorValue = restoreError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
