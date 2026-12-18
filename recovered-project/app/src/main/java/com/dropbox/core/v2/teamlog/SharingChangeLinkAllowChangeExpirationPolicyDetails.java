package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.EnforceLinkPasswordPolicy;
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
public class SharingChangeLinkAllowChangeExpirationPolicyDetails {
    protected final EnforceLinkPasswordPolicy newValue;
    protected final EnforceLinkPasswordPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SharingChangeLinkAllowChangeExpirationPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharingChangeLinkAllowChangeExpirationPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharingChangeLinkAllowChangeExpirationPolicyDetails sharingChangeLinkAllowChangeExpirationPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                EnforceLinkPasswordPolicy enforceLinkPasswordPolicy = null;
                EnforceLinkPasswordPolicy enforceLinkPasswordPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        enforceLinkPasswordPolicy = EnforceLinkPasswordPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        enforceLinkPasswordPolicy2 = (EnforceLinkPasswordPolicy) StoneSerializers.nullable(EnforceLinkPasswordPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (enforceLinkPasswordPolicy != null) {
                    sharingChangeLinkAllowChangeExpirationPolicyDetails = new SharingChangeLinkAllowChangeExpirationPolicyDetails(enforceLinkPasswordPolicy, enforceLinkPasswordPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(sharingChangeLinkAllowChangeExpirationPolicyDetails, sharingChangeLinkAllowChangeExpirationPolicyDetails.toStringMultiline());
                    return sharingChangeLinkAllowChangeExpirationPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharingChangeLinkAllowChangeExpirationPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharingChangeLinkAllowChangeExpirationPolicyDetails sharingChangeLinkAllowChangeExpirationPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            EnforceLinkPasswordPolicy.Serializer serializer = EnforceLinkPasswordPolicy.Serializer.INSTANCE;
            serializer.serialize(sharingChangeLinkAllowChangeExpirationPolicyDetails.newValue, w51Var);
            if (sharingChangeLinkAllowChangeExpirationPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) sharingChangeLinkAllowChangeExpirationPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharingChangeLinkAllowChangeExpirationPolicyDetails(EnforceLinkPasswordPolicy enforceLinkPasswordPolicy) {
        this(enforceLinkPasswordPolicy, null);
    }

    public SharingChangeLinkAllowChangeExpirationPolicyDetails(EnforceLinkPasswordPolicy enforceLinkPasswordPolicy, EnforceLinkPasswordPolicy enforceLinkPasswordPolicy2) {
        if (enforceLinkPasswordPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = enforceLinkPasswordPolicy;
        this.previousValue = enforceLinkPasswordPolicy2;
    }

    public boolean equals(Object obj) {
        SharingChangeLinkAllowChangeExpirationPolicyDetails sharingChangeLinkAllowChangeExpirationPolicyDetails;
        EnforceLinkPasswordPolicy enforceLinkPasswordPolicy;
        EnforceLinkPasswordPolicy enforceLinkPasswordPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((enforceLinkPasswordPolicy = this.newValue) == (enforceLinkPasswordPolicy2 = (sharingChangeLinkAllowChangeExpirationPolicyDetails = (SharingChangeLinkAllowChangeExpirationPolicyDetails) obj).newValue) || enforceLinkPasswordPolicy.equals(enforceLinkPasswordPolicy2))) {
            EnforceLinkPasswordPolicy enforceLinkPasswordPolicy3 = this.previousValue;
            EnforceLinkPasswordPolicy enforceLinkPasswordPolicy4 = sharingChangeLinkAllowChangeExpirationPolicyDetails.previousValue;
            if (enforceLinkPasswordPolicy3 == enforceLinkPasswordPolicy4) {
                return true;
            }
            if (enforceLinkPasswordPolicy3 != null && enforceLinkPasswordPolicy3.equals(enforceLinkPasswordPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public EnforceLinkPasswordPolicy getNewValue() {
        return this.newValue;
    }

    public EnforceLinkPasswordPolicy getPreviousValue() {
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
