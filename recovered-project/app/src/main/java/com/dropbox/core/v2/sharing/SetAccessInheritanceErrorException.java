package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SetAccessInheritanceErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SetAccessInheritanceError errorValue;

    public SetAccessInheritanceErrorException(String str, String str2, LocalizedText localizedText, SetAccessInheritanceError setAccessInheritanceError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, setAccessInheritanceError));
        if (setAccessInheritanceError != null) {
            this.errorValue = setAccessInheritanceError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
