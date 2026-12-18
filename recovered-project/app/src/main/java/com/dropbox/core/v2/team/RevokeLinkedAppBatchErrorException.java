package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RevokeLinkedAppBatchErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RevokeLinkedAppBatchError errorValue;

    public RevokeLinkedAppBatchErrorException(String str, String str2, LocalizedText localizedText, RevokeLinkedAppBatchError revokeLinkedAppBatchError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, revokeLinkedAppBatchError));
        if (revokeLinkedAppBatchError != null) {
            this.errorValue = revokeLinkedAppBatchError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
