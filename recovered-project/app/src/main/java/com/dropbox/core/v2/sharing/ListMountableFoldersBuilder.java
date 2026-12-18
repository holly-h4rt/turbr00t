package com.dropbox.core.v2.sharing;

import com.dropbox.core.v2.sharing.ListFoldersArgs;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListMountableFoldersBuilder {
    private final ListFoldersArgs.Builder _builder;
    private final DbxUserSharingRequests _client;

    public ListMountableFoldersBuilder(DbxUserSharingRequests dbxUserSharingRequests, ListFoldersArgs.Builder builder) {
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

    public ListFoldersResult start() {
        return this._client.listMountableFolders(this._builder.build());
    }

    public ListMountableFoldersBuilder withActions(List<FolderAction> list) {
        this._builder.withActions(list);
        return this;
    }

    public ListMountableFoldersBuilder withLimit(Long l) {
        this._builder.withLimit(l);
        return this;
    }
}
