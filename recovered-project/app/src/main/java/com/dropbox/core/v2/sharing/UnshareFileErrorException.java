package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UnshareFileErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final UnshareFileError errorValue;

    public UnshareFileErrorException(String str, String str2, LocalizedText localizedText, UnshareFileError unshareFileError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, unshareFileError));
        if (unshareFileError != null) {
            this.errorValue = unshareFileError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
