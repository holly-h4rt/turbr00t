package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupCreateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GroupCreateError errorValue;

    public GroupCreateErrorException(String str, String str2, LocalizedText localizedText, GroupCreateError groupCreateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, groupCreateError));
        if (groupCreateError != null) {
            this.errorValue = groupCreateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
