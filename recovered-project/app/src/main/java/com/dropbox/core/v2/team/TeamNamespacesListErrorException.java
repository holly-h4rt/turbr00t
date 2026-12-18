package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamNamespacesListErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamNamespacesListError errorValue;

    public TeamNamespacesListErrorException(String str, String str2, LocalizedText localizedText, TeamNamespacesListError teamNamespacesListError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamNamespacesListError));
        if (teamNamespacesListError != null) {
            this.errorValue = teamNamespacesListError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
