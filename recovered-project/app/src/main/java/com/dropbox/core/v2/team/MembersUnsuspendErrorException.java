package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersUnsuspendErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersUnsuspendError errorValue;

    public MembersUnsuspendErrorException(String str, String str2, LocalizedText localizedText, MembersUnsuspendError membersUnsuspendError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersUnsuspendError));
        if (membersUnsuspendError != null) {
            this.errorValue = membersUnsuspendError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
