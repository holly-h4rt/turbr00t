package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.ListRevisionsArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListRevisionsBuilder {
    private final ListRevisionsArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public ListRevisionsBuilder(DbxUserFilesRequests dbxUserFilesRequests, ListRevisionsArg.Builder builder) {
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

    public ListRevisionsResult start() {
        return this._client.listRevisions(this._builder.build());
    }

    public ListRevisionsBuilder withLimit(Long l) {
        this._builder.withLimit(l);
        return this;
    }

    public ListRevisionsBuilder withMode(ListRevisionsMode listRevisionsMode) {
        this._builder.withMode(listRevisionsMode);
        return this;
    }
}
