package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamMergeRequestCanceledExtraDetails;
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
public class TeamMergeRequestCanceledDetails {
    protected final TeamMergeRequestCanceledExtraDetails requestCanceledDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamMergeRequestCanceledDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMergeRequestCanceledDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMergeRequestCanceledDetails teamMergeRequestCanceledDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamMergeRequestCanceledExtraDetails teamMergeRequestCanceledExtraDetails = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("request_canceled_details", f61Var)) {
                        teamMergeRequestCanceledExtraDetails = TeamMergeRequestCanceledExtraDetails.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamMergeRequestCanceledExtraDetails != null) {
                    teamMergeRequestCanceledDetails = new TeamMergeRequestCanceledDetails(teamMergeRequestCanceledExtraDetails);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamMergeRequestCanceledDetails, teamMergeRequestCanceledDetails.toStringMultiline());
                    return teamMergeRequestCanceledDetails;
                }
                m5288 = "Required field \"request_canceled_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMergeRequestCanceledDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMergeRequestCanceledDetails teamMergeRequestCanceledDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("request_canceled_details");
            TeamMergeRequestCanceledExtraDetails.Serializer.INSTANCE.serialize(teamMergeRequestCanceledDetails.requestCanceledDetails, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMergeRequestCanceledDetails(TeamMergeRequestCanceledExtraDetails teamMergeRequestCanceledExtraDetails) {
        if (teamMergeRequestCanceledExtraDetails != null) {
            this.requestCanceledDetails = teamMergeRequestCanceledExtraDetails;
        } else {
            jk.m6316("Required value for 'requestCanceledDetails' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMergeRequestCanceledExtraDetails teamMergeRequestCanceledExtraDetails;
        TeamMergeRequestCanceledExtraDetails teamMergeRequestCanceledExtraDetails2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamMergeRequestCanceledExtraDetails = this.requestCanceledDetails) == (teamMergeRequestCanceledExtraDetails2 = ((TeamMergeRequestCanceledDetails) obj).requestCanceledDetails) || teamMergeRequestCanceledExtraDetails.equals(teamMergeRequestCanceledExtraDetails2));
        }
        return true;
    }

    public TeamMergeRequestCanceledExtraDetails getRequestCanceledDetails() {
        return this.requestCanceledDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.requestCanceledDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
