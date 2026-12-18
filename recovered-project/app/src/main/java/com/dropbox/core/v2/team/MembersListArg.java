package com.dropbox.core.v2.team;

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
public class MembersListArg {
    protected final boolean includeRemoved;
    protected final long limit;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected long limit = 1000;
        protected boolean includeRemoved = false;

        public MembersListArg build() {
            return new MembersListArg(this.limit, this.includeRemoved);
        }

        public Builder withIncludeRemoved(Boolean bool) {
            this.includeRemoved = bool != null ? bool.booleanValue() : false;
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
    public static class Serializer extends StructSerializer<MembersListArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersListArg deserialize(f61 f61Var, boolean z) {
            String str;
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
            Boolean bool = Boolean.FALSE;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("limit".equals(mo4081)) {
                    l = StoneSerializers.uInt32().deserialize(f61Var);
                } else if ("include_removed".equals(mo4081)) {
                    bool = StoneSerializers.boolean_().deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            MembersListArg membersListArg = new MembersListArg(l.longValue(), bool.booleanValue());
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(membersListArg, membersListArg.toStringMultiline());
            return membersListArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersListArg membersListArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("limit");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(membersListArg.limit), w51Var);
            w51Var.mo5803("include_removed");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(membersListArg.includeRemoved), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersListArg() {
        this(1000L, false);
    }

    public MembersListArg(long j, boolean z) {
        if (j < 1) {
            jk.m6316("Number 'limit' is smaller than 1L");
            throw null;
        }
        if (j > 1000) {
            jk.m6316("Number 'limit' is larger than 1000L");
            throw null;
        }
        this.limit = j;
        this.includeRemoved = z;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            MembersListArg membersListArg = (MembersListArg) obj;
            if (this.limit == membersListArg.limit && this.includeRemoved == membersListArg.includeRemoved) {
                return true;
            }
        }
        return false;
    }

    public boolean getIncludeRemoved() {
        return this.includeRemoved;
    }

    public long getLimit() {
        return this.limit;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.limit), Boolean.valueOf(this.includeRemoved)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
