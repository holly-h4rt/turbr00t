package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamBrandingPolicy;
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
public class TeamBrandingPolicyChangedDetails {
    protected final TeamBrandingPolicy newValue;
    protected final TeamBrandingPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamBrandingPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamBrandingPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamBrandingPolicyChangedDetails teamBrandingPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamBrandingPolicy teamBrandingPolicy = null;
                TeamBrandingPolicy teamBrandingPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        teamBrandingPolicy = TeamBrandingPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        teamBrandingPolicy2 = TeamBrandingPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamBrandingPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (teamBrandingPolicy2 != null) {
                        teamBrandingPolicyChangedDetails = new TeamBrandingPolicyChangedDetails(teamBrandingPolicy, teamBrandingPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamBrandingPolicyChangedDetails, teamBrandingPolicyChangedDetails.toStringMultiline());
                        return teamBrandingPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamBrandingPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamBrandingPolicyChangedDetails teamBrandingPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            TeamBrandingPolicy.Serializer serializer = TeamBrandingPolicy.Serializer.INSTANCE;
            serializer.serialize(teamBrandingPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(teamBrandingPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamBrandingPolicyChangedDetails(TeamBrandingPolicy teamBrandingPolicy, TeamBrandingPolicy teamBrandingPolicy2) {
        if (teamBrandingPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = teamBrandingPolicy;
        if (teamBrandingPolicy2 != null) {
            this.previousValue = teamBrandingPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamBrandingPolicyChangedDetails teamBrandingPolicyChangedDetails;
        TeamBrandingPolicy teamBrandingPolicy;
        TeamBrandingPolicy teamBrandingPolicy2;
        TeamBrandingPolicy teamBrandingPolicy3;
        TeamBrandingPolicy teamBrandingPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamBrandingPolicy = this.newValue) == (teamBrandingPolicy2 = (teamBrandingPolicyChangedDetails = (TeamBrandingPolicyChangedDetails) obj).newValue) || teamBrandingPolicy.equals(teamBrandingPolicy2)) && ((teamBrandingPolicy3 = this.previousValue) == (teamBrandingPolicy4 = teamBrandingPolicyChangedDetails.previousValue) || teamBrandingPolicy3.equals(teamBrandingPolicy4));
        }
        return true;
    }

    public TeamBrandingPolicy getNewValue() {
        return this.newValue;
    }

    public TeamBrandingPolicy getPreviousValue() {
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
