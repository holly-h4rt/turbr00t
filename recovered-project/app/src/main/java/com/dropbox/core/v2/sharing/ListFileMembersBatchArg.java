package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFileMembersBatchArg {
    protected final List<String> files;
    protected final long limit;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListFileMembersBatchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListFileMembersBatchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListFileMembersBatchArg listFileMembersBatchArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = 10L;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("files".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("limit".equals(mo4081)) {
                        l = StoneSerializers.uInt32().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    listFileMembersBatchArg = new ListFileMembersBatchArg(list, l.longValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(listFileMembersBatchArg, listFileMembersBatchArg.toStringMultiline());
                    return listFileMembersBatchArg;
                }
                m5288 = "Required field \"files\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listFileMembersBatchArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListFileMembersBatchArg listFileMembersBatchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("files", w51Var).serialize((StoneSerializer) listFileMembersBatchArg.files, w51Var);
            w51Var.mo5803("limit");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(listFileMembersBatchArg.limit), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListFileMembersBatchArg(List<String> list) {
        this(list, 10L);
    }

    public ListFileMembersBatchArg(List<String> list, long j) {
        if (list == null) {
            jk.m6316("Required value for 'files' is null");
            throw null;
        }
        if (list.size() > 100) {
            jk.m6316("List 'files' has more than 100 items");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'files' is null");
                throw null;
            }
            if (str.length() < 1) {
                jk.m6316("Stringan item in list 'files' is shorter than 1");
                throw null;
            }
            if (!Pattern.matches("((/|id:).*|nspath:[0-9]+:.*)|ns:[0-9]+(/.*)?", str)) {
                jk.m6316("Stringan item in list 'files' does not match pattern");
                throw null;
            }
        }
        this.files = list;
        if (j > 20) {
            jk.m6316("Number 'limit' is larger than 20L");
            throw null;
        }
        this.limit = j;
    }

    public boolean equals(Object obj) {
        ListFileMembersBatchArg listFileMembersBatchArg;
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.files) == (list2 = (listFileMembersBatchArg = (ListFileMembersBatchArg) obj).files) || list.equals(list2)) && this.limit == listFileMembersBatchArg.limit;
        }
        return true;
    }

    public List<String> getFiles() {
        return this.files;
    }

    public long getLimit() {
        return this.limit;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.files, Long.valueOf(this.limit)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
