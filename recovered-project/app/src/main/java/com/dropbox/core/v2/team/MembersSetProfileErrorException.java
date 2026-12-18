package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSetProfileErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersSetProfileError errorValue;

    public MembersSetProfileErrorException(String str, String str2, LocalizedText localizedText, MembersSetProfileError membersSetProfileError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersSetProfileError));
        if (membersSetProfileError != null) {
            this.errorValue = membersSetProfileError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
