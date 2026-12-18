package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DispositionActionType;
import com.dropbox.core.v2.teamlog.PolicyType;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GovernancePolicyContentDisposedDetails {
    protected final DispositionActionType dispositionType;
    protected final String governancePolicyId;
    protected final String name;
    protected final PolicyType policyType;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GovernancePolicyContentDisposedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GovernancePolicyContentDisposedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GovernancePolicyContentDisposedDetails governancePolicyContentDisposedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                DispositionActionType dispositionActionType = null;
                PolicyType policyType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("governance_policy_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("disposition_type".equals(mo4081)) {
                        dispositionActionType = DispositionActionType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("policy_type".equals(mo4081)) {
                        policyType = (PolicyType) StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"governance_policy_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (dispositionActionType != null) {
                        governancePolicyContentDisposedDetails = new GovernancePolicyContentDisposedDetails(str2, str3, dispositionActionType, policyType);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(governancePolicyContentDisposedDetails, governancePolicyContentDisposedDetails.toStringMultiline());
                        return governancePolicyContentDisposedDetails;
                    }
                    m5288 = "Required field \"disposition_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return governancePolicyContentDisposedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GovernancePolicyContentDisposedDetails governancePolicyContentDisposedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("governance_policy_id");
            zw1.m10459(StoneSerializers.string(), governancePolicyContentDisposedDetails.governancePolicyId, w51Var, "name").serialize((StoneSerializer) governancePolicyContentDisposedDetails.name, w51Var);
            w51Var.mo5803("disposition_type");
            DispositionActionType.Serializer.INSTANCE.serialize(governancePolicyContentDisposedDetails.dispositionType, w51Var);
            if (governancePolicyContentDisposedDetails.policyType != null) {
                w51Var.mo5803("policy_type");
                StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).serialize((StoneSerializer) governancePolicyContentDisposedDetails.policyType, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GovernancePolicyContentDisposedDetails(String str, String str2, DispositionActionType dispositionActionType) {
        this(str, str2, dispositionActionType, null);
    }

    public GovernancePolicyContentDisposedDetails(String str, String str2, DispositionActionType dispositionActionType, PolicyType policyType) {
        if (str == null) {
            jk.m6316("Required value for 'governancePolicyId' is null");
            throw null;
        }
        this.governancePolicyId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str2;
        this.policyType = policyType;
        if (dispositionActionType != null) {
            this.dispositionType = dispositionActionType;
        } else {
            jk.m6316("Required value for 'dispositionType' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GovernancePolicyContentDisposedDetails governancePolicyContentDisposedDetails;
        String str;
        String str2;
        String str3;
        String str4;
        DispositionActionType dispositionActionType;
        DispositionActionType dispositionActionType2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.governancePolicyId) == (str2 = (governancePolicyContentDisposedDetails = (GovernancePolicyContentDisposedDetails) obj).governancePolicyId) || str.equals(str2)) && (((str3 = this.name) == (str4 = governancePolicyContentDisposedDetails.name) || str3.equals(str4)) && ((dispositionActionType = this.dispositionType) == (dispositionActionType2 = governancePolicyContentDisposedDetails.dispositionType) || dispositionActionType.equals(dispositionActionType2))))) {
            PolicyType policyType = this.policyType;
            PolicyType policyType2 = governancePolicyContentDisposedDetails.policyType;
            if (policyType == policyType2) {
                return true;
            }
            if (policyType != null && policyType.equals(policyType2)) {
                return true;
            }
        }
        return false;
    }

    public DispositionActionType getDispositionType() {
        return this.dispositionType;
    }

    public String getGovernancePolicyId() {
        return this.governancePolicyId;
    }

    public String getName() {
        return this.name;
    }

    public PolicyType getPolicyType() {
        return this.policyType;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.governancePolicyId, this.name, this.policyType, this.dispositionType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
