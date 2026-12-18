package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupMemberSetAccessTypeErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GroupMemberSetAccessTypeError errorValue;

    public GroupMemberSetAccessTypeErrorException(String str, String str2, LocalizedText localizedText, GroupMemberSetAccessTypeError groupMemberSetAccessTypeError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, groupMemberSetAccessTypeError));
        if (groupMemberSetAccessTypeError != null) {
            this.errorValue = groupMemberSetAccessTypeError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
