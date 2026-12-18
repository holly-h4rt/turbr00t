package com.dropbox.core.v2.paper;

import com.dropbox.core.v2.paper.PaperFolderCreateArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FoldersCreateBuilder {
    private final PaperFolderCreateArg.Builder _builder;
    private final DbxUserPaperRequests _client;

    public FoldersCreateBuilder(DbxUserPaperRequests dbxUserPaperRequests, PaperFolderCreateArg.Builder builder) {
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

    public PaperFolderCreateResult start() {
        return this._client.foldersCreate(this._builder.build());
    }

    public FoldersCreateBuilder withIsTeamFolder(Boolean bool) {
        this._builder.withIsTeamFolder(bool);
        return this;
    }

    public FoldersCreateBuilder withParentFolderId(String str) {
        this._builder.withParentFolderId(str);
        return this;
    }
}
