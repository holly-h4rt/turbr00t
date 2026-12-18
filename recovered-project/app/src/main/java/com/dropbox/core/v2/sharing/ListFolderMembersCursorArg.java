package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.MemberAction;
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
public class ListFolderMembersCursorArg {
    protected final List<MemberAction> actions;
    protected final long limit;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected List<MemberAction> actions = null;
        protected long limit = 1000;

        public ListFolderMembersCursorArg build() {
            return new ListFolderMembersCursorArg(this.actions, this.limit);
        }

        public Builder withActions(List<MemberAction> list) {
            if (list != null) {
                Iterator<MemberAction> it = list.iterator();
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
    public static class Serializer extends StructSerializer<ListFolderMembersCursorArg> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListFolderMembersCursorArg deserialize(f61 f61Var, boolean z) {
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
                if ("actions".equals(mo4081)) {
                    list = (List) StoneSerializers.nullable(StoneSerializers.list(MemberAction.Serializer.INSTANCE)).deserialize(f61Var);
                } else if ("limit".equals(mo4081)) {
                    l = StoneSerializers.uInt32().deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            ListFolderMembersCursorArg listFolderMembersCursorArg = new ListFolderMembersCursorArg(list, l.longValue());
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(listFolderMembersCursorArg, listFolderMembersCursorArg.toStringMultiline());
            return listFolderMembersCursorArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListFolderMembersCursorArg listFolderMembersCursorArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (listFolderMembersCursorArg.actions != null) {
                w51Var.mo5803("actions");
                StoneSerializers.nullable(StoneSerializers.list(MemberAction.Serializer.INSTANCE)).serialize((StoneSerializer) listFolderMembersCursorArg.actions, w51Var);
            }
            w51Var.mo5803("limit");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(listFolderMembersCursorArg.limit), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListFolderMembersCursorArg() {
        this(null, 1000L);
    }

    public ListFolderMembersCursorArg(List<MemberAction> list, long j) {
        if (list != null) {
            Iterator<MemberAction> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'actions' is null");
                    throw null;
                }
            }
        }
        this.actions = list;
        if (j < 1) {
            jk.m6316("Number 'limit' is smaller than 1L");
            throw null;
        }
        if (j <= 1000) {
            this.limit = j;
        } else {
            jk.m6316("Number 'limit' is larger than 1000L");
            throw null;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        ListFolderMembersCursorArg listFolderMembersCursorArg;
        List<MemberAction> list;
        List<MemberAction> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.actions) == (list2 = (listFolderMembersCursorArg = (ListFolderMembersCursorArg) obj).actions) || (list != null && list.equals(list2))) && this.limit == listFolderMembersCursorArg.limit;
        }
        return true;
    }

    public List<MemberAction> getActions() {
        return this.actions;
    }

    public long getLimit() {
        return this.limit;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.actions, Long.valueOf(this.limit)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
