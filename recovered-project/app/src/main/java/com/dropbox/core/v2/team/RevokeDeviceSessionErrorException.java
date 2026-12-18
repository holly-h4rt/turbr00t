package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RevokeDeviceSessionErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RevokeDeviceSessionError errorValue;

    public RevokeDeviceSessionErrorException(String str, String str2, LocalizedText localizedText, RevokeDeviceSessionError revokeDeviceSessionError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, revokeDeviceSessionError));
        if (revokeDeviceSessionError != null) {
            this.errorValue = revokeDeviceSessionError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
