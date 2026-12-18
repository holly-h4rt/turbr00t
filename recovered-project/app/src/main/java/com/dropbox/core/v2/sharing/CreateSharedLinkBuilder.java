package com.dropbox.core.v2.sharing;

import com.dropbox.core.v2.sharing.CreateSharedLinkArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateSharedLinkBuilder {
    private final CreateSharedLinkArg.Builder _builder;
    private final DbxUserSharingRequests _client;

    public CreateSharedLinkBuilder(DbxUserSharingRequests dbxUserSharingRequests, CreateSharedLinkArg.Builder builder) {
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

    public PathLinkMetadata start() {
        return this._client.createSharedLink(this._builder.build());
    }

    public CreateSharedLinkBuilder withPendingUpload(PendingUploadMode pendingUploadMode) {
        this._builder.withPendingUpload(pendingUploadMode);
        return this;
    }

    public CreateSharedLinkBuilder withShortUrl(Boolean bool) {
        this._builder.withShortUrl(bool);
        return this;
    }
}
