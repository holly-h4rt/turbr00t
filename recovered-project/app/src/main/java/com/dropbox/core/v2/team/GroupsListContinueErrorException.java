package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupsListContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GroupsListContinueError errorValue;

    public GroupsListContinueErrorException(String str, String str2, LocalizedText localizedText, GroupsListContinueError groupsListContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, groupsListContinueError));
        if (groupsListContinueError != null) {
            this.errorValue = groupsListContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
