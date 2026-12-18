package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.SharingAllowlistAddArgs;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharingAllowlistAddBuilder {
    private final SharingAllowlistAddArgs.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public SharingAllowlistAddBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, SharingAllowlistAddArgs.Builder builder) {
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

    public SharingAllowlistAddResponse start() {
        return this._client.sharingAllowlistAdd(this._builder.build());
    }

    public SharingAllowlistAddBuilder withDomains(List<String> list) {
        this._builder.withDomains(list);
        return this;
    }

    public SharingAllowlistAddBuilder withEmails(List<String> list) {
        this._builder.withEmails(list);
        return this;
    }
}
