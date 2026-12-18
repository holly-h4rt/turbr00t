package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderActivateErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamFolderActivateError errorValue;

    public TeamFolderActivateErrorException(String str, String str2, LocalizedText localizedText, TeamFolderActivateError teamFolderActivateError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamFolderActivateError));
        if (teamFolderActivateError != null) {
            this.errorValue = teamFolderActivateError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
