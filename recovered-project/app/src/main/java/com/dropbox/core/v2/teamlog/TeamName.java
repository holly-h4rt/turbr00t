package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
public class TeamName {
    protected final String teamDisplayName;
    protected final String teamLegalName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamName> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamName deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamName teamName = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_display_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("team_legal_name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"team_display_name\" missing.";
                } else {
                    if (str3 != null) {
                        teamName = new TeamName(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamName, teamName.toStringMultiline());
                        return teamName;
                    }
                    m5288 = "Required field \"team_legal_name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamName;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamName teamName, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_display_name");
            zw1.m10459(StoneSerializers.string(), teamName.teamDisplayName, w51Var, "team_legal_name").serialize((StoneSerializer) teamName.teamLegalName, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamName(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'teamDisplayName' is null");
            throw null;
        }
        this.teamDisplayName = str;
        if (str2 != null) {
            this.teamLegalName = str2;
        } else {
            jk.m6316("Required value for 'teamLegalName' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamName teamName;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.teamDisplayName) == (str2 = (teamName = (TeamName) obj).teamDisplayName) || str.equals(str2)) && ((str3 = this.teamLegalName) == (str4 = teamName.teamLegalName) || str3.equals(str4));
        }
        return true;
    }

    public String getTeamDisplayName() {
        return this.teamDisplayName;
    }

    public String getTeamLegalName() {
        return this.teamLegalName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamDisplayName, this.teamLegalName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
