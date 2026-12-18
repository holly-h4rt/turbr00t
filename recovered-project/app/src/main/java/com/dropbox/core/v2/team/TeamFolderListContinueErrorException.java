package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderListContinueErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamFolderListContinueError errorValue;

    public TeamFolderListContinueErrorException(String str, String str2, LocalizedText localizedText, TeamFolderListContinueError teamFolderListContinueError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamFolderListContinueError));
        if (teamFolderListContinueError != null) {
            this.errorValue = teamFolderListContinueError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
