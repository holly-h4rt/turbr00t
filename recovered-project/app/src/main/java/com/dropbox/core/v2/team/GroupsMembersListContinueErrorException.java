package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupsMembersListContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GroupsMembersListContinueError errorValue;

    public GroupsMembersListContinueErrorException(String str, String str2, LocalizedText localizedText, GroupsMembersListContinueError groupsMembersListContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, groupsMembersListContinueError));
        if (groupsMembersListContinueError != null) {
            this.errorValue = groupsMembersListContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
