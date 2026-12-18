package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupMembersRemoveErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GroupMembersRemoveError errorValue;

    public GroupMembersRemoveErrorException(String str, String str2, LocalizedText localizedText, GroupMembersRemoveError groupMembersRemoveError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, groupMembersRemoveError));
        if (groupMembersRemoveError != null) {
            this.errorValue = groupMembersRemoveError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
