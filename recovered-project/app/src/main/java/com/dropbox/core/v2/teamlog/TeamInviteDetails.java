package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.InviteMethod;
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
public class TeamInviteDetails {
    protected final Boolean additionalLicensePurchase;
    protected final InviteMethod inviteMethod;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamInviteDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamInviteDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamInviteDetails teamInviteDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                InviteMethod inviteMethod = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("invite_method".equals(mo4081)) {
                        inviteMethod = InviteMethod.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("additional_license_purchase".equals(mo4081)) {
                        bool = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (inviteMethod != null) {
                    teamInviteDetails = new TeamInviteDetails(inviteMethod, bool);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamInviteDetails, teamInviteDetails.toStringMultiline());
                    return teamInviteDetails;
                }
                m5288 = "Required field \"invite_method\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamInviteDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamInviteDetails teamInviteDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("invite_method");
            InviteMethod.Serializer.INSTANCE.serialize(teamInviteDetails.inviteMethod, w51Var);
            if (teamInviteDetails.additionalLicensePurchase != null) {
                zw1.m10453("additional_license_purchase", w51Var).serialize((StoneSerializer) teamInviteDetails.additionalLicensePurchase, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamInviteDetails(InviteMethod inviteMethod) {
        this(inviteMethod, null);
    }

    public TeamInviteDetails(InviteMethod inviteMethod, Boolean bool) {
        if (inviteMethod == null) {
            jk.m6316("Required value for 'inviteMethod' is null");
            throw null;
        }
        this.inviteMethod = inviteMethod;
        this.additionalLicensePurchase = bool;
    }

    public boolean equals(Object obj) {
        TeamInviteDetails teamInviteDetails;
        InviteMethod inviteMethod;
        InviteMethod inviteMethod2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((inviteMethod = this.inviteMethod) == (inviteMethod2 = (teamInviteDetails = (TeamInviteDetails) obj).inviteMethod) || inviteMethod.equals(inviteMethod2))) {
            Boolean bool = this.additionalLicensePurchase;
            Boolean bool2 = teamInviteDetails.additionalLicensePurchase;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public Boolean getAdditionalLicensePurchase() {
        return this.additionalLicensePurchase;
    }

    public InviteMethod getInviteMethod() {
        return this.inviteMethod;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.inviteMethod, this.additionalLicensePurchase});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
