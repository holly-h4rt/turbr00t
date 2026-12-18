package com.dropbox.core.v2.paper;

import com.dropbox.core.v2.paper.ListUsersOnPaperDocArgs;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DocsUsersListBuilder {
    private final ListUsersOnPaperDocArgs.Builder _builder;
    private final DbxUserPaperRequests _client;

    public DocsUsersListBuilder(DbxUserPaperRequests dbxUserPaperRequests, ListUsersOnPaperDocArgs.Builder builder) {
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

    public ListUsersOnPaperDocResponse start() {
        return this._client.docsUsersList(this._builder.build());
    }

    public DocsUsersListBuilder withFilterBy(UserOnPaperDocFilter userOnPaperDocFilter) {
        this._builder.withFilterBy(userOnPaperDocFilter);
        return this;
    }

    public DocsUsersListBuilder withLimit(Integer num) {
        this._builder.withLimit(num);
        return this;
    }
}
