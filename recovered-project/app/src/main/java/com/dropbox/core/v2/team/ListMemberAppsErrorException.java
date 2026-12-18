package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListMemberAppsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListMemberAppsError errorValue;

    public ListMemberAppsErrorException(String str, String str2, LocalizedText localizedText, ListMemberAppsError listMemberAppsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listMemberAppsError));
        if (listMemberAppsError != null) {
            this.errorValue = listMemberAppsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
