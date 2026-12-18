package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ExcludedUsersListErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ExcludedUsersListError errorValue;

    public ExcludedUsersListErrorException(String str, String str2, LocalizedText localizedText, ExcludedUsersListError excludedUsersListError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, excludedUsersListError));
        if (excludedUsersListError != null) {
            this.errorValue = excludedUsersListError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
