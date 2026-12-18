package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupDeleteErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GroupDeleteError errorValue;

    public GroupDeleteErrorException(String str, String str2, LocalizedText localizedText, GroupDeleteError groupDeleteError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, groupDeleteError));
        if (groupDeleteError != null) {
            this.errorValue = groupDeleteError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
