package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GuestAdminSignedOutViaTrustedTeamsDetails {
    protected final String teamName;
    protected final String trustedTeamName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String teamName = null;
        protected String trustedTeamName = null;

        public GuestAdminSignedOutViaTrustedTeamsDetails build() {
            return new GuestAdminSignedOutViaTrustedTeamsDetails(this.teamName, this.trustedTeamName);
        }

        public Builder withTeamName(String str) {
            this.teamName = str;
            return this;
        }

        public Builder withTrustedTeamName(String str) {
            this.trustedTeamName = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GuestAdminSignedOutViaTrustedTeamsDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GuestAdminSignedOutViaTrustedTeamsDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            String str3 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("team_name".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("trusted_team_name".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            GuestAdminSignedOutViaTrustedTeamsDetails guestAdminSignedOutViaTrustedTeamsDetails = new GuestAdminSignedOutViaTrustedTeamsDetails(str2, str3);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(guestAdminSignedOutViaTrustedTeamsDetails, guestAdminSignedOutViaTrustedTeamsDetails.toStringMultiline());
            return guestAdminSignedOutViaTrustedTeamsDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GuestAdminSignedOutViaTrustedTeamsDetails guestAdminSignedOutViaTrustedTeamsDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (guestAdminSignedOutViaTrustedTeamsDetails.teamName != null) {
                zw1.m10447("team_name", w51Var).serialize((StoneSerializer) guestAdminSignedOutViaTrustedTeamsDetails.teamName, w51Var);
            }
            if (guestAdminSignedOutViaTrustedTeamsDetails.trustedTeamName != null) {
                zw1.m10447("trusted_team_name", w51Var).serialize((StoneSerializer) guestAdminSignedOutViaTrustedTeamsDetails.trustedTeamName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GuestAdminSignedOutViaTrustedTeamsDetails() {
        this(null, null);
    }

    public GuestAdminSignedOutViaTrustedTeamsDetails(String str, String str2) {
        this.teamName = str;
        this.trustedTeamName = str2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        GuestAdminSignedOutViaTrustedTeamsDetails guestAdminSignedOutViaTrustedTeamsDetails;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.teamName) == (str2 = (guestAdminSignedOutViaTrustedTeamsDetails = (GuestAdminSignedOutViaTrustedTeamsDetails) obj).teamName) || (str != null && str.equals(str2)))) {
            String str3 = this.trustedTeamName;
            String str4 = guestAdminSignedOutViaTrustedTeamsDetails.trustedTeamName;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public String getTeamName() {
        return this.teamName;
    }

    public String getTrustedTeamName() {
        return this.trustedTeamName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamName, this.trustedTeamName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
