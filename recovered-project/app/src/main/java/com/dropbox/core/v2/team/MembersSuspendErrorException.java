package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSuspendErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersSuspendError errorValue;

    public MembersSuspendErrorException(String str, String str2, LocalizedText localizedText, MembersSuspendError membersSuspendError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersSuspendError));
        if (membersSuspendError != null) {
            this.errorValue = membersSuspendError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
