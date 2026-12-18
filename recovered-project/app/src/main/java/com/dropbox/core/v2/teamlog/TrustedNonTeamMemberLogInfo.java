package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamLogInfo;
import com.dropbox.core.v2.teamlog.TrustedNonTeamMemberType;
import com.dropbox.core.v2.teamlog.UserLogInfo;
import com.google.android.gms.common.Scopes;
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
public class TrustedNonTeamMemberLogInfo extends UserLogInfo {
    protected final TeamLogInfo team;
    protected final TrustedNonTeamMemberType trustedNonTeamMemberType;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends UserLogInfo.Builder {
        protected TeamLogInfo team;
        protected final TrustedNonTeamMemberType trustedNonTeamMemberType;

        public Builder(TrustedNonTeamMemberType trustedNonTeamMemberType) {
            if (trustedNonTeamMemberType == null) {
                jk.m6316("Required value for 'trustedNonTeamMemberType' is null");
                throw null;
            }
            this.trustedNonTeamMemberType = trustedNonTeamMemberType;
            this.team = null;
        }

        @Override // com.dropbox.core.v2.teamlog.UserLogInfo.Builder
        public TrustedNonTeamMemberLogInfo build() {
            return new TrustedNonTeamMemberLogInfo(this.trustedNonTeamMemberType, this.accountId, this.displayName, this.email, this.team);
        }

        @Override // com.dropbox.core.v2.teamlog.UserLogInfo.Builder
        public Builder withAccountId(String str) {
            super.withAccountId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.teamlog.UserLogInfo.Builder
        public Builder withDisplayName(String str) {
            super.withDisplayName(str);
            return this;
        }

        @Override // com.dropbox.core.v2.teamlog.UserLogInfo.Builder
        public Builder withEmail(String str) {
            super.withEmail(str);
            return this;
        }

        public Builder withTeam(TeamLogInfo teamLogInfo) {
            this.team = teamLogInfo;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TrustedNonTeamMemberLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("trusted_non_team_member".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public TrustedNonTeamMemberLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                TrustedNonTeamMemberType trustedNonTeamMemberType = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                TeamLogInfo teamLogInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("trusted_non_team_member_type".equals(mo4081)) {
                        trustedNonTeamMemberType = TrustedNonTeamMemberType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("account_id".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("display_name".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if (Scopes.EMAIL.equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("team".equals(mo4081)) {
                        teamLogInfo = (TeamLogInfo) StoneSerializers.nullableStruct(TeamLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (trustedNonTeamMemberType != null) {
                    TrustedNonTeamMemberLogInfo trustedNonTeamMemberLogInfo = new TrustedNonTeamMemberLogInfo(trustedNonTeamMemberType, str2, str3, str4, teamLogInfo);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(trustedNonTeamMemberLogInfo, trustedNonTeamMemberLogInfo.toStringMultiline());
                    return trustedNonTeamMemberLogInfo;
                }
                m5288 = "Required field \"trusted_non_team_member_type\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TrustedNonTeamMemberLogInfo trustedNonTeamMemberLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("trusted_non_team_member", w51Var);
            w51Var.mo5803("trusted_non_team_member_type");
            TrustedNonTeamMemberType.Serializer.INSTANCE.serialize(trustedNonTeamMemberLogInfo.trustedNonTeamMemberType, w51Var);
            if (trustedNonTeamMemberLogInfo.accountId != null) {
                zw1.m10447("account_id", w51Var).serialize((StoneSerializer) trustedNonTeamMemberLogInfo.accountId, w51Var);
            }
            if (trustedNonTeamMemberLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) trustedNonTeamMemberLogInfo.displayName, w51Var);
            }
            if (trustedNonTeamMemberLogInfo.email != null) {
                zw1.m10447(Scopes.EMAIL, w51Var).serialize((StoneSerializer) trustedNonTeamMemberLogInfo.email, w51Var);
            }
            if (trustedNonTeamMemberLogInfo.team != null) {
                w51Var.mo5803("team");
                StoneSerializers.nullableStruct(TeamLogInfo.Serializer.INSTANCE).serialize((StructSerializer) trustedNonTeamMemberLogInfo.team, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TrustedNonTeamMemberLogInfo(TrustedNonTeamMemberType trustedNonTeamMemberType) {
        this(trustedNonTeamMemberType, null, null, null, null);
    }

    public TrustedNonTeamMemberLogInfo(TrustedNonTeamMemberType trustedNonTeamMemberType, String str, String str2, String str3, TeamLogInfo teamLogInfo) {
        super(str, str2, str3);
        if (trustedNonTeamMemberType == null) {
            jk.m6316("Required value for 'trustedNonTeamMemberType' is null");
            throw null;
        }
        this.trustedNonTeamMemberType = trustedNonTeamMemberType;
        this.team = teamLogInfo;
    }

    public static Builder newBuilder(TrustedNonTeamMemberType trustedNonTeamMemberType) {
        return new Builder(trustedNonTeamMemberType);
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public boolean equals(Object obj) {
        TrustedNonTeamMemberLogInfo trustedNonTeamMemberLogInfo;
        TrustedNonTeamMemberType trustedNonTeamMemberType;
        TrustedNonTeamMemberType trustedNonTeamMemberType2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((trustedNonTeamMemberType = this.trustedNonTeamMemberType) == (trustedNonTeamMemberType2 = (trustedNonTeamMemberLogInfo = (TrustedNonTeamMemberLogInfo) obj).trustedNonTeamMemberType) || trustedNonTeamMemberType.equals(trustedNonTeamMemberType2)) && (((str = this.accountId) == (str2 = trustedNonTeamMemberLogInfo.accountId) || (str != null && str.equals(str2))) && (((str3 = this.displayName) == (str4 = trustedNonTeamMemberLogInfo.displayName) || (str3 != null && str3.equals(str4))) && ((str5 = this.email) == (str6 = trustedNonTeamMemberLogInfo.email) || (str5 != null && str5.equals(str6))))))) {
            TeamLogInfo teamLogInfo = this.team;
            TeamLogInfo teamLogInfo2 = trustedNonTeamMemberLogInfo.team;
            if (teamLogInfo == teamLogInfo2) {
                return true;
            }
            if (teamLogInfo != null && teamLogInfo.equals(teamLogInfo2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public String getAccountId() {
        return this.accountId;
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public String getEmail() {
        return this.email;
    }

    public TeamLogInfo getTeam() {
        return this.team;
    }

    public TrustedNonTeamMemberType getTrustedNonTeamMemberType() {
        return this.trustedNonTeamMemberType;
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.trustedNonTeamMemberType, this.team});
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
