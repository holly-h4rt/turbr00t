package com.dropbox.core.v2.files;

import com.dropbox.core.v2.fileproperties.TemplateFilterBase;
import com.dropbox.core.v2.files.ListFolderArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxUserListFolderBuilder {
    private final ListFolderArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public DbxUserListFolderBuilder(DbxUserFilesRequests dbxUserFilesRequests, ListFolderArg.Builder builder) {
        if (dbxUserFilesRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxUserFilesRequests;
        if (builder != null) {
            this._builder = builder;
        } else {
            jk.m6313("_builder");
            throw null;
        }
    }

    public ListFolderResult start() {
        return this._client.listFolder(this._builder.build());
    }

    public DbxUserListFolderBuilder withIncludeDeleted(Boolean bool) {
        this._builder.withIncludeDeleted(bool);
        return this;
    }

    public DbxUserListFolderBuilder withIncludeHasExplicitSharedMembers(Boolean bool) {
        this._builder.withIncludeHasExplicitSharedMembers(bool);
        return this;
    }

    public DbxUserListFolderBuilder withIncludeMediaInfo(Boolean bool) {
        this._builder.withIncludeMediaInfo(bool);
        return this;
    }

    public DbxUserListFolderBuilder withIncludeMountedFolders(Boolean bool) {
        this._builder.withIncludeMountedFolders(bool);
        return this;
    }

    public DbxUserListFolderBuilder withIncludeNonDownloadableFiles(Boolean bool) {
        this._builder.withIncludeNonDownloadableFiles(bool);
        return this;
    }

    public DbxUserListFolderBuilder withIncludePropertyGroups(TemplateFilterBase templateFilterBase) {
        this._builder.withIncludePropertyGroups(templateFilterBase);
        return this;
    }

    public DbxUserListFolderBuilder withLimit(Long l) {
        this._builder.withLimit(l);
        return this;
    }

    public DbxUserListFolderBuilder withRecursive(Boolean bool) {
        this._builder.withRecursive(bool);
        return this;
    }

    public DbxUserListFolderBuilder withSharedLink(SharedLink sharedLink) {
        this._builder.withSharedLink(sharedLink);
        return this;
    }
}
