package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.TeamFolderMetadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderListResult {
    protected final String cursor;
    protected final boolean hasMore;
    protected final List<TeamFolderMetadata> teamFolders;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamFolderListResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderListResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamFolderListResult teamFolderListResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                String str2 = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_folders".equals(mo4081)) {
                        list = (List) StoneSerializers.list(TeamFolderMetadata.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("has_more".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"team_folders\" missing.";
                } else if (str2 == null) {
                    m5288 = "Required field \"cursor\" missing.";
                } else {
                    if (bool != null) {
                        teamFolderListResult = new TeamFolderListResult(list, str2, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamFolderListResult, teamFolderListResult.toStringMultiline());
                        return teamFolderListResult;
                    }
                    m5288 = "Required field \"has_more\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamFolderListResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderListResult teamFolderListResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_folders");
            StoneSerializers.list(TeamFolderMetadata.Serializer.INSTANCE).serialize((StoneSerializer) teamFolderListResult.teamFolders, w51Var);
            w51Var.mo5803("cursor");
            zw1.m10443(StoneSerializers.string(), teamFolderListResult.cursor, w51Var, "has_more").serialize((StoneSerializer) Boolean.valueOf(teamFolderListResult.hasMore), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderListResult(List<TeamFolderMetadata> list, String str, boolean z) {
        if (list == null) {
            jk.m6316("Required value for 'teamFolders' is null");
            throw null;
        }
        Iterator<TeamFolderMetadata> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'teamFolders' is null");
                throw null;
            }
        }
        this.teamFolders = list;
        if (str == null) {
            jk.m6316("Required value for 'cursor' is null");
            throw null;
        }
        this.cursor = str;
        this.hasMore = z;
    }

    public boolean equals(Object obj) {
        TeamFolderListResult teamFolderListResult;
        List<TeamFolderMetadata> list;
        List<TeamFolderMetadata> list2;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.teamFolders) == (list2 = (teamFolderListResult = (TeamFolderListResult) obj).teamFolders) || list.equals(list2)) && (((str = this.cursor) == (str2 = teamFolderListResult.cursor) || str.equals(str2)) && this.hasMore == teamFolderListResult.hasMore);
        }
        return true;
    }

    public String getCursor() {
        return this.cursor;
    }

    public boolean getHasMore() {
        return this.hasMore;
    }

    public List<TeamFolderMetadata> getTeamFolders() {
        return this.teamFolders;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamFolders, this.cursor, Boolean.valueOf(this.hasMore)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
