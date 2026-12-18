package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListMembersAppsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListMembersAppsError errorValue;

    public ListMembersAppsErrorException(String str, String str2, LocalizedText localizedText, ListMembersAppsError listMembersAppsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listMembersAppsError));
        if (listMembersAppsError != null) {
            this.errorValue = listMembersAppsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
