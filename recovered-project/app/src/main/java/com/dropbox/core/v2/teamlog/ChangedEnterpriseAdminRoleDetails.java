package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FedAdminRole;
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
public class ChangedEnterpriseAdminRoleDetails {
    protected final FedAdminRole newValue;
    protected final FedAdminRole previousValue;
    protected final String teamName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<ChangedEnterpriseAdminRoleDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ChangedEnterpriseAdminRoleDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ChangedEnterpriseAdminRoleDetails changedEnterpriseAdminRoleDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FedAdminRole fedAdminRole = null;
                FedAdminRole fedAdminRole2 = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        fedAdminRole = FedAdminRole.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        fedAdminRole2 = FedAdminRole.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("team_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fedAdminRole == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else if (fedAdminRole2 == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (str2 != null) {
                        changedEnterpriseAdminRoleDetails = new ChangedEnterpriseAdminRoleDetails(fedAdminRole, fedAdminRole2, str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(changedEnterpriseAdminRoleDetails, changedEnterpriseAdminRoleDetails.toStringMultiline());
                        return changedEnterpriseAdminRoleDetails;
                    }
                    m5288 = "Required field \"team_name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return changedEnterpriseAdminRoleDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ChangedEnterpriseAdminRoleDetails changedEnterpriseAdminRoleDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            FedAdminRole.Serializer serializer = FedAdminRole.Serializer.INSTANCE;
            serializer.serialize(changedEnterpriseAdminRoleDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(changedEnterpriseAdminRoleDetails.newValue, w51Var);
            w51Var.mo5803("team_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) changedEnterpriseAdminRoleDetails.teamName, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ChangedEnterpriseAdminRoleDetails(FedAdminRole fedAdminRole, FedAdminRole fedAdminRole2, String str) {
        if (fedAdminRole == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = fedAdminRole;
        if (fedAdminRole2 == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = fedAdminRole2;
        if (str != null) {
            this.teamName = str;
        } else {
            jk.m6316("Required value for 'teamName' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ChangedEnterpriseAdminRoleDetails changedEnterpriseAdminRoleDetails;
        FedAdminRole fedAdminRole;
        FedAdminRole fedAdminRole2;
        FedAdminRole fedAdminRole3;
        FedAdminRole fedAdminRole4;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fedAdminRole = this.previousValue) == (fedAdminRole2 = (changedEnterpriseAdminRoleDetails = (ChangedEnterpriseAdminRoleDetails) obj).previousValue) || fedAdminRole.equals(fedAdminRole2)) && (((fedAdminRole3 = this.newValue) == (fedAdminRole4 = changedEnterpriseAdminRoleDetails.newValue) || fedAdminRole3.equals(fedAdminRole4)) && ((str = this.teamName) == (str2 = changedEnterpriseAdminRoleDetails.teamName) || str.equals(str2)));
        }
        return true;
    }

    public FedAdminRole getNewValue() {
        return this.newValue;
    }

    public FedAdminRole getPreviousValue() {
        return this.previousValue;
    }

    public String getTeamName() {
        return this.teamName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue, this.newValue, this.teamName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
