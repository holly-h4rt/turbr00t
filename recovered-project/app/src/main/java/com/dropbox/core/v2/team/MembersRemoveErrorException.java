package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersRemoveErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersRemoveError errorValue;

    public MembersRemoveErrorException(String str, String str2, LocalizedText localizedText, MembersRemoveError membersRemoveError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersRemoveError));
        if (membersRemoveError != null) {
            this.errorValue = membersRemoveError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
