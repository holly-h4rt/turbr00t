package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RelinquishFileMembershipErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RelinquishFileMembershipError errorValue;

    public RelinquishFileMembershipErrorException(String str, String str2, LocalizedText localizedText, RelinquishFileMembershipError relinquishFileMembershipError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, relinquishFileMembershipError));
        if (relinquishFileMembershipError != null) {
            this.errorValue = relinquishFileMembershipError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
