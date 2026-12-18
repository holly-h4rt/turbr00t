package com.dropbox.core.v2.sharing;

import com.dropbox.core.v2.sharing.ListSharedLinksArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListSharedLinksBuilder {
    private final ListSharedLinksArg.Builder _builder;
    private final DbxUserSharingRequests _client;

    public ListSharedLinksBuilder(DbxUserSharingRequests dbxUserSharingRequests, ListSharedLinksArg.Builder builder) {
        if (dbxUserSharingRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserSharingRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public ListSharedLinksResult start() {
        return this._client.listSharedLinks(this._builder.build());
    }

    public ListSharedLinksBuilder withCursor(String str) {
        this._builder.withCursor(str);
        return this;
    }

    public ListSharedLinksBuilder withDirectOnly(Boolean bool) {
        this._builder.withDirectOnly(bool);
        return this;
    }

    public ListSharedLinksBuilder withPath(String str) {
        this._builder.withPath(str);
        return this;
    }
}
