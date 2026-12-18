package com.dropbox.core.v2.files;

import com.dropbox.core.DbxUploader;
import com.dropbox.core.v2.DbxUploadStyleBuilder;
import com.dropbox.core.v2.files.UploadSessionStartArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadSessionStartBuilder extends DbxUploadStyleBuilder<UploadSessionStartResult, UploadSessionStartError, UploadSessionStartErrorException> {
    private final UploadSessionStartArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public UploadSessionStartBuilder(DbxUserFilesRequests dbxUserFilesRequests, UploadSessionStartArg.Builder builder) {
        if (dbxUserFilesRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserFilesRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.DbxUploadStyleBuilder
    public DbxUploader<UploadSessionStartResult, UploadSessionStartError, UploadSessionStartErrorException> start() {
        return this._client.uploadSessionStart(this._builder.build());
    }

    public UploadSessionStartBuilder withClose(Boolean bool) {
        this._builder.withClose(bool);
        return this;
    }

    public UploadSessionStartBuilder withContentHash(String str) {
        this._builder.withContentHash(str);
        return this;
    }

    public UploadSessionStartBuilder withSessionType(UploadSessionType uploadSessionType) {
        this._builder.withSessionType(uploadSessionType);
        return this;
    }
}
