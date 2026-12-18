package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.ResellerSupportPolicy;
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
public class ResellerSupportChangePolicyDetails {
    protected final ResellerSupportPolicy newValue;
    protected final ResellerSupportPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ResellerSupportChangePolicyDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ResellerSupportChangePolicyDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ResellerSupportChangePolicyDetails resellerSupportChangePolicyDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ResellerSupportPolicy resellerSupportPolicy = null;
                ResellerSupportPolicy resellerSupportPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        resellerSupportPolicy = ResellerSupportPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        resellerSupportPolicy2 = ResellerSupportPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (resellerSupportPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (resellerSupportPolicy2 != null) {
                        resellerSupportChangePolicyDetails = new ResellerSupportChangePolicyDetails(resellerSupportPolicy, resellerSupportPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(resellerSupportChangePolicyDetails, resellerSupportChangePolicyDetails.toStringMultiline());
                        return resellerSupportChangePolicyDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return resellerSupportChangePolicyDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ResellerSupportChangePolicyDetails resellerSupportChangePolicyDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            ResellerSupportPolicy.Serializer serializer = ResellerSupportPolicy.Serializer.INSTANCE;
            serializer.serialize(resellerSupportChangePolicyDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(resellerSupportChangePolicyDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ResellerSupportChangePolicyDetails(ResellerSupportPolicy resellerSupportPolicy, ResellerSupportPolicy resellerSupportPolicy2) {
        if (resellerSupportPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = resellerSupportPolicy;
        if (resellerSupportPolicy2 != null) {
            this.previousValue = resellerSupportPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ResellerSupportChangePolicyDetails resellerSupportChangePolicyDetails;
        ResellerSupportPolicy resellerSupportPolicy;
        ResellerSupportPolicy resellerSupportPolicy2;
        ResellerSupportPolicy resellerSupportPolicy3;
        ResellerSupportPolicy resellerSupportPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((resellerSupportPolicy = this.newValue) == (resellerSupportPolicy2 = (resellerSupportChangePolicyDetails = (ResellerSupportChangePolicyDetails) obj).newValue) || resellerSupportPolicy.equals(resellerSupportPolicy2)) && ((resellerSupportPolicy3 = this.previousValue) == (resellerSupportPolicy4 = resellerSupportChangePolicyDetails.previousValue) || resellerSupportPolicy3.equals(resellerSupportPolicy4));
        }
        return true;
    }

    public ResellerSupportPolicy getNewValue() {
        return this.newValue;
    }

    public ResellerSupportPolicy getPreviousValue() {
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
