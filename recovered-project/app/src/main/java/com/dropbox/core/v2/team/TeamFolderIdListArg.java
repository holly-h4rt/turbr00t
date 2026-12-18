package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamFolderIdListArg {
    protected final List<String> teamFolderIds;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamFolderIdListArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderIdListArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamFolderIdListArg teamFolderIdListArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("team_folder_ids", f61Var)) {
                        list = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    teamFolderIdListArg = new TeamFolderIdListArg(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamFolderIdListArg, teamFolderIdListArg.toStringMultiline());
                    return teamFolderIdListArg;
                }
                m5288 = "Required field \"team_folder_ids\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamFolderIdListArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderIdListArg teamFolderIdListArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("team_folder_ids", w51Var).serialize((StoneSerializer) teamFolderIdListArg.teamFolderIds, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderIdListArg(List<String> list) {
        if (list == null) {
            jk.m6316("Required value for 'teamFolderIds' is null");
            throw null;
        }
        if (list.size() < 1) {
            jk.m6316("List 'teamFolderIds' has fewer than 1 items");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'teamFolderIds' is null");
                throw null;
            }
            if (!Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                jk.m6316("Stringan item in list 'teamFolderIds' does not match pattern");
                throw null;
            }
        }
        this.teamFolderIds = list;
    }

    public boolean equals(Object obj) {
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.teamFolderIds) == (list2 = ((TeamFolderIdListArg) obj).teamFolderIds) || list.equals(list2));
        }
        return true;
    }

    public List<String> getTeamFolderIds() {
        return this.teamFolderIds;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamFolderIds});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
