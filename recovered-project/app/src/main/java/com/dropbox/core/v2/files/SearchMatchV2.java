package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.HighlightSpan;
import com.dropbox.core.v2.files.MetadataV2;
import com.dropbox.core.v2.files.SearchMatchTypeV2;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchMatchV2 {
    protected final List<HighlightSpan> highlightSpans;
    protected final SearchMatchTypeV2 matchType;
    protected final MetadataV2 metadata;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected List<HighlightSpan> highlightSpans;
        protected SearchMatchTypeV2 matchType;
        protected final MetadataV2 metadata;

        public Builder(MetadataV2 metadataV2) {
            if (metadataV2 == null) {
                jk.m6316("Required value for 'metadata' is null");
                throw null;
            }
            this.metadata = metadataV2;
            this.matchType = null;
            this.highlightSpans = null;
        }

        public SearchMatchV2 build() {
            return new SearchMatchV2(this.metadata, this.matchType, this.highlightSpans);
        }

        public Builder withHighlightSpans(List<HighlightSpan> list) {
            if (list != null) {
                Iterator<HighlightSpan> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'highlightSpans' is null");
                        return null;
                    }
                }
            }
            this.highlightSpans = list;
            return this;
        }

        public Builder withMatchType(SearchMatchTypeV2 searchMatchTypeV2) {
            this.matchType = searchMatchTypeV2;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SearchMatchV2> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SearchMatchV2 deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SearchMatchV2 searchMatchV2 = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MetadataV2 metadataV2 = null;
                SearchMatchTypeV2 searchMatchTypeV2 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("metadata".equals(mo4081)) {
                        metadataV2 = MetadataV2.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("match_type".equals(mo4081)) {
                        searchMatchTypeV2 = (SearchMatchTypeV2) StoneSerializers.nullable(SearchMatchTypeV2.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("highlight_spans".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(HighlightSpan.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (metadataV2 != null) {
                    searchMatchV2 = new SearchMatchV2(metadataV2, searchMatchTypeV2, list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(searchMatchV2, searchMatchV2.toStringMultiline());
                    return searchMatchV2;
                }
                m5288 = "Required field \"metadata\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return searchMatchV2;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SearchMatchV2 searchMatchV2, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("metadata");
            MetadataV2.Serializer.INSTANCE.serialize(searchMatchV2.metadata, w51Var);
            if (searchMatchV2.matchType != null) {
                w51Var.mo5803("match_type");
                StoneSerializers.nullable(SearchMatchTypeV2.Serializer.INSTANCE).serialize((StoneSerializer) searchMatchV2.matchType, w51Var);
            }
            if (searchMatchV2.highlightSpans != null) {
                w51Var.mo5803("highlight_spans");
                StoneSerializers.nullable(StoneSerializers.list(HighlightSpan.Serializer.INSTANCE)).serialize((StoneSerializer) searchMatchV2.highlightSpans, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SearchMatchV2(MetadataV2 metadataV2) {
        this(metadataV2, null, null);
    }

    public SearchMatchV2(MetadataV2 metadataV2, SearchMatchTypeV2 searchMatchTypeV2, List<HighlightSpan> list) {
        if (metadataV2 == null) {
            jk.m6316("Required value for 'metadata' is null");
            throw null;
        }
        this.metadata = metadataV2;
        this.matchType = searchMatchTypeV2;
        if (list != null) {
            Iterator<HighlightSpan> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'highlightSpans' is null");
                    throw null;
                }
            }
        }
        this.highlightSpans = list;
    }

    public static Builder newBuilder(MetadataV2 metadataV2) {
        return new Builder(metadataV2);
    }

    public boolean equals(Object obj) {
        SearchMatchV2 searchMatchV2;
        MetadataV2 metadataV2;
        MetadataV2 metadataV22;
        SearchMatchTypeV2 searchMatchTypeV2;
        SearchMatchTypeV2 searchMatchTypeV22;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((metadataV2 = this.metadata) == (metadataV22 = (searchMatchV2 = (SearchMatchV2) obj).metadata) || metadataV2.equals(metadataV22)) && ((searchMatchTypeV2 = this.matchType) == (searchMatchTypeV22 = searchMatchV2.matchType) || (searchMatchTypeV2 != null && searchMatchTypeV2.equals(searchMatchTypeV22))))) {
            List<HighlightSpan> list = this.highlightSpans;
            List<HighlightSpan> list2 = searchMatchV2.highlightSpans;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public List<HighlightSpan> getHighlightSpans() {
        return this.highlightSpans;
    }

    public SearchMatchTypeV2 getMatchType() {
        return this.matchType;
    }

    public MetadataV2 getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.metadata, this.matchType, this.highlightSpans});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
