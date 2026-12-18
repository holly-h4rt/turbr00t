package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RevokeSharedLinkErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RevokeSharedLinkError errorValue;

    public RevokeSharedLinkErrorException(String str, String str2, LocalizedText localizedText, RevokeSharedLinkError revokeSharedLinkError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, revokeSharedLinkError));
        if (revokeSharedLinkError != null) {
            this.errorValue = revokeSharedLinkError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
