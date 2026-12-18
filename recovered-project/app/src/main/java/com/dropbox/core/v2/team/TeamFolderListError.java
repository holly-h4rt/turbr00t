package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.TeamFolderAccessError;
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
public class TeamFolderListError {
    protected final TeamFolderAccessError accessError;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamFolderListError> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderListError deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamFolderListError teamFolderListError = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamFolderAccessError teamFolderAccessError = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("access_error", f61Var)) {
                        teamFolderAccessError = TeamFolderAccessError.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamFolderAccessError != null) {
                    teamFolderListError = new TeamFolderListError(teamFolderAccessError);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamFolderListError, teamFolderListError.toStringMultiline());
                    return teamFolderListError;
                }
                m5288 = "Required field \"access_error\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamFolderListError;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderListError teamFolderListError, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("access_error");
            TeamFolderAccessError.Serializer.INSTANCE.serialize(teamFolderListError.accessError, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderListError(TeamFolderAccessError teamFolderAccessError) {
        if (teamFolderAccessError != null) {
            this.accessError = teamFolderAccessError;
        } else {
            jk.m6316("Required value for 'accessError' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamFolderAccessError teamFolderAccessError;
        TeamFolderAccessError teamFolderAccessError2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamFolderAccessError = this.accessError) == (teamFolderAccessError2 = ((TeamFolderListError) obj).accessError) || teamFolderAccessError.equals(teamFolderAccessError2));
        }
        return true;
    }

    public TeamFolderAccessError getAccessError() {
        return this.accessError;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accessError});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
