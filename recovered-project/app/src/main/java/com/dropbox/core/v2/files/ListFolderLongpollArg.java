package com.dropbox.core.v2.files;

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
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderLongpollArg {
    protected final String cursor;
    protected final long timeout;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListFolderLongpollArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListFolderLongpollArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListFolderLongpollArg listFolderLongpollArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = 30L;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("cursor".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("timeout".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    listFolderLongpollArg = new ListFolderLongpollArg(str2, l.longValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(listFolderLongpollArg, listFolderLongpollArg.toStringMultiline());
                    return listFolderLongpollArg;
                }
                m5288 = "Required field \"cursor\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listFolderLongpollArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListFolderLongpollArg listFolderLongpollArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("cursor");
            StoneSerializers.string().serialize((StoneSerializer<String>) listFolderLongpollArg.cursor, w51Var);
            w51Var.mo5803("timeout");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(listFolderLongpollArg.timeout), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListFolderLongpollArg(String str) {
        this(str, 30L);
    }

    public ListFolderLongpollArg(String str, long j) {
        if (str == null) {
            jk.m6316("Required value for 'cursor' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'cursor' is shorter than 1");
            throw null;
        }
        this.cursor = str;
        if (j < 30) {
            jk.m6316("Number 'timeout' is smaller than 30L");
            throw null;
        }
        if (j <= 480) {
            this.timeout = j;
        } else {
            jk.m6316("Number 'timeout' is larger than 480L");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ListFolderLongpollArg listFolderLongpollArg;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.cursor) == (str2 = (listFolderLongpollArg = (ListFolderLongpollArg) obj).cursor) || str.equals(str2)) && this.timeout == listFolderLongpollArg.timeout;
        }
        return true;
    }

    public String getCursor() {
        return this.cursor;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.cursor, Long.valueOf(this.timeout)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
