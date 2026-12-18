package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.MembersListArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersListV2Builder {
    private final MembersListArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public MembersListV2Builder(DbxTeamTeamRequests dbxTeamTeamRequests, MembersListArg.Builder builder) {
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

    public MembersListV2Result start() {
        return this._client.membersListV2(this._builder.build());
    }

    public MembersListV2Builder withIncludeRemoved(Boolean bool) {
        this._builder.withIncludeRemoved(bool);
        return this;
    }

    public MembersListV2Builder withLimit(Long l) {
        this._builder.withLimit(l);
        return this;
    }
}
