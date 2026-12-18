package com.dropbox.core.v2.paper;

import com.dropbox.core.v2.paper.AddPaperDocUser;
import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DocsUsersAddBuilder {
    private final AddPaperDocUser.Builder _builder;
    private final DbxUserPaperRequests _client;

    public DocsUsersAddBuilder(DbxUserPaperRequests dbxUserPaperRequests, AddPaperDocUser.Builder builder) {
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

    public List<AddPaperDocUserMemberResult> start() {
        return this._client.docsUsersAdd(this._builder.build());
    }

    public DocsUsersAddBuilder withCustomMessage(String str) {
        this._builder.withCustomMessage(str);
        return this;
    }

    public DocsUsersAddBuilder withQuiet(Boolean bool) {
        this._builder.withQuiet(bool);
        return this;
    }
}
