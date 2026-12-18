package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.SearchMatchV2;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SearchV2Result {
    protected final String cursor;
    protected final boolean hasMore;
    protected final List<SearchMatchV2> matches;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SearchV2Result> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SearchV2Result deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SearchV2Result searchV2Result = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                Boolean bool = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("matches".equals(mo4081)) {
                        list = (List) StoneSerializers.list(SearchMatchV2.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("has_more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"matches\" missing.";
                } else {
                    if (bool != null) {
                        searchV2Result = new SearchV2Result(list, bool.booleanValue(), str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(searchV2Result, searchV2Result.toStringMultiline());
                        return searchV2Result;
                    }
                    m5288 = "Required field \"has_more\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return searchV2Result;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SearchV2Result searchV2Result, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("matches");
            vs1.m9739(StoneSerializers.list(SearchMatchV2.Serializer.INSTANCE), searchV2Result.matches, w51Var, "has_more").serialize((StoneSerializer) Boolean.valueOf(searchV2Result.hasMore), w51Var);
            if (searchV2Result.cursor != null) {
                zw1.m10447("cursor", w51Var).serialize((StoneSerializer) searchV2Result.cursor, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SearchV2Result(List<SearchMatchV2> list, boolean z) {
        this(list, z, null);
    }

    public SearchV2Result(List<SearchMatchV2> list, boolean z, String str) {
        if (list == null) {
            jk.m6316("Required value for 'matches' is null");
            throw null;
        }
        Iterator<SearchMatchV2> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'matches' is null");
                throw null;
            }
        }
        this.matches = list;
        this.hasMore = z;
        if (str == null || str.length() >= 1) {
            this.cursor = str;
        } else {
            jk.m6316("String 'cursor' is shorter than 1");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SearchV2Result searchV2Result;
        List<SearchMatchV2> list;
        List<SearchMatchV2> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((list = this.matches) == (list2 = (searchV2Result = (SearchV2Result) obj).matches) || list.equals(list2)) && this.hasMore == searchV2Result.hasMore)) {
            String str = this.cursor;
            String str2 = searchV2Result.cursor;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String getCursor() {
        return this.cursor;
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    public List<SearchMatchV2> getMatches() {
        return this.matches;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.matches, Boolean.valueOf(this.hasMore), this.cursor});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
