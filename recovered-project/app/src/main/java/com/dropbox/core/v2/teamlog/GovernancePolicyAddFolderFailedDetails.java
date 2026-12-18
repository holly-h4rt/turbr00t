package com.dropbox.core.v2.teamlog;

import acr.browser.lightning.view.BookmarksWriter;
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
public class GovernancePolicyAddFolderFailedDetails {
    protected final String folder;
    protected final String governancePolicyId;
    protected final String name;
    protected final PolicyType policyType;
    protected final String reason;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final String folder;
        protected final String governancePolicyId;
        protected final String name;
        protected PolicyType policyType;
        protected String reason;

        public Builder(String str, String str2, String str3) {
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
            if (str3 == null) {
                jk.m6316("Required value for 'folder' is null");
                throw null;
            }
            this.folder = str3;
            this.policyType = null;
            this.reason = null;
        }

        public GovernancePolicyAddFolderFailedDetails build() {
            return new GovernancePolicyAddFolderFailedDetails(this.governancePolicyId, this.name, this.folder, this.policyType, this.reason);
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
    public static class Serializer extends StructSerializer<GovernancePolicyAddFolderFailedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GovernancePolicyAddFolderFailedDetails deserialize(f61 f61Var, boolean z) {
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
                PolicyType policyType = null;
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("governance_policy_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if (BookmarksWriter.FOLDER.equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("policy_type".equals(mo4081)) {
                        policyType = (PolicyType) StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("reason".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"governance_policy_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (str4 != null) {
                        GovernancePolicyAddFolderFailedDetails governancePolicyAddFolderFailedDetails = new GovernancePolicyAddFolderFailedDetails(str2, str3, str4, policyType, str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(governancePolicyAddFolderFailedDetails, governancePolicyAddFolderFailedDetails.toStringMultiline());
                        return governancePolicyAddFolderFailedDetails;
                    }
                    m5288 = "Required field \"folder\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GovernancePolicyAddFolderFailedDetails governancePolicyAddFolderFailedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("governance_policy_id");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), governancePolicyAddFolderFailedDetails.governancePolicyId, w51Var, "name"), governancePolicyAddFolderFailedDetails.name, w51Var, BookmarksWriter.FOLDER).serialize((StoneSerializer) governancePolicyAddFolderFailedDetails.folder, w51Var);
            if (governancePolicyAddFolderFailedDetails.policyType != null) {
                w51Var.mo5803("policy_type");
                StoneSerializers.nullable(PolicyType.Serializer.INSTANCE).serialize((StoneSerializer) governancePolicyAddFolderFailedDetails.policyType, w51Var);
            }
            if (governancePolicyAddFolderFailedDetails.reason != null) {
                zw1.m10447("reason", w51Var).serialize((StoneSerializer) governancePolicyAddFolderFailedDetails.reason, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GovernancePolicyAddFolderFailedDetails(String str, String str2, String str3) {
        this(str, str2, str3, null, null);
    }

    public GovernancePolicyAddFolderFailedDetails(String str, String str2, String str3, PolicyType policyType, String str4) {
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
            jk.m6316("Required value for 'folder' is null");
            throw null;
        }
        this.folder = str3;
        this.reason = str4;
    }

    public static Builder newBuilder(String str, String str2, String str3) {
        return new Builder(str, str2, str3);
    }

    public boolean equals(Object obj) {
        GovernancePolicyAddFolderFailedDetails governancePolicyAddFolderFailedDetails;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        PolicyType policyType;
        PolicyType policyType2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.governancePolicyId) == (str2 = (governancePolicyAddFolderFailedDetails = (GovernancePolicyAddFolderFailedDetails) obj).governancePolicyId) || str.equals(str2)) && (((str3 = this.name) == (str4 = governancePolicyAddFolderFailedDetails.name) || str3.equals(str4)) && (((str5 = this.folder) == (str6 = governancePolicyAddFolderFailedDetails.folder) || str5.equals(str6)) && ((policyType = this.policyType) == (policyType2 = governancePolicyAddFolderFailedDetails.policyType) || (policyType != null && policyType.equals(policyType2))))))) {
            String str7 = this.reason;
            String str8 = governancePolicyAddFolderFailedDetails.reason;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public String getFolder() {
        return this.folder;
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
        return Arrays.hashCode(new Object[]{this.governancePolicyId, this.name, this.policyType, this.folder, this.reason});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
