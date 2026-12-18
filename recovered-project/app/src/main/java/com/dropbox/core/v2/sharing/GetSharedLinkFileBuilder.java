package com.dropbox.core.v2.sharing;

import com.dropbox.core.DbxDownloader;
import com.dropbox.core.v2.DbxDownloadStyleBuilder;
import com.dropbox.core.v2.sharing.GetSharedLinkMetadataArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetSharedLinkFileBuilder extends DbxDownloadStyleBuilder<SharedLinkMetadata> {
    private final GetSharedLinkMetadataArg.Builder _builder;
    private final DbxUserSharingRequests _client;

    public GetSharedLinkFileBuilder(DbxUserSharingRequests dbxUserSharingRequests, GetSharedLinkMetadataArg.Builder builder) {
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

    @Override // com.dropbox.core.v2.DbxDownloadStyleBuilder
    public DbxDownloader<SharedLinkMetadata> start() {
        return this._client.getSharedLinkFile(this._builder.build(), getHeaders());
    }

    public GetSharedLinkFileBuilder withLinkPassword(String str) {
        this._builder.withLinkPassword(str);
        return this;
    }

    public GetSharedLinkFileBuilder withPath(String str) {
        this._builder.withPath(str);
        return this;
    }
}
