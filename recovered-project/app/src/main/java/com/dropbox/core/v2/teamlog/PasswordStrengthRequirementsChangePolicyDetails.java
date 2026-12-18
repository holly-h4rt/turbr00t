package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.PasswordStrengthPolicy;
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
public class PasswordStrengthRequirementsChangePolicyDetails {
    protected final PasswordStrengthPolicy newValue;
    protected final PasswordStrengthPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PasswordStrengthRequirementsChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PasswordStrengthRequirementsChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PasswordStrengthRequirementsChangePolicyDetails passwordStrengthRequirementsChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PasswordStrengthPolicy passwordStrengthPolicy = null;
                PasswordStrengthPolicy passwordStrengthPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        passwordStrengthPolicy = PasswordStrengthPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        passwordStrengthPolicy2 = PasswordStrengthPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (passwordStrengthPolicy == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (passwordStrengthPolicy2 != null) {
                        passwordStrengthRequirementsChangePolicyDetails = new PasswordStrengthRequirementsChangePolicyDetails(passwordStrengthPolicy, passwordStrengthPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(passwordStrengthRequirementsChangePolicyDetails, passwordStrengthRequirementsChangePolicyDetails.toStringMultiline());
                        return passwordStrengthRequirementsChangePolicyDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return passwordStrengthRequirementsChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PasswordStrengthRequirementsChangePolicyDetails passwordStrengthRequirementsChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            PasswordStrengthPolicy.Serializer serializer = PasswordStrengthPolicy.Serializer.INSTANCE;
            serializer.serialize(passwordStrengthRequirementsChangePolicyDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(passwordStrengthRequirementsChangePolicyDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PasswordStrengthRequirementsChangePolicyDetails(PasswordStrengthPolicy passwordStrengthPolicy, PasswordStrengthPolicy passwordStrengthPolicy2) {
        if (passwordStrengthPolicy == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = passwordStrengthPolicy;
        if (passwordStrengthPolicy2 != null) {
            this.newValue = passwordStrengthPolicy2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PasswordStrengthRequirementsChangePolicyDetails passwordStrengthRequirementsChangePolicyDetails;
        PasswordStrengthPolicy passwordStrengthPolicy;
        PasswordStrengthPolicy passwordStrengthPolicy2;
        PasswordStrengthPolicy passwordStrengthPolicy3;
        PasswordStrengthPolicy passwordStrengthPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((passwordStrengthPolicy = this.previousValue) == (passwordStrengthPolicy2 = (passwordStrengthRequirementsChangePolicyDetails = (PasswordStrengthRequirementsChangePolicyDetails) obj).previousValue) || passwordStrengthPolicy.equals(passwordStrengthPolicy2)) && ((passwordStrengthPolicy3 = this.newValue) == (passwordStrengthPolicy4 = passwordStrengthRequirementsChangePolicyDetails.newValue) || passwordStrengthPolicy3.equals(passwordStrengthPolicy4));
        }
        return true;
    }

    public PasswordStrengthPolicy getNewValue() {
        return this.newValue;
    }

    public PasswordStrengthPolicy getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
