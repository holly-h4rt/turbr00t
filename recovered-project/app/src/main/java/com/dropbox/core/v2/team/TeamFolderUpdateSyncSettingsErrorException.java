package com.dropbox.core.v2.team;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.LocalizedText;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderUpdateSyncSettingsErrorException extends DbxApiException {
    private static final long serialVersionUID = 0;
    public final TeamFolderUpdateSyncSettingsError errorValue;

    public TeamFolderUpdateSyncSettingsErrorException(String str, String str2, LocalizedText localizedText, TeamFolderUpdateSyncSettingsError teamFolderUpdateSyncSettingsError) {
        super(str2, localizedText, DbxApiException.buildMessage(str, localizedText, teamFolderUpdateSyncSettingsError));
        if (teamFolderUpdateSyncSettingsError != null) {
            this.errorValue = teamFolderUpdateSyncSettingsError;
        } else {
            jk.m6313("errorValue");
            throw null;
        }
    }
}
