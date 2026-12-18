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
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderArchiveArg extends TeamFolderIdArg {
    protected final boolean forceAsyncOff;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamFolderArchiveArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderArchiveArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamFolderArchiveArg teamFolderArchiveArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_folder_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("force_async_off".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    teamFolderArchiveArg = new TeamFolderArchiveArg(str2, bool.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamFolderArchiveArg, teamFolderArchiveArg.toStringMultiline());
                    return teamFolderArchiveArg;
                }
                m5288 = "Required field \"team_folder_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamFolderArchiveArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderArchiveArg teamFolderArchiveArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_folder_id");
            zw1.m10443(StoneSerializers.string(), teamFolderArchiveArg.teamFolderId, w51Var, "force_async_off").serialize((StoneSerializer) Boolean.valueOf(teamFolderArchiveArg.forceAsyncOff), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderArchiveArg(String str) {
        this(str, false);
    }

    public TeamFolderArchiveArg(String str, boolean z) {
        super(str);
        this.forceAsyncOff = z;
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public boolean equals(Object obj) {
        TeamFolderArchiveArg teamFolderArchiveArg;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.teamFolderId) == (str2 = (teamFolderArchiveArg = (TeamFolderArchiveArg) obj).teamFolderId) || str.equals(str2)) && this.forceAsyncOff == teamFolderArchiveArg.forceAsyncOff;
        }
        return true;
    }

    public boolean getForceAsyncOff() {
        return this.forceAsyncOff;
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public String getTeamFolderId() {
        return this.teamFolderId;
    }

    @Override // com.dropbox.core.v2.team.TeamFolderIdArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{Boolean.valueOf(this.forceAsyncOff)});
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
