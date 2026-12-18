package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderArchiveErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamFolderArchiveError errorValue;

    public TeamFolderArchiveErrorException(String str, String str2, LocalizedText localizedText, TeamFolderArchiveError teamFolderArchiveError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamFolderArchiveError));
        if (teamFolderArchiveError != null) {
            this.errorValue = teamFolderArchiveError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
