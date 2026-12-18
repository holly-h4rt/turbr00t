package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RevokeDeviceSessionBatchErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RevokeDeviceSessionBatchError errorValue;

    public RevokeDeviceSessionBatchErrorException(String str, String str2, LocalizedText localizedText, RevokeDeviceSessionBatchError revokeDeviceSessionBatchError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, revokeDeviceSessionBatchError));
        if (revokeDeviceSessionBatchError != null) {
            this.errorValue = revokeDeviceSessionBatchError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
