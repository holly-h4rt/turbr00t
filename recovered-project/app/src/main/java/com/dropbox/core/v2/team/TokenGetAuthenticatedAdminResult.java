package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.TeamMemberProfile;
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
/* loaded from: classes.dex */
public class TokenGetAuthenticatedAdminResult {
    protected final TeamMemberProfile adminProfile;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TokenGetAuthenticatedAdminResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TokenGetAuthenticatedAdminResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TokenGetAuthenticatedAdminResult tokenGetAuthenticatedAdminResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TeamMemberProfile teamMemberProfile = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("admin_profile", f61Var)) {
                        teamMemberProfile = TeamMemberProfile.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (teamMemberProfile != null) {
                    tokenGetAuthenticatedAdminResult = new TokenGetAuthenticatedAdminResult(teamMemberProfile);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(tokenGetAuthenticatedAdminResult, tokenGetAuthenticatedAdminResult.toStringMultiline());
                    return tokenGetAuthenticatedAdminResult;
                }
                m5288 = "Required field \"admin_profile\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return tokenGetAuthenticatedAdminResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TokenGetAuthenticatedAdminResult tokenGetAuthenticatedAdminResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("admin_profile");
            TeamMemberProfile.Serializer.INSTANCE.serialize((TeamMemberProfile.Serializer) tokenGetAuthenticatedAdminResult.adminProfile, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TokenGetAuthenticatedAdminResult(TeamMemberProfile teamMemberProfile) {
        if (teamMemberProfile != null) {
            this.adminProfile = teamMemberProfile;
        } else {
            jk.m6316("Required value for 'adminProfile' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMemberProfile teamMemberProfile;
        TeamMemberProfile teamMemberProfile2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((teamMemberProfile = this.adminProfile) == (teamMemberProfile2 = ((TokenGetAuthenticatedAdminResult) obj).adminProfile) || teamMemberProfile.equals(teamMemberProfile2));
        }
        return true;
    }

    public TeamMemberProfile getAdminProfile() {
        return this.adminProfile;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.adminProfile});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
