package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.TeamFolderStatus;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class TeamFolderChangeStatusDetails {
    protected final TeamFolderStatus newValue;
    protected final TeamFolderStatus previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamFolderChangeStatusDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamFolderChangeStatusDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamFolderChangeStatusDetails teamFolderChangeStatusDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamFolderStatus teamFolderStatus = null;
                TeamFolderStatus teamFolderStatus2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        teamFolderStatus = TeamFolderStatus.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        teamFolderStatus2 = (TeamFolderStatus) StoneSerializers.nullable(TeamFolderStatus.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamFolderStatus != null) {
                    teamFolderChangeStatusDetails = new TeamFolderChangeStatusDetails(teamFolderStatus, teamFolderStatus2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamFolderChangeStatusDetails, teamFolderChangeStatusDetails.toStringMultiline());
                    return teamFolderChangeStatusDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamFolderChangeStatusDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamFolderChangeStatusDetails teamFolderChangeStatusDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            TeamFolderStatus.Serializer serializer = TeamFolderStatus.Serializer.INSTANCE;
            serializer.serialize(teamFolderChangeStatusDetails.newValue, w51Var);
            if (teamFolderChangeStatusDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) teamFolderChangeStatusDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamFolderChangeStatusDetails(TeamFolderStatus teamFolderStatus) {
        this(teamFolderStatus, null);
    }

    public TeamFolderChangeStatusDetails(TeamFolderStatus teamFolderStatus, TeamFolderStatus teamFolderStatus2) {
        if (teamFolderStatus == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = teamFolderStatus;
        this.previousValue = teamFolderStatus2;
    }

    public boolean equals(Object obj) {
        TeamFolderChangeStatusDetails teamFolderChangeStatusDetails;
        TeamFolderStatus teamFolderStatus;
        TeamFolderStatus teamFolderStatus2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((teamFolderStatus = this.newValue) == (teamFolderStatus2 = (teamFolderChangeStatusDetails = (TeamFolderChangeStatusDetails) obj).newValue) || teamFolderStatus.equals(teamFolderStatus2))) {
            TeamFolderStatus teamFolderStatus3 = this.previousValue;
            TeamFolderStatus teamFolderStatus4 = teamFolderChangeStatusDetails.previousValue;
            if (teamFolderStatus3 == teamFolderStatus4) {
                return true;
            }
            if (teamFolderStatus3 != null && teamFolderStatus3.equals(teamFolderStatus4)) {
                return true;
            }
        }
        return false;
    }

    public TeamFolderStatus getNewValue() {
        return this.newValue;
    }

    public TeamFolderStatus getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
