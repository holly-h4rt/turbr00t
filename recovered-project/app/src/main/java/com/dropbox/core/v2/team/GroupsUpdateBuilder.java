package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.GroupUpdateArgs;
import com.dropbox.core.v2.teamcommon.GroupManagementType;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupsUpdateBuilder {
    private final GroupUpdateArgs.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public GroupsUpdateBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, GroupUpdateArgs.Builder builder) {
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

    public GroupFullInfo start() {
        return this._client.groupsUpdate(this._builder.build());
    }

    public GroupsUpdateBuilder withNewGroupExternalId(String str) {
        this._builder.withNewGroupExternalId(str);
        return this;
    }

    public GroupsUpdateBuilder withNewGroupManagementType(GroupManagementType groupManagementType) {
        this._builder.withNewGroupManagementType(groupManagementType);
        return this;
    }

    public GroupsUpdateBuilder withNewGroupName(String str) {
        this._builder.withNewGroupName(str);
        return this;
    }

    public GroupsUpdateBuilder withReturnMembers(Boolean bool) {
        this._builder.withReturnMembers(bool);
        return this;
    }
}
