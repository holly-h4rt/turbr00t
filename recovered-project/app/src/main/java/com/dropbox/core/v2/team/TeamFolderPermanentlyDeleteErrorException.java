package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderPermanentlyDeleteErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamFolderPermanentlyDeleteError errorValue;

    public TeamFolderPermanentlyDeleteErrorException(String str, String str2, LocalizedText localizedText, TeamFolderPermanentlyDeleteError teamFolderPermanentlyDeleteError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamFolderPermanentlyDeleteError));
        if (teamFolderPermanentlyDeleteError != null) {
            this.errorValue = teamFolderPermanentlyDeleteError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
