package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UpdatePropertiesErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UpdatePropertiesError errorValue;

    public UpdatePropertiesErrorException(String str, String str2, LocalizedText localizedText, UpdatePropertiesError updatePropertiesError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, updatePropertiesError));
        if (updatePropertiesError != null) {
            this.errorValue = updatePropertiesError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
