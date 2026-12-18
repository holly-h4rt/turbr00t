package com.dropbox.core.v2.files;

import com.dropbox.core.DbxDownloader;
import com.dropbox.core.v2.DbxDownloadStyleBuilder;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DownloadZipBuilder extends DbxDownloadStyleBuilder<DownloadZipResult> {
    private final DbxUserFilesRequests _client;
    private final String path;

    public DownloadZipBuilder(DbxUserFilesRequests dbxUserFilesRequests, String str) {
        if (dbxUserFilesRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserFilesRequests;
        this.path = str;
    }

    @Override // com.dropbox.core.v2.DbxDownloadStyleBuilder
    public DbxDownloader<DownloadZipResult> start() {
        return this._client.downloadZip(new DownloadZipArg(this.path), getHeaders());
    }
}
