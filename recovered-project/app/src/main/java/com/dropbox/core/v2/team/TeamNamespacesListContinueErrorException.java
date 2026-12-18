package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamNamespacesListContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamNamespacesListContinueError errorValue;

    public TeamNamespacesListContinueErrorException(String str, String str2, LocalizedText localizedText, TeamNamespacesListContinueError teamNamespacesListContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamNamespacesListContinueError));
        if (teamNamespacesListContinueError != null) {
            this.errorValue = teamNamespacesListContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
