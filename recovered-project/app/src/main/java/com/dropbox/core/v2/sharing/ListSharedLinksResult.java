package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.SharedLinkMetadata;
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
public class ListSharedLinksResult {
    protected final String cursor;
    protected final boolean hasMore;
    protected final List<SharedLinkMetadata> links;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListSharedLinksResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListSharedLinksResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListSharedLinksResult listSharedLinksResult = null;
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
                    if ("links".equals(mo4081)) {
                        list = (List) StoneSerializers.list(SharedLinkMetadata.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("has_more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"links\" missing.";
                } else {
                    if (bool != null) {
                        listSharedLinksResult = new ListSharedLinksResult(list, bool.booleanValue(), str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(listSharedLinksResult, listSharedLinksResult.toStringMultiline());
                        return listSharedLinksResult;
                    }
                    m5288 = "Required field \"has_more\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listSharedLinksResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListSharedLinksResult listSharedLinksResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("links");
            vs1.m9739(StoneSerializers.list(SharedLinkMetadata.Serializer.INSTANCE), listSharedLinksResult.links, w51Var, "has_more").serialize((StoneSerializer) Boolean.valueOf(listSharedLinksResult.hasMore), w51Var);
            if (listSharedLinksResult.cursor != null) {
                zw1.m10447("cursor", w51Var).serialize((StoneSerializer) listSharedLinksResult.cursor, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListSharedLinksResult(List<SharedLinkMetadata> list, boolean z) {
        this(list, z, null);
    }

    public ListSharedLinksResult(List<SharedLinkMetadata> list, boolean z, String str) {
        if (list == null) {
            jk.m6316("Required value for 'links' is null");
            throw null;
        }
        Iterator<SharedLinkMetadata> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'links' is null");
                throw null;
            }
        }
        this.links = list;
        this.hasMore = z;
        this.cursor = str;
    }

    public boolean equals(Object obj) {
        ListSharedLinksResult listSharedLinksResult;
        List<SharedLinkMetadata> list;
        List<SharedLinkMetadata> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((list = this.links) == (list2 = (listSharedLinksResult = (ListSharedLinksResult) obj).links) || list.equals(list2)) && this.hasMore == listSharedLinksResult.hasMore)) {
            String str = this.cursor;
            String str2 = listSharedLinksResult.cursor;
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

    public List<SharedLinkMetadata> getLinks() {
        return this.links;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.links, Boolean.valueOf(this.hasMore), this.cursor});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
