package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.Cursor;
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
public class ListPaperDocsResponse {
    protected final Cursor cursor;
    protected final List<String> docIds;
    protected final boolean hasMore;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListPaperDocsResponse> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListPaperDocsResponse deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListPaperDocsResponse listPaperDocsResponse = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                Cursor cursor = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("doc_ids".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        cursor = Cursor.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("has_more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"doc_ids\" missing.";
                } else if (cursor == null) {
                    m5288 = "Required field \"cursor\" missing.";
                } else {
                    if (bool != null) {
                        listPaperDocsResponse = new ListPaperDocsResponse(list, cursor, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(listPaperDocsResponse, listPaperDocsResponse.toStringMultiline());
                        return listPaperDocsResponse;
                    }
                    m5288 = "Required field \"has_more\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listPaperDocsResponse;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListPaperDocsResponse listPaperDocsResponse, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("doc_ids", w51Var).serialize((StoneSerializer) listPaperDocsResponse.docIds, w51Var);
            w51Var.mo5803("cursor");
            Cursor.Serializer.INSTANCE.serialize((Cursor.Serializer) listPaperDocsResponse.cursor, w51Var);
            w51Var.mo5803("has_more");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(listPaperDocsResponse.hasMore), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListPaperDocsResponse(List<String> list, Cursor cursor, boolean z) {
        if (list == null) {
            jk.m6316("Required value for 'docIds' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'docIds' is null");
                throw null;
            }
        }
        this.docIds = list;
        if (cursor == null) {
            jk.m6316("Required value for 'cursor' is null");
            throw null;
        }
        this.cursor = cursor;
        this.hasMore = z;
    }

    public boolean equals(Object obj) {
        ListPaperDocsResponse listPaperDocsResponse;
        List<String> list;
        List<String> list2;
        Cursor cursor;
        Cursor cursor2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.docIds) == (list2 = (listPaperDocsResponse = (ListPaperDocsResponse) obj).docIds) || list.equals(list2)) && (((cursor = this.cursor) == (cursor2 = listPaperDocsResponse.cursor) || cursor.equals(cursor2)) && this.hasMore == listPaperDocsResponse.hasMore);
        }
        return true;
    }

    public Cursor getCursor() {
        return this.cursor;
    }

    public List<String> getDocIds() {
        return this.docIds;
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.docIds, this.cursor, Boolean.valueOf(this.hasMore)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
