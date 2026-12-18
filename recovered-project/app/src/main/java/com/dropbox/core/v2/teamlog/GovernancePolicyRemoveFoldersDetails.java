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
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GovernancePolicyRemoveFoldersDetails {
    protected final List<String> folders;
    protected final String governancePolicyId;
    protected final String name;
    protected final PolicyType policyType;
    protected final String reason;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected List<String> folders;
        protected final String governancePolicyId;
        protected final String name;
        protected PolicyType policyType;
        protected String reason;

        public Builder(String str, String str2) {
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
            this.policyType = null;
            this.folders = null;
            this.reason = null;
        }

        public GovernancePolicyRemoveFoldersDetails build() {
            return new GovernancePolicyRemoveFoldersDetails(this.governancePolicyId, this.name, this.policyType, this.folders, this.reason);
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

        public Builder withReason(String str) {
            this.reason = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GovernancePolicyRemoveFoldersDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GovernancePolicyRemoveFoldersDetails deserialize(f61 f61Var, boolean z) {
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
                PolicyType policyType = null;
                List list = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("governance_policy_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("policy_type".equals(mo4081)) {
                        policyType = (PolicyType) StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("folders".equals(mo4081)) {
                        list = (List) zw1.m10452(f61Var);
                    } else if ("reason".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"governance_policy_id\" missing.";
                } else {
                    if (str3 != null) {
                        GovernancePolicyRemoveFoldersDetails governancePolicyRemoveFoldersDetails = new GovernancePolicyRemoveFoldersDetails(str2, str3, policyType, list, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(governancePolicyRemoveFoldersDetails, governancePolicyRemoveFoldersDetails.toStringMultiline());
                        return governancePolicyRemoveFoldersDetails;
                    }
                    m5288 = "Required field \"name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GovernancePolicyRemoveFoldersDetails governancePolicyRemoveFoldersDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("governance_policy_id");
            zw1.m10459(StoneSerializers.string(), governancePolicyRemoveFoldersDetails.governancePolicyId, w51Var, "name").serialize((StoneSerializer) governancePolicyRemoveFoldersDetails.name, w51Var);
            if (governancePolicyRemoveFoldersDetails.policyType != null) {
                w51Var.mo5803("policy_type");
                StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).serialize((StoneSerializer) governancePolicyRemoveFoldersDetails.policyType, w51Var);
            }
            if (governancePolicyRemoveFoldersDetails.folders != null) {
                zw1.m10454("folders", w51Var).serialize((StoneSerializer) governancePolicyRemoveFoldersDetails.folders, w51Var);
            }
            if (governancePolicyRemoveFoldersDetails.reason != null) {
                zw1.m10447("reason", w51Var).serialize((StoneSerializer) governancePolicyRemoveFoldersDetails.reason, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GovernancePolicyRemoveFoldersDetails(String str, String str2) {
        this(str, str2, null, null, null);
    }

    public GovernancePolicyRemoveFoldersDetails(String str, String str2, PolicyType policyType, List<String> list, String str3) {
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
        this.reason = str3;
    }

    public static Builder newBuilder(String str, String str2) {
        return new Builder(str, str2);
    }

    public boolean equals(Object obj) {
        GovernancePolicyRemoveFoldersDetails governancePolicyRemoveFoldersDetails;
        String str;
        String str2;
        String str3;
        String str4;
        PolicyType policyType;
        PolicyType policyType2;
        List<String> list;
        List<String> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.governancePolicyId) == (str2 = (governancePolicyRemoveFoldersDetails = (GovernancePolicyRemoveFoldersDetails) obj).governancePolicyId) || str.equals(str2)) && (((str3 = this.name) == (str4 = governancePolicyRemoveFoldersDetails.name) || str3.equals(str4)) && (((policyType = this.policyType) == (policyType2 = governancePolicyRemoveFoldersDetails.policyType) || (policyType != null && policyType.equals(policyType2))) && ((list = this.folders) == (list2 = governancePolicyRemoveFoldersDetails.folders) || (list != null && list.equals(list2))))))) {
            String str5 = this.reason;
            String str6 = governancePolicyRemoveFoldersDetails.reason;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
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

    public String getReason() {
        return this.reason;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.governancePolicyId, this.name, this.policyType, this.folders, this.reason});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
