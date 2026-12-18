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
public class TeamMergeRequestReminderShownToPrimaryTeamDetails {
    protected final String secondaryTeam;
    protected final String sentTo;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamMergeRequestReminderShownToPrimaryTeamDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMergeRequestReminderShownToPrimaryTeamDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMergeRequestReminderShownToPrimaryTeamDetails teamMergeRequestReminderShownToPrimaryTeamDetails = null;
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
                    if ("secondary_team".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("sent_to".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"secondary_team\" missing.";
                } else {
                    if (str3 != null) {
                        teamMergeRequestReminderShownToPrimaryTeamDetails = new TeamMergeRequestReminderShownToPrimaryTeamDetails(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamMergeRequestReminderShownToPrimaryTeamDetails, teamMergeRequestReminderShownToPrimaryTeamDetails.toStringMultiline());
                        return teamMergeRequestReminderShownToPrimaryTeamDetails;
                    }
                    m5288 = "Required field \"sent_to\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMergeRequestReminderShownToPrimaryTeamDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMergeRequestReminderShownToPrimaryTeamDetails teamMergeRequestReminderShownToPrimaryTeamDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("secondary_team");
            zw1.m10459(StoneSerializers.string(), teamMergeRequestReminderShownToPrimaryTeamDetails.secondaryTeam, w51Var, "sent_to").serialize((StoneSerializer) teamMergeRequestReminderShownToPrimaryTeamDetails.sentTo, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMergeRequestReminderShownToPrimaryTeamDetails(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'secondaryTeam' is null");
            throw null;
        }
        this.secondaryTeam = str;
        if (str2 != null) {
            this.sentTo = str2;
        } else {
            jk.m6316("Required value for 'sentTo' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMergeRequestReminderShownToPrimaryTeamDetails teamMergeRequestReminderShownToPrimaryTeamDetails;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.secondaryTeam) == (str2 = (teamMergeRequestReminderShownToPrimaryTeamDetails = (TeamMergeRequestReminderShownToPrimaryTeamDetails) obj).secondaryTeam) || str.equals(str2)) && ((str3 = this.sentTo) == (str4 = teamMergeRequestReminderShownToPrimaryTeamDetails.sentTo) || str3.equals(str4));
        }
        return true;
    }

    public String getSecondaryTeam() {
        return this.secondaryTeam;
    }

    public String getSentTo() {
        return this.sentTo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.secondaryTeam, this.sentTo});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
