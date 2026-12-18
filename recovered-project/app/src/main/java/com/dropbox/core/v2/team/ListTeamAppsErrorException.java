package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListTeamAppsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final ListTeamAppsError errorValue;

    public ListTeamAppsErrorException(String str, String str2, LocalizedText localizedText, ListTeamAppsError listTeamAppsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, listTeamAppsError));
        if (listTeamAppsError != null) {
            this.errorValue = listTeamAppsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
