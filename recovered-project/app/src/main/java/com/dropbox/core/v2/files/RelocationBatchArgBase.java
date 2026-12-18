package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.RelocationPath;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RelocationBatchArgBase {
    protected final boolean autorename;
    protected final List<RelocationPath> entries;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RelocationBatchArgBase> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RelocationBatchArgBase deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RelocationBatchArgBase relocationBatchArgBase = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("entries".equals(mo4081)) {
                        list = (List) StoneSerializers.list(RelocationPath.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("autorename".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    relocationBatchArgBase = new RelocationBatchArgBase(list, bool.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(relocationBatchArgBase, relocationBatchArgBase.toStringMultiline());
                    return relocationBatchArgBase;
                }
                m5288 = "Required field \"entries\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return relocationBatchArgBase;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RelocationBatchArgBase relocationBatchArgBase, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("entries");
            vs1.m9739(StoneSerializers.list(RelocationPath.Serializer.INSTANCE), relocationBatchArgBase.entries, w51Var, "autorename").serialize((StoneSerializer) Boolean.valueOf(relocationBatchArgBase.autorename), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RelocationBatchArgBase(List<RelocationPath> list) {
        this(list, false);
    }

    public RelocationBatchArgBase(List<RelocationPath> list, boolean z) {
        if (list == null) {
            jk.m6316("Required value for 'entries' is null");
            throw null;
        }
        if (list.size() < 1) {
            jk.m6316("List 'entries' has fewer than 1 items");
            throw null;
        }
        if (list.size() > 1000) {
            jk.m6316("List 'entries' has more than 1000 items");
            throw null;
        }
        Iterator<RelocationPath> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'entries' is null");
                throw null;
            }
        }
        this.entries = list;
        this.autorename = z;
    }

    public boolean equals(Object obj) {
        RelocationBatchArgBase relocationBatchArgBase;
        List<RelocationPath> list;
        List<RelocationPath> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.entries) == (list2 = (relocationBatchArgBase = (RelocationBatchArgBase) obj).entries) || list.equals(list2)) && this.autorename == relocationBatchArgBase.autorename;
        }
        return true;
    }

    public boolean getAutorename() {
        return this.autorename;
    }

    public List<RelocationPath> getEntries() {
        return this.entries;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.entries, Boolean.valueOf(this.autorename)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
