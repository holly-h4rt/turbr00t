package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.TeamMemberProfile;
import com.dropbox.core.v2.team.TeamMemberRole;
import com.google.android.gms.common.Scopes;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamMemberInfoV2 {
    protected final TeamMemberProfile profile;
    protected final List<TeamMemberRole> roles;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamMemberInfoV2> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMemberInfoV2 deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMemberInfoV2 teamMemberInfoV2 = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamMemberProfile teamMemberProfile = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if (Scopes.PROFILE.equals(mo4081)) {
                        teamMemberProfile = TeamMemberProfile.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("roles".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(TeamMemberRole.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamMemberProfile != null) {
                    teamMemberInfoV2 = new TeamMemberInfoV2(teamMemberProfile, list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamMemberInfoV2, teamMemberInfoV2.toStringMultiline());
                    return teamMemberInfoV2;
                }
                m5288 = "Required field \"profile\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMemberInfoV2;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMemberInfoV2 teamMemberInfoV2, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803(Scopes.PROFILE);
            TeamMemberProfile.Serializer.INSTANCE.serialize((TeamMemberProfile.Serializer) teamMemberInfoV2.profile, w51Var);
            if (teamMemberInfoV2.roles != null) {
                w51Var.mo5803("roles");
                StoneSerializers.nullable(StoneSerializers.list(TeamMemberRole.Serializer.INSTANCE)).serialize((StoneSerializer) teamMemberInfoV2.roles, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMemberInfoV2(TeamMemberProfile teamMemberProfile) {
        this(teamMemberProfile, null);
    }

    public TeamMemberInfoV2(TeamMemberProfile teamMemberProfile, List<TeamMemberRole> list) {
        if (teamMemberProfile == null) {
            jk.m6316("Required value for 'profile' is null");
            throw null;
        }
        this.profile = teamMemberProfile;
        if (list != null) {
            Iterator<TeamMemberRole> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'roles' is null");
                    throw null;
                }
            }
        }
        this.roles = list;
    }

    public boolean equals(Object obj) {
        TeamMemberInfoV2 teamMemberInfoV2;
        TeamMemberProfile teamMemberProfile;
        TeamMemberProfile teamMemberProfile2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((teamMemberProfile = this.profile) == (teamMemberProfile2 = (teamMemberInfoV2 = (TeamMemberInfoV2) obj).profile) || teamMemberProfile.equals(teamMemberProfile2))) {
            List<TeamMemberRole> list = this.roles;
            List<TeamMemberRole> list2 = teamMemberInfoV2.roles;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public TeamMemberProfile getProfile() {
        return this.profile;
    }

    public List<TeamMemberRole> getRoles() {
        return this.roles;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.profile, this.roles});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
