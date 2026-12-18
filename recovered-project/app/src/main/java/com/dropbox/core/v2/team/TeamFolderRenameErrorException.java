package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderRenameErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamFolderRenameError errorValue;

    public TeamFolderRenameErrorException(String str, String str2, LocalizedText localizedText, TeamFolderRenameError teamFolderRenameError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamFolderRenameError));
        if (teamFolderRenameError != null) {
            this.errorValue = teamFolderRenameError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
