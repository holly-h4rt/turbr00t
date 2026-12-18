package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamExtensionsPolicy;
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
public class TeamExtensionsPolicyChangedDetails {
    protected final TeamExtensionsPolicy newValue;
    protected final TeamExtensionsPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamExtensionsPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamExtensionsPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamExtensionsPolicyChangedDetails teamExtensionsPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamExtensionsPolicy teamExtensionsPolicy = null;
                TeamExtensionsPolicy teamExtensionsPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        teamExtensionsPolicy = TeamExtensionsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        teamExtensionsPolicy2 = TeamExtensionsPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamExtensionsPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (teamExtensionsPolicy2 != null) {
                        teamExtensionsPolicyChangedDetails = new TeamExtensionsPolicyChangedDetails(teamExtensionsPolicy, teamExtensionsPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamExtensionsPolicyChangedDetails, teamExtensionsPolicyChangedDetails.toStringMultiline());
                        return teamExtensionsPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamExtensionsPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamExtensionsPolicyChangedDetails teamExtensionsPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            TeamExtensionsPolicy.Serializer serializer = TeamExtensionsPolicy.Serializer.INSTANCE;
            serializer.serialize(teamExtensionsPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(teamExtensionsPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamExtensionsPolicyChangedDetails(TeamExtensionsPolicy teamExtensionsPolicy, TeamExtensionsPolicy teamExtensionsPolicy2) {
        if (teamExtensionsPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = teamExtensionsPolicy;
        if (teamExtensionsPolicy2 != null) {
            this.previousValue = teamExtensionsPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamExtensionsPolicyChangedDetails teamExtensionsPolicyChangedDetails;
        TeamExtensionsPolicy teamExtensionsPolicy;
        TeamExtensionsPolicy teamExtensionsPolicy2;
        TeamExtensionsPolicy teamExtensionsPolicy3;
        TeamExtensionsPolicy teamExtensionsPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamExtensionsPolicy = this.newValue) == (teamExtensionsPolicy2 = (teamExtensionsPolicyChangedDetails = (TeamExtensionsPolicyChangedDetails) obj).newValue) || teamExtensionsPolicy.equals(teamExtensionsPolicy2)) && ((teamExtensionsPolicy3 = this.previousValue) == (teamExtensionsPolicy4 = teamExtensionsPolicyChangedDetails.previousValue) || teamExtensionsPolicy3.equals(teamExtensionsPolicy4));
        }
        return true;
    }

    public TeamExtensionsPolicy getNewValue() {
        return this.newValue;
    }

    public TeamExtensionsPolicy getPreviousValue() {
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
