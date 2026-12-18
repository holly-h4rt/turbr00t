package com.dropbox.core.v2.files;

import com.dropbox.core.DbxUploader;
import com.dropbox.core.v2.DbxUploadStyleBuilder;
import com.dropbox.core.v2.fileproperties.PropertyGroup;
import com.dropbox.core.v2.files.UploadArg;
import i.jk;
import java.util.Date;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AlphaUploadBuilder extends DbxUploadStyleBuilder<FileMetadata, UploadError, UploadErrorException> {
    private final UploadArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public AlphaUploadBuilder(DbxUserFilesRequests dbxUserFilesRequests, UploadArg.Builder builder) {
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

    @Override // com.dropbox.core.v2.DbxUploadStyleBuilder
    public DbxUploader<FileMetadata, UploadError, UploadErrorException> start() {
        return this._client.alphaUpload(this._builder.build());
    }

    public AlphaUploadBuilder withAutorename(Boolean bool) {
        this._builder.withAutorename(bool);
        return this;
    }

    public AlphaUploadBuilder withClientModified(Date date) {
        this._builder.withClientModified(date);
        return this;
    }

    public AlphaUploadBuilder withContentHash(String str) {
        this._builder.withContentHash(str);
        return this;
    }

    public AlphaUploadBuilder withMode(WriteMode writeMode) {
        this._builder.withMode(writeMode);
        return this;
    }

    public AlphaUploadBuilder withMute(Boolean bool) {
        this._builder.withMute(bool);
        return this;
    }

    public AlphaUploadBuilder withPropertyGroups(List<PropertyGroup> list) {
        this._builder.withPropertyGroups(list);
        return this;
    }

    public AlphaUploadBuilder withStrictConflict(Boolean bool) {
        this._builder.withStrictConflict(bool);
        return this;
    }
}
