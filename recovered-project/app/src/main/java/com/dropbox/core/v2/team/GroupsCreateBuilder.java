package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.GroupCreateArg;
import com.dropbox.core.v2.teamcommon.GroupManagementType;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupsCreateBuilder {
    private final GroupCreateArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public GroupsCreateBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, GroupCreateArg.Builder builder) {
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
        return this._client.groupsCreate(this._builder.build());
    }

    public GroupsCreateBuilder withAddCreatorAsOwner(Boolean bool) {
        this._builder.withAddCreatorAsOwner(bool);
        return this;
    }

    public GroupsCreateBuilder withGroupExternalId(String str) {
        this._builder.withGroupExternalId(str);
        return this;
    }

    public GroupsCreateBuilder withGroupManagementType(GroupManagementType groupManagementType) {
        this._builder.withGroupManagementType(groupManagementType);
        return this;
    }
}
