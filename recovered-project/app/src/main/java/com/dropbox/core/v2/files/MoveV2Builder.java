package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.RelocationArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MoveV2Builder {
    private final RelocationArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public MoveV2Builder(DbxUserFilesRequests dbxUserFilesRequests, RelocationArg.Builder builder) {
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

    public RelocationResult start() {
        return this._client.moveV2(this._builder.build());
    }

    public MoveV2Builder withAllowOwnershipTransfer(Boolean bool) {
        this._builder.withAllowOwnershipTransfer(bool);
        return this;
    }

    public MoveV2Builder withAllowSharedFolder(Boolean bool) {
        this._builder.withAllowSharedFolder(bool);
        return this;
    }

    public MoveV2Builder withAutorename(Boolean bool) {
        this._builder.withAutorename(bool);
        return this;
    }
}
