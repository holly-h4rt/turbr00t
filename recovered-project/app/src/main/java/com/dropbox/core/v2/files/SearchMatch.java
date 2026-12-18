package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.Metadata;
import com.dropbox.core.v2.files.SearchMatchType;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchMatch {
    protected final SearchMatchType matchType;
    protected final Metadata metadata;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SearchMatch> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SearchMatch deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SearchMatch searchMatch = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SearchMatchType searchMatchType = null;
                Metadata metadata = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("match_type".equals(mo4081)) {
                        searchMatchType = SearchMatchType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("metadata".equals(mo4081)) {
                        metadata = Metadata.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (searchMatchType == null) {
                    m5288 = "Required field \"match_type\" missing.";
                } else {
                    if (metadata != null) {
                        searchMatch = new SearchMatch(searchMatchType, metadata);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(searchMatch, searchMatch.toStringMultiline());
                        return searchMatch;
                    }
                    m5288 = "Required field \"metadata\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return searchMatch;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SearchMatch searchMatch, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("match_type");
            SearchMatchType.Serializer.INSTANCE.serialize(searchMatch.matchType, w51Var);
            w51Var.mo5803("metadata");
            Metadata.Serializer.INSTANCE.serialize((Metadata.Serializer) searchMatch.metadata, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SearchMatch(SearchMatchType searchMatchType, Metadata metadata) {
        if (searchMatchType == null) {
            jk.m6316("Required value for 'matchType' is null");
            throw null;
        }
        this.matchType = searchMatchType;
        if (metadata != null) {
            this.metadata = metadata;
        } else {
            jk.m6316("Required value for 'metadata' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SearchMatch searchMatch;
        SearchMatchType searchMatchType;
        SearchMatchType searchMatchType2;
        Metadata metadata;
        Metadata metadata2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((searchMatchType = this.matchType) == (searchMatchType2 = (searchMatch = (SearchMatch) obj).matchType) || searchMatchType.equals(searchMatchType2)) && ((metadata = this.metadata) == (metadata2 = searchMatch.metadata) || metadata.equals(metadata2));
        }
        return true;
    }

    public SearchMatchType getMatchType() {
        return this.matchType;
    }

    public Metadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.matchType, this.metadata});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
