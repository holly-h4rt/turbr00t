package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RelocationErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RelocationError errorValue;

    public RelocationErrorException(String str, String str2, LocalizedText localizedText, RelocationError relocationError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, relocationError));
        if (relocationError != null) {
            this.errorValue = relocationError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
