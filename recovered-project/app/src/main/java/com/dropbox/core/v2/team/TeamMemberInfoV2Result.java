package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.TeamMemberInfoV2;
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
public class TeamMemberInfoV2Result {
    protected final TeamMemberInfoV2 memberInfo;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamMemberInfoV2Result> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMemberInfoV2Result deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMemberInfoV2Result teamMemberInfoV2Result = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamMemberInfoV2 teamMemberInfoV2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("member_info", f61Var)) {
                        teamMemberInfoV2 = TeamMemberInfoV2.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamMemberInfoV2 != null) {
                    teamMemberInfoV2Result = new TeamMemberInfoV2Result(teamMemberInfoV2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamMemberInfoV2Result, teamMemberInfoV2Result.toStringMultiline());
                    return teamMemberInfoV2Result;
                }
                m5288 = "Required field \"member_info\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMemberInfoV2Result;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMemberInfoV2Result teamMemberInfoV2Result, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("member_info");
            TeamMemberInfoV2.Serializer.INSTANCE.serialize((TeamMemberInfoV2.Serializer) teamMemberInfoV2Result.memberInfo, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMemberInfoV2Result(TeamMemberInfoV2 teamMemberInfoV2) {
        if (teamMemberInfoV2 != null) {
            this.memberInfo = teamMemberInfoV2;
        } else {
            jk.m6316("Required value for 'memberInfo' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMemberInfoV2 teamMemberInfoV2;
        TeamMemberInfoV2 teamMemberInfoV22;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamMemberInfoV2 = this.memberInfo) == (teamMemberInfoV22 = ((TeamMemberInfoV2Result) obj).memberInfo) || teamMemberInfoV2.equals(teamMemberInfoV22));
        }
        return true;
    }

    public TeamMemberInfoV2 getMemberInfo() {
        return this.memberInfo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.memberInfo});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
