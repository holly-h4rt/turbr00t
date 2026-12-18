package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupSelectorErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final GroupSelectorError errorValue;

    public GroupSelectorErrorException(String str, String str2, LocalizedText localizedText, GroupSelectorError groupSelectorError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, groupSelectorError));
        if (groupSelectorError != null) {
            this.errorValue = groupSelectorError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
