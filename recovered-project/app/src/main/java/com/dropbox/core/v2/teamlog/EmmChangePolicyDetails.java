package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.EmmState;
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
public class EmmChangePolicyDetails {
    protected final EmmState newValue;
    protected final EmmState previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<EmmChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public EmmChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            EmmChangePolicyDetails emmChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                EmmState emmState = null;
                EmmState emmState2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        emmState = EmmState.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        emmState2 = (EmmState) StoneSerializers.nullable(EmmState.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (emmState != null) {
                    emmChangePolicyDetails = new EmmChangePolicyDetails(emmState, emmState2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(emmChangePolicyDetails, emmChangePolicyDetails.toStringMultiline());
                    return emmChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return emmChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(EmmChangePolicyDetails emmChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            EmmState.Serializer serializer = EmmState.Serializer.INSTANCE;
            serializer.serialize(emmChangePolicyDetails.newValue, w51Var);
            if (emmChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) emmChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public EmmChangePolicyDetails(EmmState emmState) {
        this(emmState, null);
    }

    public EmmChangePolicyDetails(EmmState emmState, EmmState emmState2) {
        if (emmState == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = emmState;
        this.previousValue = emmState2;
    }

    public boolean equals(Object obj) {
        EmmChangePolicyDetails emmChangePolicyDetails;
        EmmState emmState;
        EmmState emmState2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((emmState = this.newValue) == (emmState2 = (emmChangePolicyDetails = (EmmChangePolicyDetails) obj).newValue) || emmState.equals(emmState2))) {
            EmmState emmState3 = this.previousValue;
            EmmState emmState4 = emmChangePolicyDetails.previousValue;
            if (emmState3 == emmState4) {
                return true;
            }
            if (emmState3 != null && emmState3.equals(emmState4)) {
                return true;
            }
        }
        return false;
    }

    public EmmState getNewValue() {
        return this.newValue;
    }

    public EmmState getPreviousValue() {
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
