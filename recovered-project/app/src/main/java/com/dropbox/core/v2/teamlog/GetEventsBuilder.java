package com.dropbox.core.v2.teamlog;

import com.dropbox.core.v2.teamcommon.TimeRange;
import com.dropbox.core.v2.teamlog.GetTeamEventsArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GetEventsBuilder {
    private final GetTeamEventsArg.Builder _builder;
    private final DbxTeamTeamLogRequests _client;

    public GetEventsBuilder(DbxTeamTeamLogRequests dbxTeamTeamLogRequests, GetTeamEventsArg.Builder builder) {
        if (dbxTeamTeamLogRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxTeamTeamLogRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public GetTeamEventsResult start() {
        return this._client.getEvents(this._builder.build());
    }

    public GetEventsBuilder withAccountId(String str) {
        this._builder.withAccountId(str);
        return this;
    }

    public GetEventsBuilder withCategory(EventCategory eventCategory) {
        this._builder.withCategory(eventCategory);
        return this;
    }

    public GetEventsBuilder withEventType(EventTypeArg eventTypeArg) {
        this._builder.withEventType(eventTypeArg);
        return this;
    }

    public GetEventsBuilder withLimit(Long l) {
        this._builder.withLimit(l);
        return this;
    }

    public GetEventsBuilder withTime(TimeRange timeRange) {
        this._builder.withTime(timeRange);
        return this;
    }
}
