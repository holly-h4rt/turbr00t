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
public class IncludeMembersArg {
    protected final boolean returnMembers;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<IncludeMembersArg> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public IncludeMembersArg deserialize(f61 f61Var, boolean z) {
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
            Boolean bool = Boolean.TRUE;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                if (zw1.m10458("return_members", f61Var)) {
                    bool = StoneSerializers.boolean_().deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            IncludeMembersArg includeMembersArg = new IncludeMembersArg(bool.booleanValue());
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(includeMembersArg, includeMembersArg.toStringMultiline());
            return includeMembersArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(IncludeMembersArg includeMembersArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("return_members");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(includeMembersArg.returnMembers), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public IncludeMembersArg() {
        this(true);
    }

    public IncludeMembersArg(boolean z) {
        this.returnMembers = z;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && this.returnMembers == ((IncludeMembersArg) obj).returnMembers;
        }
        return true;
    }

    public boolean getReturnMembers() {
        return this.returnMembers;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.returnMembers)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
