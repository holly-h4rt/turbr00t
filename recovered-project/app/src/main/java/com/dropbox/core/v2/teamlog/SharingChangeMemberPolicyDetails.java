package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SharingMemberPolicy;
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
public class SharingChangeMemberPolicyDetails {
    protected final SharingMemberPolicy newValue;
    protected final SharingMemberPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharingChangeMemberPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharingChangeMemberPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharingChangeMemberPolicyDetails sharingChangeMemberPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SharingMemberPolicy sharingMemberPolicy = null;
                SharingMemberPolicy sharingMemberPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        sharingMemberPolicy = SharingMemberPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        sharingMemberPolicy2 = (SharingMemberPolicy) StoneSerializers.nullable(SharingMemberPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (sharingMemberPolicy != null) {
                    sharingChangeMemberPolicyDetails = new SharingChangeMemberPolicyDetails(sharingMemberPolicy, sharingMemberPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharingChangeMemberPolicyDetails, sharingChangeMemberPolicyDetails.toStringMultiline());
                    return sharingChangeMemberPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharingChangeMemberPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharingChangeMemberPolicyDetails sharingChangeMemberPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            SharingMemberPolicy.Serializer serializer = SharingMemberPolicy.Serializer.INSTANCE;
            serializer.serialize(sharingChangeMemberPolicyDetails.newValue, w51Var);
            if (sharingChangeMemberPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharingChangeMemberPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharingChangeMemberPolicyDetails(SharingMemberPolicy sharingMemberPolicy) {
        this(sharingMemberPolicy, null);
    }

    public SharingChangeMemberPolicyDetails(SharingMemberPolicy sharingMemberPolicy, SharingMemberPolicy sharingMemberPolicy2) {
        if (sharingMemberPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = sharingMemberPolicy;
        this.previousValue = sharingMemberPolicy2;
    }

    public boolean equals(Object obj) {
        SharingChangeMemberPolicyDetails sharingChangeMemberPolicyDetails;
        SharingMemberPolicy sharingMemberPolicy;
        SharingMemberPolicy sharingMemberPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((sharingMemberPolicy = this.newValue) == (sharingMemberPolicy2 = (sharingChangeMemberPolicyDetails = (SharingChangeMemberPolicyDetails) obj).newValue) || sharingMemberPolicy.equals(sharingMemberPolicy2))) {
            SharingMemberPolicy sharingMemberPolicy3 = this.previousValue;
            SharingMemberPolicy sharingMemberPolicy4 = sharingChangeMemberPolicyDetails.previousValue;
            if (sharingMemberPolicy3 == sharingMemberPolicy4) {
                return true;
            }
            if (sharingMemberPolicy3 != null && sharingMemberPolicy3.equals(sharingMemberPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public SharingMemberPolicy getNewValue() {
        return this.newValue;
    }

    public SharingMemberPolicy getPreviousValue() {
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
