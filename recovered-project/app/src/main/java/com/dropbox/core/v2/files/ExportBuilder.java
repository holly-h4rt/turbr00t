package com.dropbox.core.v2.files;

import com.dropbox.core.DbxDownloader;
import com.dropbox.core.v2.DbxDownloadStyleBuilder;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ExportBuilder extends DbxDownloadStyleBuilder<ExportResult> {
    private final DbxUserFilesRequests _client;
    private String exportFormat;
    private final String path;

    public ExportBuilder(DbxUserFilesRequests dbxUserFilesRequests, String str) {
        if (dbxUserFilesRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserFilesRequests;
        this.path = str;
        this.exportFormat = null;
    }

    @Override // com.dropbox.core.v2.DbxDownloadStyleBuilder
    public DbxDownloader<ExportResult> start() {
        return this._client.export(new ExportArg(this.path, this.exportFormat), getHeaders());
    }

    public ExportBuilder withExportFormat(String str) {
        this.exportFormat = str;
        return this;
    }
}
