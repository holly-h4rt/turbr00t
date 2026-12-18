package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.MemberPolicy;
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
public class SharedFolderChangeMembersPolicyDetails {
    protected final MemberPolicy newValue;
    protected final MemberPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharedFolderChangeMembersPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedFolderChangeMembersPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedFolderChangeMembersPolicyDetails sharedFolderChangeMembersPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MemberPolicy memberPolicy = null;
                MemberPolicy memberPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        memberPolicy = MemberPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        memberPolicy2 = (MemberPolicy) StoneSerializers.nullable(MemberPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberPolicy != null) {
                    sharedFolderChangeMembersPolicyDetails = new SharedFolderChangeMembersPolicyDetails(memberPolicy, memberPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharedFolderChangeMembersPolicyDetails, sharedFolderChangeMembersPolicyDetails.toStringMultiline());
                    return sharedFolderChangeMembersPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedFolderChangeMembersPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedFolderChangeMembersPolicyDetails sharedFolderChangeMembersPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            MemberPolicy.Serializer serializer = MemberPolicy.Serializer.INSTANCE;
            serializer.serialize(sharedFolderChangeMembersPolicyDetails.newValue, w51Var);
            if (sharedFolderChangeMembersPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharedFolderChangeMembersPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedFolderChangeMembersPolicyDetails(MemberPolicy memberPolicy) {
        this(memberPolicy, null);
    }

    public SharedFolderChangeMembersPolicyDetails(MemberPolicy memberPolicy, MemberPolicy memberPolicy2) {
        if (memberPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = memberPolicy;
        this.previousValue = memberPolicy2;
    }

    public boolean equals(Object obj) {
        SharedFolderChangeMembersPolicyDetails sharedFolderChangeMembersPolicyDetails;
        MemberPolicy memberPolicy;
        MemberPolicy memberPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((memberPolicy = this.newValue) == (memberPolicy2 = (sharedFolderChangeMembersPolicyDetails = (SharedFolderChangeMembersPolicyDetails) obj).newValue) || memberPolicy.equals(memberPolicy2))) {
            MemberPolicy memberPolicy3 = this.previousValue;
            MemberPolicy memberPolicy4 = sharedFolderChangeMembersPolicyDetails.previousValue;
            if (memberPolicy3 == memberPolicy4) {
                return true;
            }
            if (memberPolicy3 != null && memberPolicy3.equals(memberPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public MemberPolicy getNewValue() {
        return this.newValue;
    }

    public MemberPolicy getPreviousValue() {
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
