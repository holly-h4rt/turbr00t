package com.dropbox.core.v2.paper;

import com.dropbox.core.v2.paper.ListPaperDocsArgs;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DocsListBuilder {
    private final ListPaperDocsArgs.Builder _builder;
    private final DbxUserPaperRequests _client;

    public DocsListBuilder(DbxUserPaperRequests dbxUserPaperRequests, ListPaperDocsArgs.Builder builder) {
        if (dbxUserPaperRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserPaperRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public ListPaperDocsResponse start() {
        return this._client.docsList(this._builder.build());
    }

    public DocsListBuilder withFilterBy(ListPaperDocsFilterBy listPaperDocsFilterBy) {
        this._builder.withFilterBy(listPaperDocsFilterBy);
        return this;
    }

    public DocsListBuilder withLimit(Integer num) {
        this._builder.withLimit(num);
        return this;
    }

    public DocsListBuilder withSortBy(ListPaperDocsSortBy listPaperDocsSortBy) {
        this._builder.withSortBy(listPaperDocsSortBy);
        return this;
    }

    public DocsListBuilder withSortOrder(ListPaperDocsSortOrder listPaperDocsSortOrder) {
        this._builder.withSortOrder(listPaperDocsSortOrder);
        return this;
    }
}
