package com.dropbox.core.v2.filerequests;

import com.dropbox.core.v2.filerequests.UpdateFileRequestArgs;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UpdateBuilder {
    private final UpdateFileRequestArgs.Builder _builder;
    private final DbxUserFileRequestsRequests _client;

    public UpdateBuilder(DbxUserFileRequestsRequests dbxUserFileRequestsRequests, UpdateFileRequestArgs.Builder builder) {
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
        return this._client.update(this._builder.build());
    }

    public UpdateBuilder withDeadline(UpdateFileRequestDeadline updateFileRequestDeadline) {
        this._builder.withDeadline(updateFileRequestDeadline);
        return this;
    }

    public UpdateBuilder withDescription(String str) {
        this._builder.withDescription(str);
        return this;
    }

    public UpdateBuilder withDestination(String str) {
        this._builder.withDestination(str);
        return this;
    }

    public UpdateBuilder withOpen(Boolean bool) {
        this._builder.withOpen(bool);
        return this;
    }

    public UpdateBuilder withTitle(String str) {
        this._builder.withTitle(str);
        return this;
    }
}
