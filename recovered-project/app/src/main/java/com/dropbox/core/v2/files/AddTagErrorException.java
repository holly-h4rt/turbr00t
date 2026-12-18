package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddTagErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final AddTagError errorValue;

    public AddTagErrorException(String str, String str2, LocalizedText localizedText, AddTagError addTagError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, addTagError));
        if (addTagError != null) {
            this.errorValue = addTagError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
