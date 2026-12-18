package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SaveUrlErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SaveUrlError errorValue;

    public SaveUrlErrorException(String str, String str2, LocalizedText localizedText, SaveUrlError saveUrlError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, saveUrlError));
        if (saveUrlError != null) {
            this.errorValue = saveUrlError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
