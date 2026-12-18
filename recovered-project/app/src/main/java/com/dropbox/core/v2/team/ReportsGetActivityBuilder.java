package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.DateRange;
import i.jk;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ReportsGetActivityBuilder {
    private final DateRange.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public ReportsGetActivityBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, DateRange.Builder builder) {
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

    public GetActivityReport start() {
        return this._client.reportsGetActivity(this._builder.build());
    }

    public ReportsGetActivityBuilder withEndDate(Date date) {
        this._builder.withEndDate(date);
        return this;
    }

    public ReportsGetActivityBuilder withStartDate(Date date) {
        this._builder.withStartDate(date);
        return this;
    }
}
