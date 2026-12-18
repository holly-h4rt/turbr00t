package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddFileMemberErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final AddFileMemberError errorValue;

    public AddFileMemberErrorException(String str, String str2, LocalizedText localizedText, AddFileMemberError addFileMemberError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, addFileMemberError));
        if (addFileMemberError != null) {
            this.errorValue = addFileMemberError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
