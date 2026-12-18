package com.dropbox.core.v2.files;

import com.dropbox.core.DbxDownloader;
import com.dropbox.core.v2.DbxDownloadStyleBuilder;
import com.dropbox.core.v2.files.ThumbnailV2Arg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxAppGetThumbnailV2Builder extends DbxDownloadStyleBuilder<PreviewResult> {
    private final ThumbnailV2Arg.Builder _builder;
    private final DbxAppFilesRequests _client;

    public DbxAppGetThumbnailV2Builder(DbxAppFilesRequests dbxAppFilesRequests, ThumbnailV2Arg.Builder builder) {
        if (dbxAppFilesRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxAppFilesRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.DbxDownloadStyleBuilder
    public DbxDownloader<PreviewResult> start() {
        return this._client.getThumbnailV2(this._builder.build(), getHeaders());
    }

    public DbxAppGetThumbnailV2Builder withFormat(ThumbnailFormat thumbnailFormat) {
        this._builder.withFormat(thumbnailFormat);
        return this;
    }

    public DbxAppGetThumbnailV2Builder withMode(ThumbnailMode thumbnailMode) {
        this._builder.withMode(thumbnailMode);
        return this;
    }

    public DbxAppGetThumbnailV2Builder withSize(ThumbnailSize thumbnailSize) {
        this._builder.withSize(thumbnailSize);
        return this;
    }
}
