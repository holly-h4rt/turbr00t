package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSendWelcomeErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersSendWelcomeError errorValue;

    public MembersSendWelcomeErrorException(String str, String str2, LocalizedText localizedText, MembersSendWelcomeError membersSendWelcomeError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersSendWelcomeError));
        if (membersSendWelcomeError != null) {
            this.errorValue = membersSendWelcomeError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
