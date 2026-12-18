package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.PaperDeploymentPolicy;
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
public class PaperChangeDeploymentPolicyDetails {
    protected final PaperDeploymentPolicy newValue;
    protected final PaperDeploymentPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperChangeDeploymentPolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperChangeDeploymentPolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperChangeDeploymentPolicyDetails paperChangeDeploymentPolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PaperDeploymentPolicy paperDeploymentPolicy = null;
                PaperDeploymentPolicy paperDeploymentPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        paperDeploymentPolicy = PaperDeploymentPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        paperDeploymentPolicy2 = (PaperDeploymentPolicy) StoneSerializers.nullable(PaperDeploymentPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (paperDeploymentPolicy != null) {
                    paperChangeDeploymentPolicyDetails = new PaperChangeDeploymentPolicyDetails(paperDeploymentPolicy, paperDeploymentPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperChangeDeploymentPolicyDetails, paperChangeDeploymentPolicyDetails.toStringMultiline());
                    return paperChangeDeploymentPolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperChangeDeploymentPolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperChangeDeploymentPolicyDetails paperChangeDeploymentPolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            PaperDeploymentPolicy.Serializer serializer = PaperDeploymentPolicy.Serializer.INSTANCE;
            serializer.serialize(paperChangeDeploymentPolicyDetails.newValue, w51Var);
            if (paperChangeDeploymentPolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) paperChangeDeploymentPolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperChangeDeploymentPolicyDetails(PaperDeploymentPolicy paperDeploymentPolicy) {
        this(paperDeploymentPolicy, null);
    }

    public PaperChangeDeploymentPolicyDetails(PaperDeploymentPolicy paperDeploymentPolicy, PaperDeploymentPolicy paperDeploymentPolicy2) {
        if (paperDeploymentPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = paperDeploymentPolicy;
        this.previousValue = paperDeploymentPolicy2;
    }

    public boolean equals(Object obj) {
        PaperChangeDeploymentPolicyDetails paperChangeDeploymentPolicyDetails;
        PaperDeploymentPolicy paperDeploymentPolicy;
        PaperDeploymentPolicy paperDeploymentPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((paperDeploymentPolicy = this.newValue) == (paperDeploymentPolicy2 = (paperChangeDeploymentPolicyDetails = (PaperChangeDeploymentPolicyDetails) obj).newValue) || paperDeploymentPolicy.equals(paperDeploymentPolicy2))) {
            PaperDeploymentPolicy paperDeploymentPolicy3 = this.previousValue;
            PaperDeploymentPolicy paperDeploymentPolicy4 = paperChangeDeploymentPolicyDetails.previousValue;
            if (paperDeploymentPolicy3 == paperDeploymentPolicy4) {
                return true;
            }
            if (paperDeploymentPolicy3 != null && paperDeploymentPolicy3.equals(paperDeploymentPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public PaperDeploymentPolicy getNewValue() {
        return this.newValue;
    }

    public PaperDeploymentPolicy getPreviousValue() {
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
