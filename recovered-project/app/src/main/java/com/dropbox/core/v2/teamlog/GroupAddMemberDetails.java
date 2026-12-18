package com.dropbox.core.v2.teamlog;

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

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GroupAddMemberDetails {
    protected final boolean isGroupOwner;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GroupAddMemberDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupAddMemberDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupAddMemberDetails groupAddMemberDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("is_group_owner", f61Var)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (bool != null) {
                    groupAddMemberDetails = new GroupAddMemberDetails(bool.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(groupAddMemberDetails, groupAddMemberDetails.toStringMultiline());
                    return groupAddMemberDetails;
                }
                m5288 = "Required field \"is_group_owner\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupAddMemberDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupAddMemberDetails groupAddMemberDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("is_group_owner");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(groupAddMemberDetails.isGroupOwner), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupAddMemberDetails(boolean z) {
        this.isGroupOwner = z;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && this.isGroupOwner == ((GroupAddMemberDetails) obj).isGroupOwner;
        }
        return true;
    }

    public boolean getIsGroupOwner() {
        return this.isGroupOwner;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.isGroupOwner)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
