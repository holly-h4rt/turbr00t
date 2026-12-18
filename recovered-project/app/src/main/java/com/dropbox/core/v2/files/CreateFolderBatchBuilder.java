package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.CreateFolderBatchArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateFolderBatchBuilder {
    private final CreateFolderBatchArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public CreateFolderBatchBuilder(DbxUserFilesRequests dbxUserFilesRequests, CreateFolderBatchArg.Builder builder) {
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

    public CreateFolderBatchLaunch start() {
        return this._client.createFolderBatch(this._builder.build());
    }

    public CreateFolderBatchBuilder withAutorename(Boolean bool) {
        this._builder.withAutorename(bool);
        return this;
    }

    public CreateFolderBatchBuilder withForceAsync(Boolean bool) {
        this._builder.withForceAsync(bool);
        return this;
    }
}
