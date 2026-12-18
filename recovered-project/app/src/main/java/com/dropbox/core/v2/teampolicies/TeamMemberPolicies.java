package com.dropbox.core.v2.teampolicies;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teampolicies.EmmState;
import com.dropbox.core.v2.teampolicies.OfficeAddInPolicy;
import com.dropbox.core.v2.teampolicies.SuggestMembersPolicy;
import com.dropbox.core.v2.teampolicies.TeamSharingPolicies;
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
public class TeamMemberPolicies {
    protected final EmmState emmState;
    protected final OfficeAddInPolicy officeAddin;
    protected final TeamSharingPolicies sharing;
    protected final SuggestMembersPolicy suggestMembersPolicy;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamMemberPolicies> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMemberPolicies deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMemberPolicies teamMemberPolicies = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamSharingPolicies teamSharingPolicies = null;
                EmmState emmState = null;
                OfficeAddInPolicy officeAddInPolicy = null;
                SuggestMembersPolicy suggestMembersPolicy = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("sharing".equals(mo4081)) {
                        teamSharingPolicies = TeamSharingPolicies.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("emm_state".equals(mo4081)) {
                        emmState = EmmState.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("office_addin".equals(mo4081)) {
                        officeAddInPolicy = OfficeAddInPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("suggest_members_policy".equals(mo4081)) {
                        suggestMembersPolicy = SuggestMembersPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamSharingPolicies == null) {
                    m5288 = "Required field \"sharing\" missing.";
                } else if (emmState == null) {
                    m5288 = "Required field \"emm_state\" missing.";
                } else if (officeAddInPolicy == null) {
                    m5288 = "Required field \"office_addin\" missing.";
                } else {
                    if (suggestMembersPolicy != null) {
                        teamMemberPolicies = new TeamMemberPolicies(teamSharingPolicies, emmState, officeAddInPolicy, suggestMembersPolicy);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamMemberPolicies, teamMemberPolicies.toStringMultiline());
                        return teamMemberPolicies;
                    }
                    m5288 = "Required field \"suggest_members_policy\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMemberPolicies;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMemberPolicies teamMemberPolicies, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("sharing");
            TeamSharingPolicies.Serializer.INSTANCE.serialize((TeamSharingPolicies.Serializer) teamMemberPolicies.sharing, w51Var);
            w51Var.mo5803("emm_state");
            EmmState.Serializer.INSTANCE.serialize(teamMemberPolicies.emmState, w51Var);
            w51Var.mo5803("office_addin");
            OfficeAddInPolicy.Serializer.INSTANCE.serialize(teamMemberPolicies.officeAddin, w51Var);
            w51Var.mo5803("suggest_members_policy");
            SuggestMembersPolicy.Serializer.INSTANCE.serialize(teamMemberPolicies.suggestMembersPolicy, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMemberPolicies(TeamSharingPolicies teamSharingPolicies, EmmState emmState, OfficeAddInPolicy officeAddInPolicy, SuggestMembersPolicy suggestMembersPolicy) {
        if (teamSharingPolicies == null) {
            jk.m6316("Required value for 'sharing' is null");
            throw null;
        }
        this.sharing = teamSharingPolicies;
        if (emmState == null) {
            jk.m6316("Required value for 'emmState' is null");
            throw null;
        }
        this.emmState = emmState;
        if (officeAddInPolicy == null) {
            jk.m6316("Required value for 'officeAddin' is null");
            throw null;
        }
        this.officeAddin = officeAddInPolicy;
        if (suggestMembersPolicy != null) {
            this.suggestMembersPolicy = suggestMembersPolicy;
        } else {
            jk.m6316("Required value for 'suggestMembersPolicy' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMemberPolicies teamMemberPolicies;
        TeamSharingPolicies teamSharingPolicies;
        TeamSharingPolicies teamSharingPolicies2;
        EmmState emmState;
        EmmState emmState2;
        OfficeAddInPolicy officeAddInPolicy;
        OfficeAddInPolicy officeAddInPolicy2;
        SuggestMembersPolicy suggestMembersPolicy;
        SuggestMembersPolicy suggestMembersPolicy2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamSharingPolicies = this.sharing) == (teamSharingPolicies2 = (teamMemberPolicies = (TeamMemberPolicies) obj).sharing) || teamSharingPolicies.equals(teamSharingPolicies2)) && (((emmState = this.emmState) == (emmState2 = teamMemberPolicies.emmState) || emmState.equals(emmState2)) && (((officeAddInPolicy = this.officeAddin) == (officeAddInPolicy2 = teamMemberPolicies.officeAddin) || officeAddInPolicy.equals(officeAddInPolicy2)) && ((suggestMembersPolicy = this.suggestMembersPolicy) == (suggestMembersPolicy2 = teamMemberPolicies.suggestMembersPolicy) || suggestMembersPolicy.equals(suggestMembersPolicy2))));
        }
        return true;
    }

    public EmmState getEmmState() {
        return this.emmState;
    }

    public OfficeAddInPolicy getOfficeAddin() {
        return this.officeAddin;
    }

    public TeamSharingPolicies getSharing() {
        return this.sharing;
    }

    public SuggestMembersPolicy getSuggestMembersPolicy() {
        return this.suggestMembersPolicy;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sharing, this.emmState, this.officeAddin, this.suggestMembersPolicy});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
