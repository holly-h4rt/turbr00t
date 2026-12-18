package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.LegalHoldsPolicyCreateArg;
import i.jk;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class LegalHoldsCreatePolicyBuilder {
    private final LegalHoldsPolicyCreateArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public LegalHoldsCreatePolicyBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, LegalHoldsPolicyCreateArg.Builder builder) {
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
        return this._client.legalHoldsCreatePolicy(this._builder.build());
    }

    public LegalHoldsCreatePolicyBuilder withDescription(String str) {
        this._builder.withDescription(str);
        return this;
    }

    public LegalHoldsCreatePolicyBuilder withEndDate(Date date) {
        this._builder.withEndDate(date);
        return this;
    }

    public LegalHoldsCreatePolicyBuilder withStartDate(Date date) {
        this._builder.withStartDate(date);
        return this;
    }
}
