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
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GovernancePolicyCreateDetails {
    protected final DurationLogInfo duration;
    protected final List<String> folders;
    protected final String governancePolicyId;
    protected final String name;
    protected final PolicyType policyType;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final DurationLogInfo duration;
        protected List<String> folders;
        protected final String governancePolicyId;
        protected final String name;
        protected PolicyType policyType;

        public Builder(String str, String str2, DurationLogInfo durationLogInfo) {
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
            if (durationLogInfo == null) {
                jk.m6316("Required value for 'duration' is null");
                throw null;
            }
            this.duration = durationLogInfo;
            this.policyType = null;
            this.folders = null;
        }

        public GovernancePolicyCreateDetails build() {
            return new GovernancePolicyCreateDetails(this.governancePolicyId, this.name, this.duration, this.policyType, this.folders);
        }

        public Builder withFolders(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'folders' is null");
                        return null;
                    }
                }
            }
            this.folders = list;
            return this;
        }

        public Builder withPolicyType(PolicyType policyType) {
            this.policyType = policyType;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GovernancePolicyCreateDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GovernancePolicyCreateDetails deserialize(f61 f61Var, boolean z) {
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
                PolicyType policyType = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("governance_policy_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("duration".equals(mo4081)) {
                        durationLogInfo = DurationLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("policy_type".equals(mo4081)) {
                        policyType = (PolicyType) StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("folders".equals(mo4081)) {
                        list = (List) zw1.m10452(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"governance_policy_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (durationLogInfo != null) {
                        GovernancePolicyCreateDetails governancePolicyCreateDetails = new GovernancePolicyCreateDetails(str2, str3, durationLogInfo, policyType, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(governancePolicyCreateDetails, governancePolicyCreateDetails.toStringMultiline());
                        return governancePolicyCreateDetails;
                    }
                    m5288 = "Required field \"duration\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GovernancePolicyCreateDetails governancePolicyCreateDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("governance_policy_id");
            zw1.m10459(StoneSerializers.string(), governancePolicyCreateDetails.governancePolicyId, w51Var, "name").serialize((StoneSerializer) governancePolicyCreateDetails.name, w51Var);
            w51Var.mo5803("duration");
            DurationLogInfo.Serializer.INSTANCE.serialize((DurationLogInfo.Serializer) governancePolicyCreateDetails.duration, w51Var);
            if (governancePolicyCreateDetails.policyType != null) {
                w51Var.mo5803("policy_type");
                StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).serialize((StoneSerializer) governancePolicyCreateDetails.policyType, w51Var);
            }
            if (governancePolicyCreateDetails.folders != null) {
                zw1.m10454("folders", w51Var).serialize((StoneSerializer) governancePolicyCreateDetails.folders, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GovernancePolicyCreateDetails(String str, String str2, DurationLogInfo durationLogInfo) {
        this(str, str2, durationLogInfo, null, null);
    }

    public GovernancePolicyCreateDetails(String str, String str2, DurationLogInfo durationLogInfo, PolicyType policyType, List<String> list) {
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
            jk.m6316("Required value for 'duration' is null");
            throw null;
        }
        this.duration = durationLogInfo;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'folders' is null");
                    throw null;
                }
            }
        }
        this.folders = list;
    }

    public static Builder newBuilder(String str, String str2, DurationLogInfo durationLogInfo) {
        return new Builder(str, str2, durationLogInfo);
    }

    public boolean equals(Object obj) {
        GovernancePolicyCreateDetails governancePolicyCreateDetails;
        String str;
        String str2;
        String str3;
        String str4;
        DurationLogInfo durationLogInfo;
        DurationLogInfo durationLogInfo2;
        PolicyType policyType;
        PolicyType policyType2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.governancePolicyId) == (str2 = (governancePolicyCreateDetails = (GovernancePolicyCreateDetails) obj).governancePolicyId) || str.equals(str2)) && (((str3 = this.name) == (str4 = governancePolicyCreateDetails.name) || str3.equals(str4)) && (((durationLogInfo = this.duration) == (durationLogInfo2 = governancePolicyCreateDetails.duration) || durationLogInfo.equals(durationLogInfo2)) && ((policyType = this.policyType) == (policyType2 = governancePolicyCreateDetails.policyType) || (policyType != null && policyType.equals(policyType2))))))) {
            List<String> list = this.folders;
            List<String> list2 = governancePolicyCreateDetails.folders;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public DurationLogInfo getDuration() {
        return this.duration;
    }

    public List<String> getFolders() {
        return this.folders;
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
        return Arrays.hashCode(new Object[]{this.governancePolicyId, this.name, this.policyType, this.duration, this.folders});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
