package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.RelocationBatchArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CopyBatchBuilder {
    private final RelocationBatchArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public CopyBatchBuilder(DbxUserFilesRequests dbxUserFilesRequests, RelocationBatchArg.Builder builder) {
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

    public RelocationBatchLaunch start() {
        return this._client.copyBatch(this._builder.build());
    }

    public CopyBatchBuilder withAllowOwnershipTransfer(Boolean bool) {
        this._builder.withAllowOwnershipTransfer(bool);
        return this;
    }

    public CopyBatchBuilder withAllowSharedFolder(Boolean bool) {
        this._builder.withAllowSharedFolder(bool);
        return this;
    }

    public CopyBatchBuilder withAutorename(Boolean bool) {
        this._builder.withAutorename(bool);
        return this;
    }
}
