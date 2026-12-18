package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddPropertiesErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final AddPropertiesError errorValue;

    public AddPropertiesErrorException(String str, String str2, LocalizedText localizedText, AddPropertiesError addPropertiesError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, addPropertiesError));
        if (addPropertiesError != null) {
            this.errorValue = addPropertiesError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
