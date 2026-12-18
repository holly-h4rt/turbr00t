package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BaseTagErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final BaseTagError errorValue;

    public BaseTagErrorException(String str, String str2, LocalizedText localizedText, BaseTagError baseTagError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, baseTagError));
        if (baseTagError != null) {
            this.errorValue = baseTagError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
