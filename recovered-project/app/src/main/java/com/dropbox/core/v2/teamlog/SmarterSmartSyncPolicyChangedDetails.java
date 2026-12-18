package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.SmarterSmartSyncPolicyState;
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
public class SmarterSmartSyncPolicyChangedDetails {
    protected final SmarterSmartSyncPolicyState newValue;
    protected final SmarterSmartSyncPolicyState previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SmarterSmartSyncPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SmarterSmartSyncPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SmarterSmartSyncPolicyChangedDetails smarterSmartSyncPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SmarterSmartSyncPolicyState smarterSmartSyncPolicyState = null;
                SmarterSmartSyncPolicyState smarterSmartSyncPolicyState2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        smarterSmartSyncPolicyState = SmarterSmartSyncPolicyState.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        smarterSmartSyncPolicyState2 = SmarterSmartSyncPolicyState.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (smarterSmartSyncPolicyState == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (smarterSmartSyncPolicyState2 != null) {
                        smarterSmartSyncPolicyChangedDetails = new SmarterSmartSyncPolicyChangedDetails(smarterSmartSyncPolicyState, smarterSmartSyncPolicyState2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(smarterSmartSyncPolicyChangedDetails, smarterSmartSyncPolicyChangedDetails.toStringMultiline());
                        return smarterSmartSyncPolicyChangedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return smarterSmartSyncPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SmarterSmartSyncPolicyChangedDetails smarterSmartSyncPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            SmarterSmartSyncPolicyState.Serializer serializer = SmarterSmartSyncPolicyState.Serializer.INSTANCE;
            serializer.serialize(smarterSmartSyncPolicyChangedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(smarterSmartSyncPolicyChangedDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SmarterSmartSyncPolicyChangedDetails(SmarterSmartSyncPolicyState smarterSmartSyncPolicyState, SmarterSmartSyncPolicyState smarterSmartSyncPolicyState2) {
        if (smarterSmartSyncPolicyState == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = smarterSmartSyncPolicyState;
        if (smarterSmartSyncPolicyState2 != null) {
            this.newValue = smarterSmartSyncPolicyState2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SmarterSmartSyncPolicyChangedDetails smarterSmartSyncPolicyChangedDetails;
        SmarterSmartSyncPolicyState smarterSmartSyncPolicyState;
        SmarterSmartSyncPolicyState smarterSmartSyncPolicyState2;
        SmarterSmartSyncPolicyState smarterSmartSyncPolicyState3;
        SmarterSmartSyncPolicyState smarterSmartSyncPolicyState4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((smarterSmartSyncPolicyState = this.previousValue) == (smarterSmartSyncPolicyState2 = (smarterSmartSyncPolicyChangedDetails = (SmarterSmartSyncPolicyChangedDetails) obj).previousValue) || smarterSmartSyncPolicyState.equals(smarterSmartSyncPolicyState2)) && ((smarterSmartSyncPolicyState3 = this.newValue) == (smarterSmartSyncPolicyState4 = smarterSmartSyncPolicyChangedDetails.newValue) || smarterSmartSyncPolicyState3.equals(smarterSmartSyncPolicyState4));
        }
        return true;
    }

    public SmarterSmartSyncPolicyState getNewValue() {
        return this.newValue;
    }

    public SmarterSmartSyncPolicyState getPreviousValue() {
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
