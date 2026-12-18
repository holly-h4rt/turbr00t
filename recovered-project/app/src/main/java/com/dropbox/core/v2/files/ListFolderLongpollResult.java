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
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFolderLongpollResult {
    protected final Long backoff;
    protected final boolean changes;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListFolderLongpollResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListFolderLongpollResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListFolderLongpollResult listFolderLongpollResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("changes".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("backoff".equals(mo4081)) {
                        l = (Long) StoneSerializers.nullable(StoneSerializers.uInt64()).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (bool != null) {
                    listFolderLongpollResult = new ListFolderLongpollResult(bool.booleanValue(), l);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(listFolderLongpollResult, listFolderLongpollResult.toStringMultiline());
                    return listFolderLongpollResult;
                }
                m5288 = "Required field \"changes\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listFolderLongpollResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListFolderLongpollResult listFolderLongpollResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("changes");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(listFolderLongpollResult.changes), w51Var);
            if (listFolderLongpollResult.backoff != null) {
                w51Var.mo5803("backoff");
                StoneSerializers.nullable(StoneSerializers.uInt64()).serialize((StoneSerializer) listFolderLongpollResult.backoff, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListFolderLongpollResult(boolean z) {
        this(z, null);
    }

    public ListFolderLongpollResult(boolean z, Long l) {
        this.changes = z;
        this.backoff = l;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            ListFolderLongpollResult listFolderLongpollResult = (ListFolderLongpollResult) obj;
            if (this.changes == listFolderLongpollResult.changes) {
                Long l = this.backoff;
                Long l2 = listFolderLongpollResult.backoff;
                if (l == l2) {
                    return true;
                }
                if (l != null && l.equals(l2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Long getBackoff() {
        return this.backoff;
    }

    public boolean getChanges() {
        return this.changes;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.changes), this.backoff});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
