package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class InvalidPropertyGroupErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final InvalidPropertyGroupError errorValue;

    public InvalidPropertyGroupErrorException(String str, String str2, LocalizedText localizedText, InvalidPropertyGroupError invalidPropertyGroupError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, invalidPropertyGroupError));
        if (invalidPropertyGroupError != null) {
            this.errorValue = invalidPropertyGroupError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
