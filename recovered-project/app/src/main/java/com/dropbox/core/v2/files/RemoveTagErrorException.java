package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RemoveTagErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RemoveTagError errorValue;

    public RemoveTagErrorException(String str, String str2, LocalizedText localizedText, RemoveTagError removeTagError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, removeTagError));
        if (removeTagError != null) {
            this.errorValue = removeTagError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
