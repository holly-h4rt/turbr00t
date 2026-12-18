package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.FolderAction;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ListFoldersArgs {
    protected final List<FolderAction> actions;
    protected final long limit;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected long limit = 1000;
        protected List<FolderAction> actions = null;

        public ListFoldersArgs build() {
            return new ListFoldersArgs(this.limit, this.actions);
        }

        public Builder withActions(List<FolderAction> list) {
            if (list != null) {
                Iterator<FolderAction> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'actions' is null");
                        return null;
                    }
                }
            }
            this.actions = list;
            return this;
        }

        public Builder withLimit(Long l) {
            String str;
            if (l.longValue() < 1) {
                str = "Number 'limit' is smaller than 1L";
            } else {
                if (l.longValue() <= 1000) {
                    this.limit = l.longValue();
                    return this;
                }
                str = "Number 'limit' is larger than 1000L";
            }
            jk.m6316(str);
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListFoldersArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListFoldersArgs deserialize(f61 f61Var, boolean z) {
            String str;
            List list = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            Long l = 1000L;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("limit".equals(mo4081)) {
                    l = StoneSerializers.uInt32().deserialize(f61Var);
                } else if ("actions".equals(mo4081)) {
                    list = (List) StoneSerializers.nullable(StoneSerializers.list(FolderAction.Serializer.INSTANCE)).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            ListFoldersArgs listFoldersArgs = new ListFoldersArgs(l.longValue(), list);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(listFoldersArgs, listFoldersArgs.toStringMultiline());
            return listFoldersArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListFoldersArgs listFoldersArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("limit");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(listFoldersArgs.limit), w51Var);
            if (listFoldersArgs.actions != null) {
                w51Var.mo5803("actions");
                StoneSerializers.nullable(StoneSerializers.list(FolderAction.Serializer.INSTANCE)).serialize((StoneSerializer) listFoldersArgs.actions, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListFoldersArgs() {
        this(1000L, null);
    }

    public ListFoldersArgs(long j, List<FolderAction> list) {
        if (j < 1) {
            jk.m6316("Number 'limit' is smaller than 1L");
            throw null;
        }
        if (j > 1000) {
            jk.m6316("Number 'limit' is larger than 1000L");
            throw null;
        }
        this.limit = j;
        if (list != null) {
            Iterator<FolderAction> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'actions' is null");
                    throw null;
                }
            }
        }
        this.actions = list;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            ListFoldersArgs listFoldersArgs = (ListFoldersArgs) obj;
            if (this.limit == listFoldersArgs.limit) {
                List<FolderAction> list = this.actions;
                List<FolderAction> list2 = listFoldersArgs.actions;
                if (list == list2) {
                    return true;
                }
                if (list != null && list.equals(list2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<FolderAction> getActions() {
        return this.actions;
    }

    public long getLimit() {
        return this.limit;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.limit), this.actions});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
