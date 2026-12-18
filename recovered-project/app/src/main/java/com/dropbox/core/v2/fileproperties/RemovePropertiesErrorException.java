package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RemovePropertiesErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RemovePropertiesError errorValue;

    public RemovePropertiesErrorException(String str, String str2, LocalizedText localizedText, RemovePropertiesError removePropertiesError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, removePropertiesError));
        if (removePropertiesError != null) {
            this.errorValue = removePropertiesError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
