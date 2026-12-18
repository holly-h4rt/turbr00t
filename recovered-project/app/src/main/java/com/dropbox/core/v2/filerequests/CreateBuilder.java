package com.dropbox.core.v2.filerequests;

import com.dropbox.core.v2.filerequests.CreateFileRequestArgs;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateBuilder {
    private final CreateFileRequestArgs.Builder _builder;
    private final DbxUserFileRequestsRequests _client;

    public CreateBuilder(DbxUserFileRequestsRequests dbxUserFileRequestsRequests, CreateFileRequestArgs.Builder builder) {
        if (dbxUserFileRequestsRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserFileRequestsRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public FileRequest start() {
        return this._client.create(this._builder.build());
    }

    public CreateBuilder withDeadline(FileRequestDeadline fileRequestDeadline) {
        this._builder.withDeadline(fileRequestDeadline);
        return this;
    }

    public CreateBuilder withDescription(String str) {
        this._builder.withDescription(str);
        return this;
    }

    public CreateBuilder withOpen(Boolean bool) {
        this._builder.withOpen(bool);
        return this;
    }
}
