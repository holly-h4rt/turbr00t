package com.dropbox.core.v2.sharing;

import com.dropbox.core.v2.sharing.ListFolderMembersArgs;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderMembersBuilder {
    private final ListFolderMembersArgs.Builder _builder;
    private final DbxUserSharingRequests _client;

    public ListFolderMembersBuilder(DbxUserSharingRequests dbxUserSharingRequests, ListFolderMembersArgs.Builder builder) {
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

    public SharedFolderMembers start() {
        return this._client.listFolderMembers(this._builder.build());
    }

    public ListFolderMembersBuilder withActions(List<MemberAction> list) {
        this._builder.withActions(list);
        return this;
    }

    public ListFolderMembersBuilder withLimit(Long l) {
        this._builder.withLimit(l);
        return this;
    }
}
