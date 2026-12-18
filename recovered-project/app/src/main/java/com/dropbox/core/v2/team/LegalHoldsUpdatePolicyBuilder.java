package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.LegalHoldsPolicyUpdateArg;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsUpdatePolicyBuilder {
    private final LegalHoldsPolicyUpdateArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public LegalHoldsUpdatePolicyBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, LegalHoldsPolicyUpdateArg.Builder builder) {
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

    public LegalHoldPolicy start() {
        return this._client.legalHoldsUpdatePolicy(this._builder.build());
    }

    public LegalHoldsUpdatePolicyBuilder withDescription(String str) {
        this._builder.withDescription(str);
        return this;
    }

    public LegalHoldsUpdatePolicyBuilder withMembers(List<String> list) {
        this._builder.withMembers(list);
        return this;
    }

    public LegalHoldsUpdatePolicyBuilder withName(String str) {
        this._builder.withName(str);
        return this;
    }
}
