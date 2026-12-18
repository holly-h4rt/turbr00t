package com.dropbox.core.v2.files;

import com.dropbox.core.v2.fileproperties.TemplateFilterBase;
import com.dropbox.core.v2.files.ListFolderArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DbxAppListFolderBuilder {
    private final ListFolderArg.Builder _builder;
    private final DbxAppFilesRequests _client;

    public DbxAppListFolderBuilder(DbxAppFilesRequests dbxAppFilesRequests, ListFolderArg.Builder builder) {
        if (dbxAppFilesRequests == null) {
            jk.m6313("_client");
            throw null;
        }
        this._client = dbxAppFilesRequests;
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

    public DbxAppListFolderBuilder withIncludeDeleted(Boolean bool) {
        this._builder.withIncludeDeleted(bool);
        return this;
    }

    public DbxAppListFolderBuilder withIncludeHasExplicitSharedMembers(Boolean bool) {
        this._builder.withIncludeHasExplicitSharedMembers(bool);
        return this;
    }

    public DbxAppListFolderBuilder withIncludeMediaInfo(Boolean bool) {
        this._builder.withIncludeMediaInfo(bool);
        return this;
    }

    public DbxAppListFolderBuilder withIncludeMountedFolders(Boolean bool) {
        this._builder.withIncludeMountedFolders(bool);
        return this;
    }

    public DbxAppListFolderBuilder withIncludeNonDownloadableFiles(Boolean bool) {
        this._builder.withIncludeNonDownloadableFiles(bool);
        return this;
    }

    public DbxAppListFolderBuilder withIncludePropertyGroups(TemplateFilterBase templateFilterBase) {
        this._builder.withIncludePropertyGroups(templateFilterBase);
        return this;
    }

    public DbxAppListFolderBuilder withLimit(Long l) {
        this._builder.withLimit(l);
        return this;
    }

    public DbxAppListFolderBuilder withRecursive(Boolean bool) {
        this._builder.withRecursive(bool);
        return this;
    }

    public DbxAppListFolderBuilder withSharedLink(SharedLink sharedLink) {
        this._builder.withSharedLink(sharedLink);
        return this;
    }
}
