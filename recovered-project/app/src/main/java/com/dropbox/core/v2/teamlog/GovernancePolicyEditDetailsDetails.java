package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
public class GovernancePolicyEditDetailsDetails {
    protected final String attribute;
    protected final String governancePolicyId;
    protected final String name;
    protected final String newValue;
    protected final PolicyType policyType;
    protected final String previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GovernancePolicyEditDetailsDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GovernancePolicyEditDetailsDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                PolicyType policyType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("governance_policy_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("attribute".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        str5 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        str6 = StoneSerializers.string().deserialize(f61Var);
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
                } else if (str4 == null) {
                    m5288 = "Required field \"attribute\" missing.";
                } else if (str5 == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (str6 != null) {
                        GovernancePolicyEditDetailsDetails governancePolicyEditDetailsDetails = new GovernancePolicyEditDetailsDetails(str2, str3, str4, str5, str6, policyType);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(governancePolicyEditDetailsDetails, governancePolicyEditDetailsDetails.toStringMultiline());
                        return governancePolicyEditDetailsDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GovernancePolicyEditDetailsDetails governancePolicyEditDetailsDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("governance_policy_id");
            zw1.m10459(zw1.m10459(zw1.m10459(zw1.m10459(StoneSerializers.string(), governancePolicyEditDetailsDetails.governancePolicyId, w51Var, "name"), governancePolicyEditDetailsDetails.name, w51Var, "attribute"), governancePolicyEditDetailsDetails.attribute, w51Var, "previous_value"), governancePolicyEditDetailsDetails.previousValue, w51Var, "new_value").serialize((StoneSerializer) governancePolicyEditDetailsDetails.newValue, w51Var);
            if (governancePolicyEditDetailsDetails.policyType != null) {
                w51Var.mo5803("policy_type");
                StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).serialize((StoneSerializer) governancePolicyEditDetailsDetails.policyType, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GovernancePolicyEditDetailsDetails(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, null);
    }

    public GovernancePolicyEditDetailsDetails(String str, String str2, String str3, String str4, String str5, PolicyType policyType) {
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
        if (str3 == null) {
            jk.m6316("Required value for 'attribute' is null");
            throw null;
        }
        this.attribute = str3;
        if (str4 == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = str4;
        if (str5 != null) {
            this.newValue = str5;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GovernancePolicyEditDetailsDetails governancePolicyEditDetailsDetails;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.governancePolicyId) == (str2 = (governancePolicyEditDetailsDetails = (GovernancePolicyEditDetailsDetails) obj).governancePolicyId) || str.equals(str2)) && (((str3 = this.name) == (str4 = governancePolicyEditDetailsDetails.name) || str3.equals(str4)) && (((str5 = this.attribute) == (str6 = governancePolicyEditDetailsDetails.attribute) || str5.equals(str6)) && (((str7 = this.previousValue) == (str8 = governancePolicyEditDetailsDetails.previousValue) || str7.equals(str8)) && ((str9 = this.newValue) == (str10 = governancePolicyEditDetailsDetails.newValue) || str9.equals(str10))))))) {
            PolicyType policyType = this.policyType;
            PolicyType policyType2 = governancePolicyEditDetailsDetails.policyType;
            if (policyType == policyType2) {
                return true;
            }
            if (policyType != null && policyType.equals(policyType2)) {
                return true;
            }
        }
        return false;
    }

    public String getAttribute() {
        return this.attribute;
    }

    public String getGovernancePolicyId() {
        return this.governancePolicyId;
    }

    public String getName() {
        return this.name;
    }

    public String getNewValue() {
        return this.newValue;
    }

    public PolicyType getPolicyType() {
        return this.policyType;
    }

    public String getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.governancePolicyId, this.name, this.policyType, this.attribute, this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
