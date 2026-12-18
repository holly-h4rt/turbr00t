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
public class TeamMergeRequestRejectedShownToPrimaryTeamDetails {
    protected final String secondaryTeam;
    protected final String sentBy;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamMergeRequestRejectedShownToPrimaryTeamDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMergeRequestRejectedShownToPrimaryTeamDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMergeRequestRejectedShownToPrimaryTeamDetails teamMergeRequestRejectedShownToPrimaryTeamDetails = null;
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
                    } else if ("sent_by".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"secondary_team\" missing.";
                } else {
                    if (str3 != null) {
                        teamMergeRequestRejectedShownToPrimaryTeamDetails = new TeamMergeRequestRejectedShownToPrimaryTeamDetails(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamMergeRequestRejectedShownToPrimaryTeamDetails, teamMergeRequestRejectedShownToPrimaryTeamDetails.toStringMultiline());
                        return teamMergeRequestRejectedShownToPrimaryTeamDetails;
                    }
                    m5288 = "Required field \"sent_by\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMergeRequestRejectedShownToPrimaryTeamDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMergeRequestRejectedShownToPrimaryTeamDetails teamMergeRequestRejectedShownToPrimaryTeamDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("secondary_team");
            zw1.m10459(StoneSerializers.string(), teamMergeRequestRejectedShownToPrimaryTeamDetails.secondaryTeam, w51Var, "sent_by").serialize((StoneSerializer) teamMergeRequestRejectedShownToPrimaryTeamDetails.sentBy, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMergeRequestRejectedShownToPrimaryTeamDetails(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'secondaryTeam' is null");
            throw null;
        }
        this.secondaryTeam = str;
        if (str2 != null) {
            this.sentBy = str2;
        } else {
            jk.m6316("Required value for 'sentBy' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMergeRequestRejectedShownToPrimaryTeamDetails teamMergeRequestRejectedShownToPrimaryTeamDetails;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.secondaryTeam) == (str2 = (teamMergeRequestRejectedShownToPrimaryTeamDetails = (TeamMergeRequestRejectedShownToPrimaryTeamDetails) obj).secondaryTeam) || str.equals(str2)) && ((str3 = this.sentBy) == (str4 = teamMergeRequestRejectedShownToPrimaryTeamDetails.sentBy) || str3.equals(str4));
        }
        return true;
    }

    public String getSecondaryTeam() {
        return this.secondaryTeam;
    }

    public String getSentBy() {
        return this.sentBy;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.secondaryTeam, this.sentBy});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
