package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.WatermarkingPolicy;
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
public class WatermarkingPolicyChangedDetails {
    protected final WatermarkingPolicy newValue;
    protected final WatermarkingPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<WatermarkingPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public WatermarkingPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            WatermarkingPolicyChangedDetails watermarkingPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                WatermarkingPolicy watermarkingPolicy = null;
                WatermarkingPolicy watermarkingPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        watermarkingPolicy = WatermarkingPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        watermarkingPolicy2 = WatermarkingPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (watermarkingPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (watermarkingPolicy2 != null) {
                        watermarkingPolicyChangedDetails = new WatermarkingPolicyChangedDetails(watermarkingPolicy, watermarkingPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(watermarkingPolicyChangedDetails, watermarkingPolicyChangedDetails.toStringMultiline());
                        return watermarkingPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return watermarkingPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(WatermarkingPolicyChangedDetails watermarkingPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            WatermarkingPolicy.Serializer serializer = WatermarkingPolicy.Serializer.INSTANCE;
            serializer.serialize(watermarkingPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(watermarkingPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public WatermarkingPolicyChangedDetails(WatermarkingPolicy watermarkingPolicy, WatermarkingPolicy watermarkingPolicy2) {
        if (watermarkingPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = watermarkingPolicy;
        if (watermarkingPolicy2 != null) {
            this.previousValue = watermarkingPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        WatermarkingPolicyChangedDetails watermarkingPolicyChangedDetails;
        WatermarkingPolicy watermarkingPolicy;
        WatermarkingPolicy watermarkingPolicy2;
        WatermarkingPolicy watermarkingPolicy3;
        WatermarkingPolicy watermarkingPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((watermarkingPolicy = this.newValue) == (watermarkingPolicy2 = (watermarkingPolicyChangedDetails = (WatermarkingPolicyChangedDetails) obj).newValue) || watermarkingPolicy.equals(watermarkingPolicy2)) && ((watermarkingPolicy3 = this.previousValue) == (watermarkingPolicy4 = watermarkingPolicyChangedDetails.previousValue) || watermarkingPolicy3.equals(watermarkingPolicy4));
        }
        return true;
    }

    public WatermarkingPolicy getNewValue() {
        return this.newValue;
    }

    public WatermarkingPolicy getPreviousValue() {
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
