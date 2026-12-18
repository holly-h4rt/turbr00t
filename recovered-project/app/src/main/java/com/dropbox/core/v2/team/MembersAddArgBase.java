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
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersAddArgBase {
    protected final boolean forceAsync;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersAddArgBase> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersAddArgBase deserialize(f61 f61Var, boolean z) {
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
            Boolean bool = Boolean.FALSE;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                if (zw1.m10458("force_async", f61Var)) {
                    bool = StoneSerializers.boolean_().deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            MembersAddArgBase membersAddArgBase = new MembersAddArgBase(bool.booleanValue());
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(membersAddArgBase, membersAddArgBase.toStringMultiline());
            return membersAddArgBase;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersAddArgBase membersAddArgBase, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("force_async");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(membersAddArgBase.forceAsync), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersAddArgBase() {
        this(false);
    }

    public MembersAddArgBase(boolean z) {
        this.forceAsync = z;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && this.forceAsync == ((MembersAddArgBase) obj).forceAsync;
        }
        return true;
    }

    public boolean getForceAsync() {
        return this.forceAsync;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.forceAsync)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
