package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.ListMemberDevicesArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DevicesListMemberDevicesBuilder {
    private final ListMemberDevicesArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public DevicesListMemberDevicesBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, ListMemberDevicesArg.Builder builder) {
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

    public ListMemberDevicesResult start() {
        return this._client.devicesListMemberDevices(this._builder.build());
    }

    public DevicesListMemberDevicesBuilder withIncludeDesktopClients(Boolean bool) {
        this._builder.withIncludeDesktopClients(bool);
        return this;
    }

    public DevicesListMemberDevicesBuilder withIncludeMobileClients(Boolean bool) {
        this._builder.withIncludeMobileClients(bool);
        return this;
    }

    public DevicesListMemberDevicesBuilder withIncludeWebSessions(Boolean bool) {
        this._builder.withIncludeWebSessions(bool);
        return this;
    }
}
