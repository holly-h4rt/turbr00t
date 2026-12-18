package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersListErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersListError errorValue;

    public MembersListErrorException(String str, String str2, LocalizedText localizedText, MembersListError membersListError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersListError));
        if (membersListError != null) {
            this.errorValue = membersListError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
