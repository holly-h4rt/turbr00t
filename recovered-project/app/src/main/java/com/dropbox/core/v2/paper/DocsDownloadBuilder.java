package com.dropbox.core.v2.paper;

import com.dropbox.core.DbxDownloader;
import com.dropbox.core.v2.DbxDownloadStyleBuilder;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DocsDownloadBuilder extends DbxDownloadStyleBuilder<PaperDocExportResult> {
    private final DbxUserPaperRequests _client;
    private final String docId;
    private final ExportFormat exportFormat;

    public DocsDownloadBuilder(DbxUserPaperRequests dbxUserPaperRequests, String str, ExportFormat exportFormat) {
        if (dbxUserPaperRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserPaperRequests;
        this.docId = str;
        this.exportFormat = exportFormat;
    }

    @Override // com.dropbox.core.v2.DbxDownloadStyleBuilder
    public DbxDownloader<PaperDocExportResult> start() {
        return this._client.docsDownload(new PaperDocExport(this.docId, this.exportFormat), getHeaders());
    }
}
