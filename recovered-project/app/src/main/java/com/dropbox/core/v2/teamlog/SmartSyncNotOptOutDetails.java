package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SmartSyncOptOutPolicy;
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
public class SmartSyncNotOptOutDetails {
    protected final SmartSyncOptOutPolicy newValue;
    protected final SmartSyncOptOutPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SmartSyncNotOptOutDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SmartSyncNotOptOutDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SmartSyncNotOptOutDetails smartSyncNotOptOutDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SmartSyncOptOutPolicy smartSyncOptOutPolicy = null;
                SmartSyncOptOutPolicy smartSyncOptOutPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        smartSyncOptOutPolicy = SmartSyncOptOutPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        smartSyncOptOutPolicy2 = SmartSyncOptOutPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (smartSyncOptOutPolicy == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (smartSyncOptOutPolicy2 != null) {
                        smartSyncNotOptOutDetails = new SmartSyncNotOptOutDetails(smartSyncOptOutPolicy, smartSyncOptOutPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(smartSyncNotOptOutDetails, smartSyncNotOptOutDetails.toStringMultiline());
                        return smartSyncNotOptOutDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return smartSyncNotOptOutDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SmartSyncNotOptOutDetails smartSyncNotOptOutDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            SmartSyncOptOutPolicy.Serializer serializer = SmartSyncOptOutPolicy.Serializer.INSTANCE;
            serializer.serialize(smartSyncNotOptOutDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(smartSyncNotOptOutDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SmartSyncNotOptOutDetails(SmartSyncOptOutPolicy smartSyncOptOutPolicy, SmartSyncOptOutPolicy smartSyncOptOutPolicy2) {
        if (smartSyncOptOutPolicy == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = smartSyncOptOutPolicy;
        if (smartSyncOptOutPolicy2 != null) {
            this.newValue = smartSyncOptOutPolicy2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SmartSyncNotOptOutDetails smartSyncNotOptOutDetails;
        SmartSyncOptOutPolicy smartSyncOptOutPolicy;
        SmartSyncOptOutPolicy smartSyncOptOutPolicy2;
        SmartSyncOptOutPolicy smartSyncOptOutPolicy3;
        SmartSyncOptOutPolicy smartSyncOptOutPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((smartSyncOptOutPolicy = this.previousValue) == (smartSyncOptOutPolicy2 = (smartSyncNotOptOutDetails = (SmartSyncNotOptOutDetails) obj).previousValue) || smartSyncOptOutPolicy.equals(smartSyncOptOutPolicy2)) && ((smartSyncOptOutPolicy3 = this.newValue) == (smartSyncOptOutPolicy4 = smartSyncNotOptOutDetails.newValue) || smartSyncOptOutPolicy3.equals(smartSyncOptOutPolicy4));
        }
        return true;
    }

    public SmartSyncOptOutPolicy getNewValue() {
        return this.newValue;
    }

    public SmartSyncOptOutPolicy getPreviousValue() {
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
