package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.SsoPolicy;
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
public class SsoChangePolicyDetails {
    protected final SsoPolicy newValue;
    protected final SsoPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SsoChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SsoChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SsoChangePolicyDetails ssoChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SsoPolicy ssoPolicy = null;
                SsoPolicy ssoPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        ssoPolicy = SsoPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        ssoPolicy2 = (SsoPolicy) StoneSerializers.nullable(SsoPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (ssoPolicy != null) {
                    ssoChangePolicyDetails = new SsoChangePolicyDetails(ssoPolicy, ssoPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(ssoChangePolicyDetails, ssoChangePolicyDetails.toStringMultiline());
                    return ssoChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return ssoChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SsoChangePolicyDetails ssoChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            SsoPolicy.Serializer serializer = SsoPolicy.Serializer.INSTANCE;
            serializer.serialize(ssoChangePolicyDetails.newValue, w51Var);
            if (ssoChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) ssoChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SsoChangePolicyDetails(SsoPolicy ssoPolicy) {
        this(ssoPolicy, null);
    }

    public SsoChangePolicyDetails(SsoPolicy ssoPolicy, SsoPolicy ssoPolicy2) {
        if (ssoPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = ssoPolicy;
        this.previousValue = ssoPolicy2;
    }

    public boolean equals(Object obj) {
        SsoChangePolicyDetails ssoChangePolicyDetails;
        SsoPolicy ssoPolicy;
        SsoPolicy ssoPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((ssoPolicy = this.newValue) == (ssoPolicy2 = (ssoChangePolicyDetails = (SsoChangePolicyDetails) obj).newValue) || ssoPolicy.equals(ssoPolicy2))) {
            SsoPolicy ssoPolicy3 = this.previousValue;
            SsoPolicy ssoPolicy4 = ssoChangePolicyDetails.previousValue;
            if (ssoPolicy3 == ssoPolicy4) {
                return true;
            }
            if (ssoPolicy3 != null && ssoPolicy3.equals(ssoPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public SsoPolicy getNewValue() {
        return this.newValue;
    }

    public SsoPolicy getPreviousValue() {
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
