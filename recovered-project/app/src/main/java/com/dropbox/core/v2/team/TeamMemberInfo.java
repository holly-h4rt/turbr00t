package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.AdminTier;
import com.dropbox.core.v2.team.TeamMemberProfile;
import com.google.android.gms.common.Scopes;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamMemberInfo {
    protected final TeamMemberProfile profile;
    protected final AdminTier role;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamMemberInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMemberInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMemberInfo teamMemberInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamMemberProfile teamMemberProfile = null;
                AdminTier adminTier = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if (Scopes.PROFILE.equals(mo4081)) {
                        teamMemberProfile = TeamMemberProfile.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("role".equals(mo4081)) {
                        adminTier = AdminTier.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamMemberProfile == null) {
                    m5288 = "Required field \"profile\" missing.";
                } else {
                    if (adminTier != null) {
                        teamMemberInfo = new TeamMemberInfo(teamMemberProfile, adminTier);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamMemberInfo, teamMemberInfo.toStringMultiline());
                        return teamMemberInfo;
                    }
                    m5288 = "Required field \"role\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMemberInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMemberInfo teamMemberInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803(Scopes.PROFILE);
            TeamMemberProfile.Serializer.INSTANCE.serialize((TeamMemberProfile.Serializer) teamMemberInfo.profile, w51Var);
            w51Var.mo5803("role");
            AdminTier.Serializer.INSTANCE.serialize(teamMemberInfo.role, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMemberInfo(TeamMemberProfile teamMemberProfile, AdminTier adminTier) {
        if (teamMemberProfile == null) {
            jk.m6316("Required value for 'profile' is null");
            throw null;
        }
        this.profile = teamMemberProfile;
        if (adminTier != null) {
            this.role = adminTier;
        } else {
            jk.m6316("Required value for 'role' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMemberInfo teamMemberInfo;
        TeamMemberProfile teamMemberProfile;
        TeamMemberProfile teamMemberProfile2;
        AdminTier adminTier;
        AdminTier adminTier2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamMemberProfile = this.profile) == (teamMemberProfile2 = (teamMemberInfo = (TeamMemberInfo) obj).profile) || teamMemberProfile.equals(teamMemberProfile2)) && ((adminTier = this.role) == (adminTier2 = teamMemberInfo.role) || adminTier.equals(adminTier2));
        }
        return true;
    }

    public TeamMemberProfile getProfile() {
        return this.profile;
    }

    public AdminTier getRole() {
        return this.role;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.profile, this.role});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
