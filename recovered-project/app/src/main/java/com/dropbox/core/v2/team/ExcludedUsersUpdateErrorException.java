package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ExcludedUsersUpdateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ExcludedUsersUpdateError errorValue;

    public ExcludedUsersUpdateErrorException(String str, String str2, LocalizedText localizedText, ExcludedUsersUpdateError excludedUsersUpdateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, excludedUsersUpdateError));
        if (excludedUsersUpdateError != null) {
            this.errorValue = excludedUsersUpdateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
