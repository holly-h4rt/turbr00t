package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SharedFolderMembersInheritancePolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SharedFolderChangeMembersInheritancePolicyDetails {
    protected final SharedFolderMembersInheritancePolicy newValue;
    protected final SharedFolderMembersInheritancePolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedFolderChangeMembersInheritancePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedFolderChangeMembersInheritancePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedFolderChangeMembersInheritancePolicyDetails sharedFolderChangeMembersInheritancePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SharedFolderMembersInheritancePolicy sharedFolderMembersInheritancePolicy = null;
                SharedFolderMembersInheritancePolicy sharedFolderMembersInheritancePolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        sharedFolderMembersInheritancePolicy = SharedFolderMembersInheritancePolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        sharedFolderMembersInheritancePolicy2 = (SharedFolderMembersInheritancePolicy) StoneSerializers.nullable(SharedFolderMembersInheritancePolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (sharedFolderMembersInheritancePolicy != null) {
                    sharedFolderChangeMembersInheritancePolicyDetails = new SharedFolderChangeMembersInheritancePolicyDetails(sharedFolderMembersInheritancePolicy, sharedFolderMembersInheritancePolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedFolderChangeMembersInheritancePolicyDetails, sharedFolderChangeMembersInheritancePolicyDetails.toStringMultiline());
                    return sharedFolderChangeMembersInheritancePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedFolderChangeMembersInheritancePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedFolderChangeMembersInheritancePolicyDetails sharedFolderChangeMembersInheritancePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            SharedFolderMembersInheritancePolicy.Serializer serializer = SharedFolderMembersInheritancePolicy.Serializer.INSTANCE;
            serializer.serialize(sharedFolderChangeMembersInheritancePolicyDetails.newValue, w51Var);
            if (sharedFolderChangeMembersInheritancePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharedFolderChangeMembersInheritancePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedFolderChangeMembersInheritancePolicyDetails(SharedFolderMembersInheritancePolicy sharedFolderMembersInheritancePolicy) {
        this(sharedFolderMembersInheritancePolicy, null);
    }

    public SharedFolderChangeMembersInheritancePolicyDetails(SharedFolderMembersInheritancePolicy sharedFolderMembersInheritancePolicy, SharedFolderMembersInheritancePolicy sharedFolderMembersInheritancePolicy2) {
        if (sharedFolderMembersInheritancePolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = sharedFolderMembersInheritancePolicy;
        this.previousValue = sharedFolderMembersInheritancePolicy2;
    }

    public boolean equals(Object obj) {
        SharedFolderChangeMembersInheritancePolicyDetails sharedFolderChangeMembersInheritancePolicyDetails;
        SharedFolderMembersInheritancePolicy sharedFolderMembersInheritancePolicy;
        SharedFolderMembersInheritancePolicy sharedFolderMembersInheritancePolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((sharedFolderMembersInheritancePolicy = this.newValue) == (sharedFolderMembersInheritancePolicy2 = (sharedFolderChangeMembersInheritancePolicyDetails = (SharedFolderChangeMembersInheritancePolicyDetails) obj).newValue) || sharedFolderMembersInheritancePolicy.equals(sharedFolderMembersInheritancePolicy2))) {
            SharedFolderMembersInheritancePolicy sharedFolderMembersInheritancePolicy3 = this.previousValue;
            SharedFolderMembersInheritancePolicy sharedFolderMembersInheritancePolicy4 = sharedFolderChangeMembersInheritancePolicyDetails.previousValue;
            if (sharedFolderMembersInheritancePolicy3 == sharedFolderMembersInheritancePolicy4) {
                return true;
            }
            if (sharedFolderMembersInheritancePolicy3 != null && sharedFolderMembersInheritancePolicy3.equals(sharedFolderMembersInheritancePolicy4)) {
                return true;
            }
        }
        return false;
    }

    public SharedFolderMembersInheritancePolicy getNewValue() {
        return this.newValue;
    }

    public SharedFolderMembersInheritancePolicy getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
