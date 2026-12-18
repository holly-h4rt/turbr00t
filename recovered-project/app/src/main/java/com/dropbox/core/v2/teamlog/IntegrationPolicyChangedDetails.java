package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.IntegrationPolicy;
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
public class IntegrationPolicyChangedDetails {
    protected final String integrationName;
    protected final IntegrationPolicy newValue;
    protected final IntegrationPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<IntegrationPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public IntegrationPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            IntegrationPolicyChangedDetails integrationPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                IntegrationPolicy integrationPolicy = null;
                IntegrationPolicy integrationPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("integration_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        integrationPolicy = IntegrationPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        integrationPolicy2 = IntegrationPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"integration_name\" missing.";
                } else if (integrationPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (integrationPolicy2 != null) {
                        integrationPolicyChangedDetails = new IntegrationPolicyChangedDetails(str2, integrationPolicy, integrationPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(integrationPolicyChangedDetails, integrationPolicyChangedDetails.toStringMultiline());
                        return integrationPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return integrationPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(IntegrationPolicyChangedDetails integrationPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("integration_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) integrationPolicyChangedDetails.integrationName, w51Var);
            w51Var.mo5803("new_value");
            IntegrationPolicy.Serializer serializer = IntegrationPolicy.Serializer.INSTANCE;
            serializer.serialize(integrationPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(integrationPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public IntegrationPolicyChangedDetails(String str, IntegrationPolicy integrationPolicy, IntegrationPolicy integrationPolicy2) {
        if (str == null) {
            jk.m6316("Required value for 'integrationName' is null");
            throw null;
        }
        this.integrationName = str;
        if (integrationPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = integrationPolicy;
        if (integrationPolicy2 != null) {
            this.previousValue = integrationPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        IntegrationPolicyChangedDetails integrationPolicyChangedDetails;
        String str;
        String str2;
        IntegrationPolicy integrationPolicy;
        IntegrationPolicy integrationPolicy2;
        IntegrationPolicy integrationPolicy3;
        IntegrationPolicy integrationPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.integrationName) == (str2 = (integrationPolicyChangedDetails = (IntegrationPolicyChangedDetails) obj).integrationName) || str.equals(str2)) && (((integrationPolicy = this.newValue) == (integrationPolicy2 = integrationPolicyChangedDetails.newValue) || integrationPolicy.equals(integrationPolicy2)) && ((integrationPolicy3 = this.previousValue) == (integrationPolicy4 = integrationPolicyChangedDetails.previousValue) || integrationPolicy3.equals(integrationPolicy4)));
        }
        return true;
    }

    public String getIntegrationName() {
        return this.integrationName;
    }

    public IntegrationPolicy getNewValue() {
        return this.newValue;
    }

    public IntegrationPolicy getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.integrationName, this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
