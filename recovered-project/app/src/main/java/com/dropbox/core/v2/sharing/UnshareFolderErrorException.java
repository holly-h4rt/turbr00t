package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UnshareFolderErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UnshareFolderError errorValue;

    public UnshareFolderErrorException(String str, String str2, LocalizedText localizedText, UnshareFolderError unshareFolderError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, unshareFolderError));
        if (unshareFolderError != null) {
            this.errorValue = unshareFolderError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
