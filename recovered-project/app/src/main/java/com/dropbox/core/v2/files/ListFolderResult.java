package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.Metadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderResult {
    protected final String cursor;
    protected final List<Metadata> entries;
    protected final boolean hasMore;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListFolderResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListFolderResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListFolderResult listFolderResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                String str2 = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("entries".equals(mo4081)) {
                        list = (List) StoneSerializers.list(Metadata.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("has_more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"entries\" missing.";
                } else if (str2 == null) {
                    m5288 = "Required field \"cursor\" missing.";
                } else {
                    if (bool != null) {
                        listFolderResult = new ListFolderResult(list, str2, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(listFolderResult, listFolderResult.toStringMultiline());
                        return listFolderResult;
                    }
                    m5288 = "Required field \"has_more\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listFolderResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListFolderResult listFolderResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("entries");
            StoneSerializers.list(Metadata.Serializer.INSTANCE).serialize((StoneSerializer) listFolderResult.entries, w51Var);
            w51Var.mo5803("cursor");
            zw1.m10443(StoneSerializers.string(), listFolderResult.cursor, w51Var, "has_more").serialize((StoneSerializer) Boolean.valueOf(listFolderResult.hasMore), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListFolderResult(List<Metadata> list, String str, boolean z) {
        if (list == null) {
            jk.m6316("Required value for 'entries' is null");
            throw null;
        }
        Iterator<Metadata> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'entries' is null");
                throw null;
            }
        }
        this.entries = list;
        if (str == null) {
            jk.m6316("Required value for 'cursor' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'cursor' is shorter than 1");
            throw null;
        }
        this.cursor = str;
        this.hasMore = z;
    }

    public boolean equals(Object obj) {
        ListFolderResult listFolderResult;
        List<Metadata> list;
        List<Metadata> list2;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.entries) == (list2 = (listFolderResult = (ListFolderResult) obj).entries) || list.equals(list2)) && (((str = this.cursor) == (str2 = listFolderResult.cursor) || str.equals(str2)) && this.hasMore == listFolderResult.hasMore);
        }
        return true;
    }

    public String getCursor() {
        return this.cursor;
    }

    public List<Metadata> getEntries() {
        return this.entries;
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.entries, this.cursor, Boolean.valueOf(this.hasMore)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
