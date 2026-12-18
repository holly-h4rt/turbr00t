package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.MembersSetProfileArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSetProfileV2Builder {
    private final MembersSetProfileArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public MembersSetProfileV2Builder(DbxTeamTeamRequests dbxTeamTeamRequests, MembersSetProfileArg.Builder builder) {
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

    public TeamMemberInfoV2Result start() {
        return this._client.membersSetProfileV2(this._builder.build());
    }

    public MembersSetProfileV2Builder withNewEmail(String str) {
        this._builder.withNewEmail(str);
        return this;
    }

    public MembersSetProfileV2Builder withNewExternalId(String str) {
        this._builder.withNewExternalId(str);
        return this;
    }

    public MembersSetProfileV2Builder withNewGivenName(String str) {
        this._builder.withNewGivenName(str);
        return this;
    }

    public MembersSetProfileV2Builder withNewIsDirectoryRestricted(Boolean bool) {
        this._builder.withNewIsDirectoryRestricted(bool);
        return this;
    }

    public MembersSetProfileV2Builder withNewPersistentId(String str) {
        this._builder.withNewPersistentId(str);
        return this;
    }

    public MembersSetProfileV2Builder withNewSurname(String str) {
        this._builder.withNewSurname(str);
        return this;
    }
}
