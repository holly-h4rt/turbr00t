package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersRecoverErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersRecoverError errorValue;

    public MembersRecoverErrorException(String str, String str2, LocalizedText localizedText, MembersRecoverError membersRecoverError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersRecoverError));
        if (membersRecoverError != null) {
            this.errorValue = membersRecoverError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
