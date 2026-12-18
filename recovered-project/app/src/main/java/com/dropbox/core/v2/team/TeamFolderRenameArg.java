package com.dropbox.core.v2.team;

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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderRenameArg extends TeamFolderIdArg {
    protected final String name;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamFolderRenameArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderRenameArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamFolderRenameArg teamFolderRenameArg = null;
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
                    if ("team_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"team_folder_id\" missing.";
                } else {
                    if (str3 != null) {
                        teamFolderRenameArg = new TeamFolderRenameArg(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamFolderRenameArg, teamFolderRenameArg.toStringMultiline());
                        return teamFolderRenameArg;
                    }
                    m5288 = "Required field \"name\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamFolderRenameArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderRenameArg teamFolderRenameArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_folder_id");
            zw1.m10459(StoneSerializers.string(), teamFolderRenameArg.teamFolderId, w51Var, "name").serialize((StoneSerializer) teamFolderRenameArg.name, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderRenameArg(String str, String str2) {
        super(str);
        if (str2 != null) {
            this.name = str2;
        } else {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public boolean equals(Object obj) {
        TeamFolderRenameArg teamFolderRenameArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.teamFolderId) == (str2 = (teamFolderRenameArg = (TeamFolderRenameArg) obj).teamFolderId) || str.equals(str2)) && ((str3 = this.name) == (str4 = teamFolderRenameArg.name) || str3.equals(str4));
        }
        return true;
    }

    public String getName() {
        return this.name;
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public String getTeamFolderId() {
        return this.teamFolderId;
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.name});
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
