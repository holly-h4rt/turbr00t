package com.dropbox.core.v2.team;

import com.dropbox.core.v2.files.ContentSyncSettingArg;
import com.dropbox.core.v2.files.SyncSettingArg;
import com.dropbox.core.v2.team.TeamFolderUpdateSyncSettingsArg;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderUpdateSyncSettingsBuilder {
    private final TeamFolderUpdateSyncSettingsArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public TeamFolderUpdateSyncSettingsBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, TeamFolderUpdateSyncSettingsArg.Builder builder) {
        if (dbxTeamTeamRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxTeamTeamRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public TeamFolderMetadata start() {
        return this._client.teamFolderUpdateSyncSettings(this._builder.build());
    }

    public TeamFolderUpdateSyncSettingsBuilder withContentSyncSettings(List<ContentSyncSettingArg> list) {
        this._builder.withContentSyncSettings(list);
        return this;
    }

    public TeamFolderUpdateSyncSettingsBuilder withSyncSetting(SyncSettingArg syncSettingArg) {
        this._builder.withSyncSetting(syncSettingArg);
        return this;
    }
}
