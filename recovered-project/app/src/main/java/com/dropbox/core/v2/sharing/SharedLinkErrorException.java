package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharedLinkErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final SharedLinkError errorValue;

    public SharedLinkErrorException(String str, String str2, LocalizedText localizedText, SharedLinkError sharedLinkError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, sharedLinkError));
        if (sharedLinkError != null) {
            this.errorValue = sharedLinkError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
