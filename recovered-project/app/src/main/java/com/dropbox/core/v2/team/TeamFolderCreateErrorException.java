package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderCreateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamFolderCreateError errorValue;

    public TeamFolderCreateErrorException(String str, String str2, LocalizedText localizedText, TeamFolderCreateError teamFolderCreateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamFolderCreateError));
        if (teamFolderCreateError != null) {
            this.errorValue = teamFolderCreateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
