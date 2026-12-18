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
public class RelocationBatchArg extends RelocationBatchArgBase {
    protected final boolean allowOwnershipTransfer;
    protected final boolean allowSharedFolder;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected boolean allowOwnershipTransfer;
        protected boolean allowSharedFolder;
        protected boolean autorename;
        protected final List<RelocationPath> entries;

        public Builder(List<RelocationPath> list) {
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
            this.autorename = false;
            this.allowSharedFolder = false;
            this.allowOwnershipTransfer = false;
        }

        public RelocationBatchArg build() {
            return new RelocationBatchArg(this.entries, this.autorename, this.allowSharedFolder, this.allowOwnershipTransfer);
        }

        public Builder withAllowOwnershipTransfer(Boolean bool) {
            this.allowOwnershipTransfer = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withAllowSharedFolder(Boolean bool) {
            this.allowSharedFolder = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withAutorename(Boolean bool) {
            this.autorename = bool != null ? bool.booleanValue() : false;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RelocationBatchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RelocationBatchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RelocationBatchArg relocationBatchArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                List list = null;
                Boolean bool2 = bool;
                Boolean bool3 = bool2;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("entries".equals(mo4081)) {
                        list = (List) StoneSerializers.list(RelocationPath.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("autorename".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("allow_shared_folder".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("allow_ownership_transfer".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    relocationBatchArg = new RelocationBatchArg(list, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(relocationBatchArg, relocationBatchArg.toStringMultiline());
                    return relocationBatchArg;
                }
                m5288 = "Required field \"entries\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return relocationBatchArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RelocationBatchArg relocationBatchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("entries");
            vs1.m9744(relocationBatchArg.allowSharedFolder, vs1.m9744(relocationBatchArg.autorename, vs1.m9739(StoneSerializers.list(RelocationPath.Serializer.INSTANCE), relocationBatchArg.entries, w51Var, "autorename"), w51Var, "allow_shared_folder"), w51Var, "allow_ownership_transfer").serialize((StoneSerializer) Boolean.valueOf(relocationBatchArg.allowOwnershipTransfer), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RelocationBatchArg(List<RelocationPath> list) {
        this(list, false, false, false);
    }

    public RelocationBatchArg(List<RelocationPath> list, boolean z, boolean z2, boolean z3) {
        super(list, z);
        this.allowSharedFolder = z2;
        this.allowOwnershipTransfer = z3;
    }

    public static Builder newBuilder(List<RelocationPath> list) {
        return new Builder(list);
    }

    @Override // com.dropbox.core.v2.files.RelocationBatchArgBase
    public boolean equals(Object obj) {
        RelocationBatchArg relocationBatchArg;
        List<RelocationPath> list;
        List<RelocationPath> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.entries) == (list2 = (relocationBatchArg = (RelocationBatchArg) obj).entries) || list.equals(list2)) && this.autorename == relocationBatchArg.autorename && this.allowSharedFolder == relocationBatchArg.allowSharedFolder && this.allowOwnershipTransfer == relocationBatchArg.allowOwnershipTransfer;
        }
        return true;
    }

    public boolean getAllowOwnershipTransfer() {
        return this.allowOwnershipTransfer;
    }

    public boolean getAllowSharedFolder() {
        return this.allowSharedFolder;
    }

    @Override // com.dropbox.core.v2.files.RelocationBatchArgBase
    public boolean getAutorename() {
        return this.autorename;
    }

    @Override // com.dropbox.core.v2.files.RelocationBatchArgBase
    public List<RelocationPath> getEntries() {
        return this.entries;
    }

    @Override // com.dropbox.core.v2.files.RelocationBatchArgBase
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{Boolean.valueOf(this.allowSharedFolder), Boolean.valueOf(this.allowOwnershipTransfer)});
    }

    @Override // com.dropbox.core.v2.files.RelocationBatchArgBase
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.files.RelocationBatchArgBase
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
