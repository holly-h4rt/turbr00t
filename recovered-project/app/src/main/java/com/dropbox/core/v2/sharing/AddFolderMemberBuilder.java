package com.dropbox.core.v2.sharing;

import com.dropbox.core.v2.sharing.AddFolderMemberArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddFolderMemberBuilder {
    private final AddFolderMemberArg.Builder _builder;
    private final DbxUserSharingRequests _client;

    public AddFolderMemberBuilder(DbxUserSharingRequests dbxUserSharingRequests, AddFolderMemberArg.Builder builder) {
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

    public void start() {
        this._client.addFolderMember(this._builder.build());
    }

    public AddFolderMemberBuilder withCustomMessage(String str) {
        this._builder.withCustomMessage(str);
        return this;
    }

    public AddFolderMemberBuilder withQuiet(Boolean bool) {
        this._builder.withQuiet(bool);
        return this;
    }
}
