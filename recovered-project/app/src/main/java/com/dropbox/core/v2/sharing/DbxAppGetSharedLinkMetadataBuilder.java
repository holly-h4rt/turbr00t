package com.dropbox.core.v2.sharing;

import com.dropbox.core.v2.sharing.GetSharedLinkMetadataArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxAppGetSharedLinkMetadataBuilder {
    private final GetSharedLinkMetadataArg.Builder _builder;
    private final DbxAppSharingRequests _client;

    public DbxAppGetSharedLinkMetadataBuilder(DbxAppSharingRequests dbxAppSharingRequests, GetSharedLinkMetadataArg.Builder builder) {
        if (dbxAppSharingRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxAppSharingRequests;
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

    public DbxAppGetSharedLinkMetadataBuilder withLinkPassword(String str) {
        this._builder.withLinkPassword(str);
        return this;
    }

    public DbxAppGetSharedLinkMetadataBuilder withPath(String str) {
        this._builder.withPath(str);
        return this;
    }
}
