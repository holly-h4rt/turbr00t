package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupsGetInfoErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GroupsGetInfoError errorValue;

    public GroupsGetInfoErrorException(String str, String str2, LocalizedText localizedText, GroupsGetInfoError groupsGetInfoError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, groupsGetInfoError));
        if (groupsGetInfoError != null) {
            this.errorValue = groupsGetInfoError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
