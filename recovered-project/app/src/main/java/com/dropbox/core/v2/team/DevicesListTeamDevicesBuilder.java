package com.dropbox.core.v2.team;

import com.dropbox.core.v2.team.ListTeamDevicesArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DevicesListTeamDevicesBuilder {
    private final ListTeamDevicesArg.Builder _builder;
    private final DbxTeamTeamRequests _client;

    public DevicesListTeamDevicesBuilder(DbxTeamTeamRequests dbxTeamTeamRequests, ListTeamDevicesArg.Builder builder) {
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

    public ListTeamDevicesResult start() {
        return this._client.devicesListTeamDevices(this._builder.build());
    }

    public DevicesListTeamDevicesBuilder withCursor(String str) {
        this._builder.withCursor(str);
        return this;
    }

    public DevicesListTeamDevicesBuilder withIncludeDesktopClients(Boolean bool) {
        this._builder.withIncludeDesktopClients(bool);
        return this;
    }

    public DevicesListTeamDevicesBuilder withIncludeMobileClients(Boolean bool) {
        this._builder.withIncludeMobileClients(bool);
        return this;
    }

    public DevicesListTeamDevicesBuilder withIncludeWebSessions(Boolean bool) {
        this._builder.withIncludeWebSessions(bool);
        return this;
    }
}
