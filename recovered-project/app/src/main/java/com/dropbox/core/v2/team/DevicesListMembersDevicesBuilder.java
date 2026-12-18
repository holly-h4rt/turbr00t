package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.ListMembersDevicesArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DevicesListMembersDevicesBuilder {
    private final ListMembersDevicesArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public DevicesListMembersDevicesBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, ListMembersDevicesArg.Builder builder) {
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

    public ListMembersDevicesResult start() {
        return this._client.devicesListMembersDevices(this._builder.build());
    }

    public DevicesListMembersDevicesBuilder withCursor(String str) {
        this._builder.withCursor(str);
        return this;
    }

    public DevicesListMembersDevicesBuilder withIncludeDesktopClients(Boolean bool) {
        this._builder.withIncludeDesktopClients(bool);
        return this;
    }

    public DevicesListMembersDevicesBuilder withIncludeMobileClients(Boolean bool) {
        this._builder.withIncludeMobileClients(bool);
        return this;
    }

    public DevicesListMembersDevicesBuilder withIncludeWebSessions(Boolean bool) {
        this._builder.withIncludeWebSessions(bool);
        return this;
    }
}
