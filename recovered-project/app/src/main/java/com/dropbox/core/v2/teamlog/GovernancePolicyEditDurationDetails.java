package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DurationLogInfo;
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
public class GovernancePolicyEditDurationDetails {
    protected final String governancePolicyId;
    protected final String name;
    protected final DurationLogInfo newValue;
    protected final PolicyType policyType;
    protected final DurationLogInfo previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GovernancePolicyEditDurationDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GovernancePolicyEditDurationDetails deserialize(f61 f61Var, boolean z) {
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
                DurationLogInfo durationLogInfo = null;
                DurationLogInfo durationLogInfo2 = null;
                PolicyType policyType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("governance_policy_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        durationLogInfo = DurationLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        durationLogInfo2 = DurationLogInfo.Serializer.INSTANCE.deserialize(f61Var);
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
                } else if (durationLogInfo == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (durationLogInfo2 != null) {
                        GovernancePolicyEditDurationDetails governancePolicyEditDurationDetails = new GovernancePolicyEditDurationDetails(str2, str3, durationLogInfo, durationLogInfo2, policyType);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(governancePolicyEditDurationDetails, governancePolicyEditDurationDetails.toStringMultiline());
                        return governancePolicyEditDurationDetails;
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
        public void serialize(GovernancePolicyEditDurationDetails governancePolicyEditDurationDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("governance_policy_id");
            zw1.m10459(StoneSerializers.string(), governancePolicyEditDurationDetails.governancePolicyId, w51Var, "name").serialize((StoneSerializer) governancePolicyEditDurationDetails.name, w51Var);
            w51Var.mo5803("previous_value");
            DurationLogInfo.Serializer serializer = DurationLogInfo.Serializer.INSTANCE;
            serializer.serialize((DurationLogInfo.Serializer) governancePolicyEditDurationDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize((DurationLogInfo.Serializer) governancePolicyEditDurationDetails.newValue, w51Var);
            if (governancePolicyEditDurationDetails.policyType != null) {
                w51Var.mo5803("policy_type");
                StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).serialize((StoneSerializer) governancePolicyEditDurationDetails.policyType, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GovernancePolicyEditDurationDetails(String str, String str2, DurationLogInfo durationLogInfo, DurationLogInfo durationLogInfo2) {
        this(str, str2, durationLogInfo, durationLogInfo2, null);
    }

    public GovernancePolicyEditDurationDetails(String str, String str2, DurationLogInfo durationLogInfo, DurationLogInfo durationLogInfo2, PolicyType policyType) {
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
        if (durationLogInfo == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = durationLogInfo;
        if (durationLogInfo2 != null) {
            this.newValue = durationLogInfo2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GovernancePolicyEditDurationDetails governancePolicyEditDurationDetails;
        String str;
        String str2;
        String str3;
        String str4;
        DurationLogInfo durationLogInfo;
        DurationLogInfo durationLogInfo2;
        DurationLogInfo durationLogInfo3;
        DurationLogInfo durationLogInfo4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.governancePolicyId) == (str2 = (governancePolicyEditDurationDetails = (GovernancePolicyEditDurationDetails) obj).governancePolicyId) || str.equals(str2)) && (((str3 = this.name) == (str4 = governancePolicyEditDurationDetails.name) || str3.equals(str4)) && (((durationLogInfo = this.previousValue) == (durationLogInfo2 = governancePolicyEditDurationDetails.previousValue) || durationLogInfo.equals(durationLogInfo2)) && ((durationLogInfo3 = this.newValue) == (durationLogInfo4 = governancePolicyEditDurationDetails.newValue) || durationLogInfo3.equals(durationLogInfo4)))))) {
            PolicyType policyType = this.policyType;
            PolicyType policyType2 = governancePolicyEditDurationDetails.policyType;
            if (policyType == policyType2) {
                return true;
            }
            if (policyType != null && policyType.equals(policyType2)) {
                return true;
            }
        }
        return false;
    }

    public String getGovernancePolicyId() {
        return this.governancePolicyId;
    }

    public String getName() {
        return this.name;
    }

    public DurationLogInfo getNewValue() {
        return this.newValue;
    }

    public PolicyType getPolicyType() {
        return this.policyType;
    }

    public DurationLogInfo getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.governancePolicyId, this.name, this.policyType, this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
