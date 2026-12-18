package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.users.Team;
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
/* loaded from: classes.dex */
public class TeamMemberInfo {
    protected final String displayName;
    protected final String memberId;
    protected final Team teamInfo;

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
                Team team = null;
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_info".equals(mo4081)) {
                        team = Team.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("display_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("member_id".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (team == null) {
                    m5288 = "Required field \"team_info\" missing.";
                } else {
                    if (str2 != null) {
                        teamMemberInfo = new TeamMemberInfo(team, str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamMemberInfo, teamMemberInfo.toStringMultiline());
                        return teamMemberInfo;
                    }
                    m5288 = "Required field \"display_name\" missing.";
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
            w51Var.mo5803("team_info");
            Team.Serializer.INSTANCE.serialize((Team.Serializer) teamMemberInfo.teamInfo, w51Var);
            w51Var.mo5803("display_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) teamMemberInfo.displayName, w51Var);
            if (teamMemberInfo.memberId != null) {
                zw1.m10447("member_id", w51Var).serialize((StoneSerializer) teamMemberInfo.memberId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMemberInfo(Team team, String str) {
        this(team, str, null);
    }

    public TeamMemberInfo(Team team, String str, String str2) {
        if (team == null) {
            jk.m6316("Required value for 'teamInfo' is null");
            throw null;
        }
        this.teamInfo = team;
        if (str == null) {
            jk.m6316("Required value for 'displayName' is null");
            throw null;
        }
        this.displayName = str;
        this.memberId = str2;
    }

    public boolean equals(Object obj) {
        TeamMemberInfo teamMemberInfo;
        Team team;
        Team team2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((team = this.teamInfo) == (team2 = (teamMemberInfo = (TeamMemberInfo) obj).teamInfo) || team.equals(team2)) && ((str = this.displayName) == (str2 = teamMemberInfo.displayName) || str.equals(str2)))) {
            String str3 = this.memberId;
            String str4 = teamMemberInfo.memberId;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getMemberId() {
        return this.memberId;
    }

    public Team getTeamInfo() {
        return this.teamInfo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamInfo, this.displayName, this.memberId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
