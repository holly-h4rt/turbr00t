package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamMergeRequestExpiredExtraDetails;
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
public class TeamMergeRequestExpiredDetails {
    protected final TeamMergeRequestExpiredExtraDetails requestExpiredDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamMergeRequestExpiredDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMergeRequestExpiredDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMergeRequestExpiredDetails teamMergeRequestExpiredDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamMergeRequestExpiredExtraDetails teamMergeRequestExpiredExtraDetails = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("request_expired_details", f61Var)) {
                        teamMergeRequestExpiredExtraDetails = TeamMergeRequestExpiredExtraDetails.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamMergeRequestExpiredExtraDetails != null) {
                    teamMergeRequestExpiredDetails = new TeamMergeRequestExpiredDetails(teamMergeRequestExpiredExtraDetails);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(teamMergeRequestExpiredDetails, teamMergeRequestExpiredDetails.toStringMultiline());
                    return teamMergeRequestExpiredDetails;
                }
                m5288 = "Required field \"request_expired_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMergeRequestExpiredDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMergeRequestExpiredDetails teamMergeRequestExpiredDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("request_expired_details");
            TeamMergeRequestExpiredExtraDetails.Serializer.INSTANCE.serialize(teamMergeRequestExpiredDetails.requestExpiredDetails, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMergeRequestExpiredDetails(TeamMergeRequestExpiredExtraDetails teamMergeRequestExpiredExtraDetails) {
        if (teamMergeRequestExpiredExtraDetails != null) {
            this.requestExpiredDetails = teamMergeRequestExpiredExtraDetails;
        } else {
            jk.m6316("Required value for 'requestExpiredDetails' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMergeRequestExpiredExtraDetails teamMergeRequestExpiredExtraDetails;
        TeamMergeRequestExpiredExtraDetails teamMergeRequestExpiredExtraDetails2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamMergeRequestExpiredExtraDetails = this.requestExpiredDetails) == (teamMergeRequestExpiredExtraDetails2 = ((TeamMergeRequestExpiredDetails) obj).requestExpiredDetails) || teamMergeRequestExpiredExtraDetails.equals(teamMergeRequestExpiredExtraDetails2));
        }
        return true;
    }

    public TeamMergeRequestExpiredExtraDetails getRequestExpiredDetails() {
        return this.requestExpiredDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.requestExpiredDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
