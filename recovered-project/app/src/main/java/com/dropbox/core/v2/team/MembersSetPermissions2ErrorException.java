package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSetPermissions2ErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final MembersSetPermissions2Error errorValue;

    public MembersSetPermissions2ErrorException(String str, String str2, LocalizedText localizedText, MembersSetPermissions2Error membersSetPermissions2Error) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, membersSetPermissions2Error));
        if (membersSetPermissions2Error != null) {
            this.errorValue = membersSetPermissions2Error;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
