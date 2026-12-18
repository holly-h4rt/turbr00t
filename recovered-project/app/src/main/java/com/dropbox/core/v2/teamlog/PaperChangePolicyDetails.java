package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.PaperEnabledPolicy;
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
public class PaperChangePolicyDetails {
    protected final PaperEnabledPolicy newValue;
    protected final PaperEnabledPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<PaperChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperChangePolicyDetails paperChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PaperEnabledPolicy paperEnabledPolicy = null;
                PaperEnabledPolicy paperEnabledPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        paperEnabledPolicy = PaperEnabledPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        paperEnabledPolicy2 = (PaperEnabledPolicy) StoneSerializers.nullable(PaperEnabledPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (paperEnabledPolicy != null) {
                    paperChangePolicyDetails = new PaperChangePolicyDetails(paperEnabledPolicy, paperEnabledPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperChangePolicyDetails, paperChangePolicyDetails.toStringMultiline());
                    return paperChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperChangePolicyDetails paperChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            PaperEnabledPolicy.Serializer serializer = PaperEnabledPolicy.Serializer.INSTANCE;
            serializer.serialize(paperChangePolicyDetails.newValue, w51Var);
            if (paperChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) paperChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperChangePolicyDetails(PaperEnabledPolicy paperEnabledPolicy) {
        this(paperEnabledPolicy, null);
    }

    public PaperChangePolicyDetails(PaperEnabledPolicy paperEnabledPolicy, PaperEnabledPolicy paperEnabledPolicy2) {
        if (paperEnabledPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = paperEnabledPolicy;
        this.previousValue = paperEnabledPolicy2;
    }

    public boolean equals(Object obj) {
        PaperChangePolicyDetails paperChangePolicyDetails;
        PaperEnabledPolicy paperEnabledPolicy;
        PaperEnabledPolicy paperEnabledPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((paperEnabledPolicy = this.newValue) == (paperEnabledPolicy2 = (paperChangePolicyDetails = (PaperChangePolicyDetails) obj).newValue) || paperEnabledPolicy.equals(paperEnabledPolicy2))) {
            PaperEnabledPolicy paperEnabledPolicy3 = this.previousValue;
            PaperEnabledPolicy paperEnabledPolicy4 = paperChangePolicyDetails.previousValue;
            if (paperEnabledPolicy3 == paperEnabledPolicy4) {
                return true;
            }
            if (paperEnabledPolicy3 != null && paperEnabledPolicy3.equals(paperEnabledPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public PaperEnabledPolicy getNewValue() {
        return this.newValue;
    }

    public PaperEnabledPolicy getPreviousValue() {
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
