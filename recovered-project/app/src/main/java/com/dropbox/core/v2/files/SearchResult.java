package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.SearchMatch;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchResult {
    protected final List<SearchMatch> matches;
    protected final boolean more;
    protected final long start;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SearchResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SearchResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SearchResult searchResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                Boolean bool = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("matches".equals(mo4081)) {
                        list = (List) StoneSerializers.list(SearchMatch.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("start".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"matches\" missing.";
                } else if (bool == null) {
                    m5288 = "Required field \"more\" missing.";
                } else {
                    if (l != null) {
                        searchResult = new SearchResult(list, bool.booleanValue(), l.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(searchResult, searchResult.toStringMultiline());
                        return searchResult;
                    }
                    m5288 = "Required field \"start\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return searchResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SearchResult searchResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("matches");
            vs1.m9739(StoneSerializers.list(SearchMatch.Serializer.INSTANCE), searchResult.matches, w51Var, "more").serialize((StoneSerializer) Boolean.valueOf(searchResult.more), w51Var);
            w51Var.mo5803("start");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(searchResult.start), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SearchResult(List<SearchMatch> list, boolean z, long j) {
        if (list == null) {
            jk.m6316("Required value for 'matches' is null");
            throw null;
        }
        Iterator<SearchMatch> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'matches' is null");
                throw null;
            }
        }
        this.matches = list;
        this.more = z;
        this.start = j;
    }

    public boolean equals(Object obj) {
        SearchResult searchResult;
        List<SearchMatch> list;
        List<SearchMatch> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.matches) == (list2 = (searchResult = (SearchResult) obj).matches) || list.equals(list2)) && this.more == searchResult.more && this.start == searchResult.start;
        }
        return true;
    }

    public List<SearchMatch> getMatches() {
        return this.matches;
    }

    public boolean getMore() {
        return this.more;
    }

    public long getStart() {
        return this.start;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.matches, Boolean.valueOf(this.more), Long.valueOf(this.start)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
