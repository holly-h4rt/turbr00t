package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TeamLogInfo;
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
public class TeamMemberLogInfo extends UserLogInfo {
    protected final String memberExternalId;
    protected final TeamLogInfo team;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends UserLogInfo.Builder {
        protected String teamMemberId = null;
        protected String memberExternalId = null;
        protected TeamLogInfo team = null;

        @Override // com.dropbox.core.v2.teamlog.UserLogInfo.Builder
        public TeamMemberLogInfo build() {
            return new TeamMemberLogInfo(this.accountId, this.displayName, this.email, this.teamMemberId, this.memberExternalId, this.team);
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

        public Builder withMemberExternalId(String str) {
            if (str == null || str.length() <= 64) {
                this.memberExternalId = str;
                return this;
            }
            jk.m6316("String 'memberExternalId' is longer than 64");
            return null;
        }

        public Builder withTeam(TeamLogInfo teamLogInfo) {
            this.team = teamLogInfo;
            return this;
        }

        public Builder withTeamMemberId(String str) {
            this.teamMemberId = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TeamMemberLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("team_member".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public TeamMemberLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            TeamLogInfo teamLogInfo = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("account_id".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("display_name".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else if (Scopes.EMAIL.equals(mo4081)) {
                    str4 = (String) zw1.m10448(f61Var);
                } else if ("team_member_id".equals(mo4081)) {
                    str5 = (String) zw1.m10448(f61Var);
                } else if ("member_external_id".equals(mo4081)) {
                    str6 = (String) zw1.m10448(f61Var);
                } else if ("team".equals(mo4081)) {
                    teamLogInfo = (TeamLogInfo) StoneSerializers.nullableStruct(TeamLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            TeamMemberLogInfo teamMemberLogInfo = new TeamMemberLogInfo(str2, str3, str4, str5, str6, teamLogInfo);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(teamMemberLogInfo, teamMemberLogInfo.toStringMultiline());
            return teamMemberLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMemberLogInfo teamMemberLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("team_member", w51Var);
            if (teamMemberLogInfo.accountId != null) {
                zw1.m10447("account_id", w51Var).serialize((StoneSerializer) teamMemberLogInfo.accountId, w51Var);
            }
            if (teamMemberLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) teamMemberLogInfo.displayName, w51Var);
            }
            if (teamMemberLogInfo.email != null) {
                zw1.m10447(Scopes.EMAIL, w51Var).serialize((StoneSerializer) teamMemberLogInfo.email, w51Var);
            }
            if (teamMemberLogInfo.teamMemberId != null) {
                zw1.m10447("team_member_id", w51Var).serialize((StoneSerializer) teamMemberLogInfo.teamMemberId, w51Var);
            }
            if (teamMemberLogInfo.memberExternalId != null) {
                zw1.m10447("member_external_id", w51Var).serialize((StoneSerializer) teamMemberLogInfo.memberExternalId, w51Var);
            }
            if (teamMemberLogInfo.team != null) {
                w51Var.mo5803("team");
                StoneSerializers.nullableStruct(TeamLogInfo.Serializer.INSTANCE).serialize((StructSerializer) teamMemberLogInfo.team, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMemberLogInfo() {
        this(null, null, null, null, null, null);
    }

    public TeamMemberLogInfo(String str, String str2, String str3, String str4, String str5, TeamLogInfo teamLogInfo) {
        super(str, str2, str3);
        this.teamMemberId = str4;
        if (str5 != null && str5.length() > 64) {
            jk.m6316("String 'memberExternalId' is longer than 64");
            throw null;
        }
        this.memberExternalId = str5;
        this.team = teamLogInfo;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public boolean equals(Object obj) {
        TeamMemberLogInfo teamMemberLogInfo;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.accountId) == (str2 = (teamMemberLogInfo = (TeamMemberLogInfo) obj).accountId) || (str != null && str.equals(str2))) && (((str3 = this.displayName) == (str4 = teamMemberLogInfo.displayName) || (str3 != null && str3.equals(str4))) && (((str5 = this.email) == (str6 = teamMemberLogInfo.email) || (str5 != null && str5.equals(str6))) && (((str7 = this.teamMemberId) == (str8 = teamMemberLogInfo.teamMemberId) || (str7 != null && str7.equals(str8))) && ((str9 = this.memberExternalId) == (str10 = teamMemberLogInfo.memberExternalId) || (str9 != null && str9.equals(str10)))))))) {
            TeamLogInfo teamLogInfo = this.team;
            TeamLogInfo teamLogInfo2 = teamMemberLogInfo.team;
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

    public String getMemberExternalId() {
        return this.memberExternalId;
    }

    public TeamLogInfo getTeam() {
        return this.team;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.teamMemberId, this.memberExternalId, this.team});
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
