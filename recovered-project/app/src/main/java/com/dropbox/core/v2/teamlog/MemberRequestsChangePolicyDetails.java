package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.MemberRequestsPolicy;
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
public class MemberRequestsChangePolicyDetails {
    protected final MemberRequestsPolicy newValue;
    protected final MemberRequestsPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberRequestsChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberRequestsChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberRequestsChangePolicyDetails memberRequestsChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MemberRequestsPolicy memberRequestsPolicy = null;
                MemberRequestsPolicy memberRequestsPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        memberRequestsPolicy = MemberRequestsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        memberRequestsPolicy2 = (MemberRequestsPolicy) StoneSerializers.nullable(MemberRequestsPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberRequestsPolicy != null) {
                    memberRequestsChangePolicyDetails = new MemberRequestsChangePolicyDetails(memberRequestsPolicy, memberRequestsPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberRequestsChangePolicyDetails, memberRequestsChangePolicyDetails.toStringMultiline());
                    return memberRequestsChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberRequestsChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberRequestsChangePolicyDetails memberRequestsChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            MemberRequestsPolicy.Serializer serializer = MemberRequestsPolicy.Serializer.INSTANCE;
            serializer.serialize(memberRequestsChangePolicyDetails.newValue, w51Var);
            if (memberRequestsChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) memberRequestsChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberRequestsChangePolicyDetails(MemberRequestsPolicy memberRequestsPolicy) {
        this(memberRequestsPolicy, null);
    }

    public MemberRequestsChangePolicyDetails(MemberRequestsPolicy memberRequestsPolicy, MemberRequestsPolicy memberRequestsPolicy2) {
        if (memberRequestsPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = memberRequestsPolicy;
        this.previousValue = memberRequestsPolicy2;
    }

    public boolean equals(Object obj) {
        MemberRequestsChangePolicyDetails memberRequestsChangePolicyDetails;
        MemberRequestsPolicy memberRequestsPolicy;
        MemberRequestsPolicy memberRequestsPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((memberRequestsPolicy = this.newValue) == (memberRequestsPolicy2 = (memberRequestsChangePolicyDetails = (MemberRequestsChangePolicyDetails) obj).newValue) || memberRequestsPolicy.equals(memberRequestsPolicy2))) {
            MemberRequestsPolicy memberRequestsPolicy3 = this.previousValue;
            MemberRequestsPolicy memberRequestsPolicy4 = memberRequestsChangePolicyDetails.previousValue;
            if (memberRequestsPolicy3 == memberRequestsPolicy4) {
                return true;
            }
            if (memberRequestsPolicy3 != null && memberRequestsPolicy3.equals(memberRequestsPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public MemberRequestsPolicy getNewValue() {
        return this.newValue;
    }

    public MemberRequestsPolicy getPreviousValue() {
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
