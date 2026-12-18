package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RelinquishFolderMembershipErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final RelinquishFolderMembershipError errorValue;

    public RelinquishFolderMembershipErrorException(String str, String str2, LocalizedText localizedText, RelinquishFolderMembershipError relinquishFolderMembershipError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, relinquishFolderMembershipError));
        if (relinquishFolderMembershipError != null) {
            this.errorValue = relinquishFolderMembershipError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
