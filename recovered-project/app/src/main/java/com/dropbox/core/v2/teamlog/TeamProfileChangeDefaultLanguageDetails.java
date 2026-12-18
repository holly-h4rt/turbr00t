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
public class TeamProfileChangeDefaultLanguageDetails {
    protected final String newValue;
    protected final String previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamProfileChangeDefaultLanguageDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamProfileChangeDefaultLanguageDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamProfileChangeDefaultLanguageDetails teamProfileChangeDefaultLanguageDetails = null;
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
                    if ("new_value".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (str3 != null) {
                        teamProfileChangeDefaultLanguageDetails = new TeamProfileChangeDefaultLanguageDetails(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamProfileChangeDefaultLanguageDetails, teamProfileChangeDefaultLanguageDetails.toStringMultiline());
                        return teamProfileChangeDefaultLanguageDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamProfileChangeDefaultLanguageDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamProfileChangeDefaultLanguageDetails teamProfileChangeDefaultLanguageDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            zw1.m10459(StoneSerializers.string(), teamProfileChangeDefaultLanguageDetails.newValue, w51Var, "previous_value").serialize((StoneSerializer) teamProfileChangeDefaultLanguageDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamProfileChangeDefaultLanguageDetails(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        if (str.length() < 2) {
            jk.m6316("String 'newValue' is shorter than 2");
            throw null;
        }
        this.newValue = str;
        if (str2 == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        if (str2.length() >= 2) {
            this.previousValue = str2;
        } else {
            jk.m6316("String 'previousValue' is shorter than 2");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamProfileChangeDefaultLanguageDetails teamProfileChangeDefaultLanguageDetails;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.newValue) == (str2 = (teamProfileChangeDefaultLanguageDetails = (TeamProfileChangeDefaultLanguageDetails) obj).newValue) || str.equals(str2)) && ((str3 = this.previousValue) == (str4 = teamProfileChangeDefaultLanguageDetails.previousValue) || str3.equals(str4));
        }
        return true;
    }

    public String getNewValue() {
        return this.newValue;
    }

    public String getPreviousValue() {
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
