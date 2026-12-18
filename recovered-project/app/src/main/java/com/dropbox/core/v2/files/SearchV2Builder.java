package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.SearchV2Arg;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchV2Builder {
    private final SearchV2Arg.Builder _builder;
    private final DbxUserFilesRequests _client;

    public SearchV2Builder(DbxUserFilesRequests dbxUserFilesRequests, SearchV2Arg.Builder builder) {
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

    public SearchV2Result start() {
        return this._client.searchV2(this._builder.build());
    }

    public SearchV2Builder withIncludeHighlights(Boolean bool) {
        this._builder.withIncludeHighlights(bool);
        return this;
    }

    public SearchV2Builder withMatchFieldOptions(SearchMatchFieldOptions searchMatchFieldOptions) {
        this._builder.withMatchFieldOptions(searchMatchFieldOptions);
        return this;
    }

    public SearchV2Builder withOptions(SearchOptions searchOptions) {
        this._builder.withOptions(searchOptions);
        return this;
    }
}
