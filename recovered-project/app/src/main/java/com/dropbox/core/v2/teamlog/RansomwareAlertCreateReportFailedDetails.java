package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.TeamReportFailureReason;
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
public class RansomwareAlertCreateReportFailedDetails {
    protected final TeamReportFailureReason failureReason;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<RansomwareAlertCreateReportFailedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RansomwareAlertCreateReportFailedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RansomwareAlertCreateReportFailedDetails ransomwareAlertCreateReportFailedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamReportFailureReason teamReportFailureReason = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("failure_reason", f61Var)) {
                        teamReportFailureReason = TeamReportFailureReason.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamReportFailureReason != null) {
                    ransomwareAlertCreateReportFailedDetails = new RansomwareAlertCreateReportFailedDetails(teamReportFailureReason);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(ransomwareAlertCreateReportFailedDetails, ransomwareAlertCreateReportFailedDetails.toStringMultiline());
                    return ransomwareAlertCreateReportFailedDetails;
                }
                m5288 = "Required field \"failure_reason\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return ransomwareAlertCreateReportFailedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RansomwareAlertCreateReportFailedDetails ransomwareAlertCreateReportFailedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("failure_reason");
            TeamReportFailureReason.Serializer.INSTANCE.serialize(ransomwareAlertCreateReportFailedDetails.failureReason, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RansomwareAlertCreateReportFailedDetails(TeamReportFailureReason teamReportFailureReason) {
        if (teamReportFailureReason != null) {
            this.failureReason = teamReportFailureReason;
        } else {
            jk.m6316("Required value for 'failureReason' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamReportFailureReason teamReportFailureReason;
        TeamReportFailureReason teamReportFailureReason2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamReportFailureReason = this.failureReason) == (teamReportFailureReason2 = ((RansomwareAlertCreateReportFailedDetails) obj).failureReason) || teamReportFailureReason.equals(teamReportFailureReason2));
        }
        return true;
    }

    public TeamReportFailureReason getFailureReason() {
        return this.failureReason;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.failureReason});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
