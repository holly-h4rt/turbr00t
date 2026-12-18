package com.dropbox.core.v2.team;

import com.dropbox.core.v2.async.LaunchEmptyResult;
import com.dropbox.core.v2.team.MembersRemoveArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersRemoveBuilder {
    private final MembersRemoveArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public MembersRemoveBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, MembersRemoveArg.Builder builder) {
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

    public LaunchEmptyResult start() {
        return this._client.membersRemove(this._builder.build());
    }

    public MembersRemoveBuilder withKeepAccount(Boolean bool) {
        this._builder.withKeepAccount(bool);
        return this;
    }

    public MembersRemoveBuilder withRetainTeamShares(Boolean bool) {
        this._builder.withRetainTeamShares(bool);
        return this;
    }

    public MembersRemoveBuilder withTransferAdminId(UserSelectorArg userSelectorArg) {
        this._builder.withTransferAdminId(userSelectorArg);
        return this;
    }

    public MembersRemoveBuilder withTransferDestId(UserSelectorArg userSelectorArg) {
        this._builder.withTransferDestId(userSelectorArg);
        return this;
    }

    public MembersRemoveBuilder withWipeData(Boolean bool) {
        this._builder.withWipeData(bool);
        return this;
    }
}
