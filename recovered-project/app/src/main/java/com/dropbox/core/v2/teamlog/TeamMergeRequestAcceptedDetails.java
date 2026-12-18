package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamMergeRequestAcceptedExtraDetails;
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
public class TeamMergeRequestAcceptedDetails {
    protected final TeamMergeRequestAcceptedExtraDetails requestAcceptedDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamMergeRequestAcceptedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMergeRequestAcceptedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMergeRequestAcceptedDetails teamMergeRequestAcceptedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamMergeRequestAcceptedExtraDetails teamMergeRequestAcceptedExtraDetails = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("request_accepted_details", f61Var)) {
                        teamMergeRequestAcceptedExtraDetails = TeamMergeRequestAcceptedExtraDetails.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamMergeRequestAcceptedExtraDetails != null) {
                    teamMergeRequestAcceptedDetails = new TeamMergeRequestAcceptedDetails(teamMergeRequestAcceptedExtraDetails);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamMergeRequestAcceptedDetails, teamMergeRequestAcceptedDetails.toStringMultiline());
                    return teamMergeRequestAcceptedDetails;
                }
                m5288 = "Required field \"request_accepted_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMergeRequestAcceptedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMergeRequestAcceptedDetails teamMergeRequestAcceptedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("request_accepted_details");
            TeamMergeRequestAcceptedExtraDetails.Serializer.INSTANCE.serialize(teamMergeRequestAcceptedDetails.requestAcceptedDetails, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMergeRequestAcceptedDetails(TeamMergeRequestAcceptedExtraDetails teamMergeRequestAcceptedExtraDetails) {
        if (teamMergeRequestAcceptedExtraDetails != null) {
            this.requestAcceptedDetails = teamMergeRequestAcceptedExtraDetails;
        } else {
            jk.m6316("Required value for 'requestAcceptedDetails' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMergeRequestAcceptedExtraDetails teamMergeRequestAcceptedExtraDetails;
        TeamMergeRequestAcceptedExtraDetails teamMergeRequestAcceptedExtraDetails2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamMergeRequestAcceptedExtraDetails = this.requestAcceptedDetails) == (teamMergeRequestAcceptedExtraDetails2 = ((TeamMergeRequestAcceptedDetails) obj).requestAcceptedDetails) || teamMergeRequestAcceptedExtraDetails.equals(teamMergeRequestAcceptedExtraDetails2));
        }
        return true;
    }

    public TeamMergeRequestAcceptedExtraDetails getRequestAcceptedDetails() {
        return this.requestAcceptedDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.requestAcceptedDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
