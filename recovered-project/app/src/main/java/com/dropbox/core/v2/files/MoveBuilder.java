package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.RelocationArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MoveBuilder {
    private final RelocationArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public MoveBuilder(DbxUserFilesRequests dbxUserFilesRequests, RelocationArg.Builder builder) {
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

    public Metadata start() {
        return this._client.move(this._builder.build());
    }

    public MoveBuilder withAllowOwnershipTransfer(Boolean bool) {
        this._builder.withAllowOwnershipTransfer(bool);
        return this;
    }

    public MoveBuilder withAllowSharedFolder(Boolean bool) {
        this._builder.withAllowSharedFolder(bool);
        return this;
    }

    public MoveBuilder withAutorename(Boolean bool) {
        this._builder.withAutorename(bool);
        return this;
    }
}
