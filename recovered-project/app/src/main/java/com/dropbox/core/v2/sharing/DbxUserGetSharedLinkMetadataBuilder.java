package com.dropbox.core.v2.sharing;

import com.dropbox.core.v2.sharing.GetSharedLinkMetadataArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxUserGetSharedLinkMetadataBuilder {
    private final GetSharedLinkMetadataArg.Builder _builder;
    private final DbxUserSharingRequests _client;

    public DbxUserGetSharedLinkMetadataBuilder(DbxUserSharingRequests dbxUserSharingRequests, GetSharedLinkMetadataArg.Builder builder) {
        if (dbxUserSharingRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserSharingRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public SharedLinkMetadata start() {
        return this._client.getSharedLinkMetadata(this._builder.build());
    }

    public DbxUserGetSharedLinkMetadataBuilder withLinkPassword(String str) {
        this._builder.withLinkPassword(str);
        return this;
    }

    public DbxUserGetSharedLinkMetadataBuilder withPath(String str) {
        this._builder.withPath(str);
        return this;
    }
}
