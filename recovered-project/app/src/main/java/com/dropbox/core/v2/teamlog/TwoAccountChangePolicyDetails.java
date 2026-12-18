package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TwoAccountPolicy;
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
public class TwoAccountChangePolicyDetails {
    protected final TwoAccountPolicy newValue;
    protected final TwoAccountPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TwoAccountChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TwoAccountChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TwoAccountChangePolicyDetails twoAccountChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TwoAccountPolicy twoAccountPolicy = null;
                TwoAccountPolicy twoAccountPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        twoAccountPolicy = TwoAccountPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        twoAccountPolicy2 = (TwoAccountPolicy) StoneSerializers.nullable(TwoAccountPolicy.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (twoAccountPolicy != null) {
                    twoAccountChangePolicyDetails = new TwoAccountChangePolicyDetails(twoAccountPolicy, twoAccountPolicy2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(twoAccountChangePolicyDetails, twoAccountChangePolicyDetails.toStringMultiline());
                    return twoAccountChangePolicyDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return twoAccountChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TwoAccountChangePolicyDetails twoAccountChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            TwoAccountPolicy.Serializer serializer = TwoAccountPolicy.Serializer.INSTANCE;
            serializer.serialize(twoAccountChangePolicyDetails.newValue, w51Var);
            if (twoAccountChangePolicyDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) twoAccountChangePolicyDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TwoAccountChangePolicyDetails(TwoAccountPolicy twoAccountPolicy) {
        this(twoAccountPolicy, null);
    }

    public TwoAccountChangePolicyDetails(TwoAccountPolicy twoAccountPolicy, TwoAccountPolicy twoAccountPolicy2) {
        if (twoAccountPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = twoAccountPolicy;
        this.previousValue = twoAccountPolicy2;
    }

    public boolean equals(Object obj) {
        TwoAccountChangePolicyDetails twoAccountChangePolicyDetails;
        TwoAccountPolicy twoAccountPolicy;
        TwoAccountPolicy twoAccountPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((twoAccountPolicy = this.newValue) == (twoAccountPolicy2 = (twoAccountChangePolicyDetails = (TwoAccountChangePolicyDetails) obj).newValue) || twoAccountPolicy.equals(twoAccountPolicy2))) {
            TwoAccountPolicy twoAccountPolicy3 = this.previousValue;
            TwoAccountPolicy twoAccountPolicy4 = twoAccountChangePolicyDetails.previousValue;
            if (twoAccountPolicy3 == twoAccountPolicy4) {
                return true;
            }
            if (twoAccountPolicy3 != null && twoAccountPolicy3.equals(twoAccountPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public TwoAccountPolicy getNewValue() {
        return this.newValue;
    }

    public TwoAccountPolicy getPreviousValue() {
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
