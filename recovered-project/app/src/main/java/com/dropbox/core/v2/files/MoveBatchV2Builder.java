package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.MoveBatchArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MoveBatchV2Builder {
    private final MoveBatchArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public MoveBatchV2Builder(DbxUserFilesRequests dbxUserFilesRequests, MoveBatchArg.Builder builder) {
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

    public RelocationBatchV2Launch start() {
        return this._client.moveBatchV2(this._builder.build());
    }

    public MoveBatchV2Builder withAllowOwnershipTransfer(Boolean bool) {
        this._builder.withAllowOwnershipTransfer(bool);
        return this;
    }

    public MoveBatchV2Builder withAutorename(Boolean bool) {
        this._builder.withAutorename(bool);
        return this;
    }
}
