package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupMembersAddErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GroupMembersAddError errorValue;

    public GroupMembersAddErrorException(String str, String str2, LocalizedText localizedText, GroupMembersAddError groupMembersAddError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, groupMembersAddError));
        if (groupMembersAddError != null) {
            this.errorValue = groupMembersAddError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
