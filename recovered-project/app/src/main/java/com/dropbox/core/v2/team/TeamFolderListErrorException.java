package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderListErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamFolderListError errorValue;

    public TeamFolderListErrorException(String str, String str2, LocalizedText localizedText, TeamFolderListError teamFolderListError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamFolderListError));
        if (teamFolderListError != null) {
            this.errorValue = teamFolderListError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
