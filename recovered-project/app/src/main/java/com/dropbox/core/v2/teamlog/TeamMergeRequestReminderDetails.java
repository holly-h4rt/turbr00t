package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamMergeRequestReminderExtraDetails;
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
public class TeamMergeRequestReminderDetails {
    protected final TeamMergeRequestReminderExtraDetails requestReminderDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamMergeRequestReminderDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMergeRequestReminderDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMergeRequestReminderDetails teamMergeRequestReminderDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamMergeRequestReminderExtraDetails teamMergeRequestReminderExtraDetails = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("request_reminder_details", f61Var)) {
                        teamMergeRequestReminderExtraDetails = TeamMergeRequestReminderExtraDetails.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamMergeRequestReminderExtraDetails != null) {
                    teamMergeRequestReminderDetails = new TeamMergeRequestReminderDetails(teamMergeRequestReminderExtraDetails);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamMergeRequestReminderDetails, teamMergeRequestReminderDetails.toStringMultiline());
                    return teamMergeRequestReminderDetails;
                }
                m5288 = "Required field \"request_reminder_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMergeRequestReminderDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMergeRequestReminderDetails teamMergeRequestReminderDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("request_reminder_details");
            TeamMergeRequestReminderExtraDetails.Serializer.INSTANCE.serialize(teamMergeRequestReminderDetails.requestReminderDetails, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMergeRequestReminderDetails(TeamMergeRequestReminderExtraDetails teamMergeRequestReminderExtraDetails) {
        if (teamMergeRequestReminderExtraDetails != null) {
            this.requestReminderDetails = teamMergeRequestReminderExtraDetails;
        } else {
            jk.m6316("Required value for 'requestReminderDetails' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMergeRequestReminderExtraDetails teamMergeRequestReminderExtraDetails;
        TeamMergeRequestReminderExtraDetails teamMergeRequestReminderExtraDetails2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamMergeRequestReminderExtraDetails = this.requestReminderDetails) == (teamMergeRequestReminderExtraDetails2 = ((TeamMergeRequestReminderDetails) obj).requestReminderDetails) || teamMergeRequestReminderExtraDetails.equals(teamMergeRequestReminderExtraDetails2));
        }
        return true;
    }

    public TeamMergeRequestReminderExtraDetails getRequestReminderDetails() {
        return this.requestReminderDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.requestReminderDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
