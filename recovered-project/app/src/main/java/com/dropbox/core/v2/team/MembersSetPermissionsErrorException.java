package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSetPermissionsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersSetPermissionsError errorValue;

    public MembersSetPermissionsErrorException(String str, String str2, LocalizedText localizedText, MembersSetPermissionsError membersSetPermissionsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersSetPermissionsError));
        if (membersSetPermissionsError != null) {
            this.errorValue = membersSetPermissionsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
