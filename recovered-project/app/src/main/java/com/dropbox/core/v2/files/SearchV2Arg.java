package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.SearchMatchFieldOptions;
import com.dropbox.core.v2.files.SearchOptions;
import com.google.android.gms.actions.SearchIntents;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchV2Arg {
    protected final Boolean includeHighlights;
    protected final SearchMatchFieldOptions matchFieldOptions;
    protected final SearchOptions options;
    protected final String query;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected Boolean includeHighlights;
        protected SearchMatchFieldOptions matchFieldOptions;
        protected SearchOptions options;
        protected final String query;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'query' is null");
                throw null;
            }
            if (str.length() > 1000) {
                jk.m6316("String 'query' is longer than 1000");
                throw null;
            }
            this.query = str;
            this.options = null;
            this.matchFieldOptions = null;
            this.includeHighlights = null;
        }

        public SearchV2Arg build() {
            return new SearchV2Arg(this.query, this.options, this.matchFieldOptions, this.includeHighlights);
        }

        public Builder withIncludeHighlights(Boolean bool) {
            this.includeHighlights = bool;
            return this;
        }

        public Builder withMatchFieldOptions(SearchMatchFieldOptions searchMatchFieldOptions) {
            this.matchFieldOptions = searchMatchFieldOptions;
            return this;
        }

        public Builder withOptions(SearchOptions searchOptions) {
            this.options = searchOptions;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SearchV2Arg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SearchV2Arg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SearchV2Arg searchV2Arg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                SearchOptions searchOptions = null;
                SearchMatchFieldOptions searchMatchFieldOptions = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if (SearchIntents.EXTRA_QUERY.equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("options".equals(mo4081)) {
                        searchOptions = (SearchOptions) StoneSerializers.nullableStruct(SearchOptions.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("match_field_options".equals(mo4081)) {
                        searchMatchFieldOptions = (SearchMatchFieldOptions) StoneSerializers.nullableStruct(SearchMatchFieldOptions.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("include_highlights".equals(mo4081)) {
                        bool = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    searchV2Arg = new SearchV2Arg(str2, searchOptions, searchMatchFieldOptions, bool);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(searchV2Arg, searchV2Arg.toStringMultiline());
                    return searchV2Arg;
                }
                m5288 = "Required field \"query\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return searchV2Arg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SearchV2Arg searchV2Arg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803(SearchIntents.EXTRA_QUERY);
            StoneSerializers.string().serialize((StoneSerializer<String>) searchV2Arg.query, w51Var);
            if (searchV2Arg.options != null) {
                w51Var.mo5803("options");
                StoneSerializers.nullableStruct(SearchOptions.Serializer.INSTANCE).serialize((StructSerializer) searchV2Arg.options, w51Var);
            }
            if (searchV2Arg.matchFieldOptions != null) {
                w51Var.mo5803("match_field_options");
                StoneSerializers.nullableStruct(SearchMatchFieldOptions.Serializer.INSTANCE).serialize((StructSerializer) searchV2Arg.matchFieldOptions, w51Var);
            }
            if (searchV2Arg.includeHighlights != null) {
                zw1.m10453("include_highlights", w51Var).serialize((StoneSerializer) searchV2Arg.includeHighlights, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SearchV2Arg(String str) {
        this(str, null, null, null);
    }

    public SearchV2Arg(String str, SearchOptions searchOptions, SearchMatchFieldOptions searchMatchFieldOptions, Boolean bool) {
        if (str == null) {
            jk.m6316("Required value for 'query' is null");
            throw null;
        }
        if (str.length() > 1000) {
            jk.m6316("String 'query' is longer than 1000");
            throw null;
        }
        this.query = str;
        this.options = searchOptions;
        this.matchFieldOptions = searchMatchFieldOptions;
        this.includeHighlights = bool;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        SearchV2Arg searchV2Arg;
        String str;
        String str2;
        SearchOptions searchOptions;
        SearchOptions searchOptions2;
        SearchMatchFieldOptions searchMatchFieldOptions;
        SearchMatchFieldOptions searchMatchFieldOptions2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.query) == (str2 = (searchV2Arg = (SearchV2Arg) obj).query) || str.equals(str2)) && (((searchOptions = this.options) == (searchOptions2 = searchV2Arg.options) || (searchOptions != null && searchOptions.equals(searchOptions2))) && ((searchMatchFieldOptions = this.matchFieldOptions) == (searchMatchFieldOptions2 = searchV2Arg.matchFieldOptions) || (searchMatchFieldOptions != null && searchMatchFieldOptions.equals(searchMatchFieldOptions2)))))) {
            Boolean bool = this.includeHighlights;
            Boolean bool2 = searchV2Arg.includeHighlights;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public Boolean getIncludeHighlights() {
        return this.includeHighlights;
    }

    public SearchMatchFieldOptions getMatchFieldOptions() {
        return this.matchFieldOptions;
    }

    public SearchOptions getOptions() {
        return this.options;
    }

    public String getQuery() {
        return this.query;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.query, this.options, this.matchFieldOptions, this.includeHighlights});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
