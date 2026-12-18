package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateSharedLinkErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final CreateSharedLinkError errorValue;

    public CreateSharedLinkErrorException(String str, String str2, LocalizedText localizedText, CreateSharedLinkError createSharedLinkError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, createSharedLinkError));
        if (createSharedLinkError != null) {
            this.errorValue = createSharedLinkError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
