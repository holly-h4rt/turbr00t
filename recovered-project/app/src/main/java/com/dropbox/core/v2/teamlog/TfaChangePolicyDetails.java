package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.TwoStepVerificationPolicy;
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
public class TfaChangePolicyDetails {
    protected final TwoStepVerificationPolicy newValue;
    protected final TwoStepVerificationPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TfaChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TfaChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TfaChangePolicyDetails tfaChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TwoStepVerificationPolicy twoStepVerificationPolicy = null;
                TwoStepVerificationPolicy twoStepVerificationPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        twoStepVerificationPolicy = TwoStepVerificationPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        twoStepVerificationPolicy2 = (TwoStepVerificationPolicy) StoneSerializers.nullable(TwoStepVerificationPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (twoStepVerificationPolicy != null) {
                    tfaChangePolicyDetails = new TfaChangePolicyDetails(twoStepVerificationPolicy, twoStepVerificationPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(tfaChangePolicyDetails, tfaChangePolicyDetails.toStringMultiline());
                    return tfaChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return tfaChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TfaChangePolicyDetails tfaChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            TwoStepVerificationPolicy.Serializer serializer = TwoStepVerificationPolicy.Serializer.INSTANCE;
            serializer.serialize(tfaChangePolicyDetails.newValue, w51Var);
            if (tfaChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) tfaChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TfaChangePolicyDetails(TwoStepVerificationPolicy twoStepVerificationPolicy) {
        this(twoStepVerificationPolicy, null);
    }

    public TfaChangePolicyDetails(TwoStepVerificationPolicy twoStepVerificationPolicy, TwoStepVerificationPolicy twoStepVerificationPolicy2) {
        if (twoStepVerificationPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = twoStepVerificationPolicy;
        this.previousValue = twoStepVerificationPolicy2;
    }

    public boolean equals(Object obj) {
        TfaChangePolicyDetails tfaChangePolicyDetails;
        TwoStepVerificationPolicy twoStepVerificationPolicy;
        TwoStepVerificationPolicy twoStepVerificationPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((twoStepVerificationPolicy = this.newValue) == (twoStepVerificationPolicy2 = (tfaChangePolicyDetails = (TfaChangePolicyDetails) obj).newValue) || twoStepVerificationPolicy.equals(twoStepVerificationPolicy2))) {
            TwoStepVerificationPolicy twoStepVerificationPolicy3 = this.previousValue;
            TwoStepVerificationPolicy twoStepVerificationPolicy4 = tfaChangePolicyDetails.previousValue;
            if (twoStepVerificationPolicy3 == twoStepVerificationPolicy4) {
                return true;
            }
            if (twoStepVerificationPolicy3 != null && twoStepVerificationPolicy3.equals(twoStepVerificationPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public TwoStepVerificationPolicy getNewValue() {
        return this.newValue;
    }

    public TwoStepVerificationPolicy getPreviousValue() {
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
