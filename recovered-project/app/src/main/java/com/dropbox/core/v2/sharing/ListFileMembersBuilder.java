package com.dropbox.core.v2.sharing;

import com.dropbox.core.v2.sharing.ListFileMembersArg;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFileMembersBuilder {
    private final ListFileMembersArg.Builder _builder;
    private final DbxUserSharingRequests _client;

    public ListFileMembersBuilder(DbxUserSharingRequests dbxUserSharingRequests, ListFileMembersArg.Builder builder) {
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

    public SharedFileMembers start() {
        return this._client.listFileMembers(this._builder.build());
    }

    public ListFileMembersBuilder withActions(List<MemberAction> list) {
        this._builder.withActions(list);
        return this;
    }

    public ListFileMembersBuilder withIncludeInherited(Boolean bool) {
        this._builder.withIncludeInherited(bool);
        return this;
    }

    public ListFileMembersBuilder withLimit(Long l) {
        this._builder.withLimit(l);
        return this;
    }
}
