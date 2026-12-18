package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.SearchMode;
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
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchArg {
    protected final long maxResults;
    protected final SearchMode mode;
    protected final String path;
    protected final String query;
    protected final long start;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected long maxResults;
        protected SearchMode mode;
        protected final String path;
        protected final String query;
        protected long start;

        public Builder(String str, String str2) {
            if (str == null) {
                jk.m6316("Required value for 'path' is null");
                throw null;
            }
            if (!Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", str)) {
                jk.m6316("String 'path' does not match pattern");
                throw null;
            }
            this.path = str;
            if (str2 == null) {
                jk.m6316("Required value for 'query' is null");
                throw null;
            }
            if (str2.length() > 1000) {
                jk.m6316("String 'query' is longer than 1000");
                throw null;
            }
            this.query = str2;
            this.start = 0L;
            this.maxResults = 100L;
            this.mode = SearchMode.FILENAME;
        }

        public SearchArg build() {
            return new SearchArg(this.path, this.query, this.start, this.maxResults, this.mode);
        }

        public Builder withMaxResults(Long l) {
            String str;
            if (l.longValue() < 1) {
                str = "Number 'maxResults' is smaller than 1L";
            } else {
                if (l.longValue() <= 1000) {
                    this.maxResults = l.longValue();
                    return this;
                }
                str = "Number 'maxResults' is larger than 1000L";
            }
            jk.m6316(str);
            return null;
        }

        public Builder withMode(SearchMode searchMode) {
            if (searchMode == null) {
                searchMode = SearchMode.FILENAME;
            }
            this.mode = searchMode;
            return this;
        }

        public Builder withStart(Long l) {
            if (l.longValue() <= 9999) {
                this.start = l.longValue();
                return this;
            }
            jk.m6316("Number 'start' is larger than 9999L");
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SearchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SearchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            String str2;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = 0L;
                Long l2 = 100L;
                String str3 = null;
                SearchMode searchMode = SearchMode.FILENAME;
                String str4 = null;
                loop0: while (true) {
                    str2 = str4;
                    while (((cu1) f61Var).f3865 == o61.f10578) {
                        String mo4081 = f61Var.mo4081();
                        f61Var.mo5318();
                        if ("path".equals(mo4081)) {
                            str3 = StoneSerializers.string().deserialize(f61Var);
                        } else if (SearchIntents.EXTRA_QUERY.equals(mo4081)) {
                            str2 = StoneSerializers.string().deserialize(f61Var);
                        } else if ("start".equals(mo4081)) {
                            l = StoneSerializers.uInt64().deserialize(f61Var);
                        } else if ("max_results".equals(mo4081)) {
                            l2 = StoneSerializers.uInt64().deserialize(f61Var);
                        } else {
                            if ("mode".equals(mo4081)) {
                                break;
                            }
                            StoneSerializer.skipValue(f61Var);
                        }
                    }
                    searchMode = SearchMode.Serializer.INSTANCE.deserialize(f61Var);
                    str4 = str2;
                }
                if (str3 == null) {
                    m5288 = "Required field \"path\" missing.";
                } else {
                    if (str2 != null) {
                        SearchArg searchArg = new SearchArg(str3, str2, l.longValue(), l2.longValue(), searchMode);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(searchArg, searchArg.toStringMultiline());
                        return searchArg;
                    }
                    m5288 = "Required field \"query\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SearchArg searchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            zw1.m10459(StoneSerializers.string(), searchArg.path, w51Var, SearchIntents.EXTRA_QUERY).serialize((StoneSerializer) searchArg.query, w51Var);
            w51Var.mo5803("start");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(searchArg.start), w51Var);
            w51Var.mo5803("max_results");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(searchArg.maxResults), w51Var);
            w51Var.mo5803("mode");
            SearchMode.Serializer.INSTANCE.serialize(searchArg.mode, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SearchArg(String str, String str2) {
        this(str, str2, 0L, 100L, SearchMode.FILENAME);
    }

    public SearchArg(String str, String str2, long j, long j2, SearchMode searchMode) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*)?|id:.*|(ns:[0-9]+(/.*)?)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (str2 == null) {
            jk.m6316("Required value for 'query' is null");
            throw null;
        }
        if (str2.length() > 1000) {
            jk.m6316("String 'query' is longer than 1000");
            throw null;
        }
        this.query = str2;
        if (j > 9999) {
            jk.m6316("Number 'start' is larger than 9999L");
            throw null;
        }
        this.start = j;
        if (j2 < 1) {
            jk.m6316("Number 'maxResults' is smaller than 1L");
            throw null;
        }
        if (j2 > 1000) {
            jk.m6316("Number 'maxResults' is larger than 1000L");
            throw null;
        }
        this.maxResults = j2;
        if (searchMode != null) {
            this.mode = searchMode;
        } else {
            jk.m6316("Required value for 'mode' is null");
            throw null;
        }
    }

    public static Builder newBuilder(String str, String str2) {
        return new Builder(str, str2);
    }

    public boolean equals(Object obj) {
        SearchArg searchArg;
        String str;
        String str2;
        String str3;
        String str4;
        SearchMode searchMode;
        SearchMode searchMode2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (searchArg = (SearchArg) obj).path) || str.equals(str2)) && (((str3 = this.query) == (str4 = searchArg.query) || str3.equals(str4)) && this.start == searchArg.start && this.maxResults == searchArg.maxResults && ((searchMode = this.mode) == (searchMode2 = searchArg.mode) || searchMode.equals(searchMode2)));
        }
        return true;
    }

    public long getMaxResults() {
        return this.maxResults;
    }

    public SearchMode getMode() {
        return this.mode;
    }

    public String getPath() {
        return this.path;
    }

    public String getQuery() {
        return this.query;
    }

    public long getStart() {
        return this.start;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.query, Long.valueOf(this.start), Long.valueOf(this.maxResults), this.mode});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
