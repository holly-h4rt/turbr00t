package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.SharingAllowlistRemoveArgs;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharingAllowlistRemoveBuilder {
    private final SharingAllowlistRemoveArgs.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public SharingAllowlistRemoveBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, SharingAllowlistRemoveArgs.Builder builder) {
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

    public SharingAllowlistRemoveResponse start() {
        return this._client.sharingAllowlistRemove(this._builder.build());
    }

    public SharingAllowlistRemoveBuilder withDomains(List<String> list) {
        this._builder.withDomains(list);
        return this;
    }

    public SharingAllowlistRemoveBuilder withEmails(List<String> list) {
        this._builder.withEmails(list);
        return this;
    }
}
