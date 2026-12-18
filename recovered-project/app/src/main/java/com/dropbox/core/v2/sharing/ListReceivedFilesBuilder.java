package com.dropbox.core.v2.sharing;

import com.dropbox.core.v2.sharing.ListFilesArg;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListReceivedFilesBuilder {
    private final ListFilesArg.Builder _builder;
    private final DbxUserSharingRequests _client;

    public ListReceivedFilesBuilder(DbxUserSharingRequests dbxUserSharingRequests, ListFilesArg.Builder builder) {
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

    public ListFilesResult start() {
        return this._client.listReceivedFiles(this._builder.build());
    }

    public ListReceivedFilesBuilder withActions(List<FileAction> list) {
        this._builder.withActions(list);
        return this;
    }

    public ListReceivedFilesBuilder withLimit(Long l) {
        this._builder.withLimit(l);
        return this;
    }
}
