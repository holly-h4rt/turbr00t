package com.dropbox.core.v2.files;

import com.dropbox.core.DbxDownloader;
import com.dropbox.core.v2.DbxDownloadStyleBuilder;
import i.jk;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GetPreviewBuilder extends DbxDownloadStyleBuilder<FileMetadata> {
    private final DbxUserFilesRequests _client;
    private final String path;
    private String rev;

    public GetPreviewBuilder(DbxUserFilesRequests dbxUserFilesRequests, String str) {
        if (dbxUserFilesRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserFilesRequests;
        this.path = str;
        this.rev = null;
    }

    @Override // com.dropbox.core.v2.DbxDownloadStyleBuilder
    public DbxDownloader<FileMetadata> start() {
        return this._client.getPreview(new PreviewArg(this.path, this.rev), getHeaders());
    }

    public GetPreviewBuilder withRev(String str) {
        String str2;
        if (str != null) {
            if (str.length() >= 9) {
                str2 = Pattern.matches("[0-9a-f]+", str) ? "String 'rev' is shorter than 9" : "String 'rev' does not match pattern";
            }
            jk.m6316(str2);
            return null;
        }
        this.rev = str;
        return this;
    }
}
