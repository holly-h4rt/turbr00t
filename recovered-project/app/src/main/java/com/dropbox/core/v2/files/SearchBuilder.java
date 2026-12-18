package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.SearchArg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchBuilder {
    private final SearchArg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public SearchBuilder(DbxUserFilesRequests dbxUserFilesRequests, SearchArg.Builder builder) {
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

    public SearchResult start() {
        return this._client.search(this._builder.build());
    }

    public SearchBuilder withMaxResults(Long l) {
        this._builder.withMaxResults(l);
        return this;
    }

    public SearchBuilder withMode(SearchMode searchMode) {
        this._builder.withMode(searchMode);
        return this;
    }

    public SearchBuilder withStart(Long l) {
        this._builder.withStart(l);
        return this;
    }
}
