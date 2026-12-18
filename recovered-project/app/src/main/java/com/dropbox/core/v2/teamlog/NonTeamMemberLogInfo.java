package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.UserLogInfo;
import com.google.android.gms.common.Scopes;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class NonTeamMemberLogInfo extends UserLogInfo {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends UserLogInfo.Builder {
        @Override // com.dropbox.core.v2.teamlog.UserLogInfo.Builder
        public NonTeamMemberLogInfo build() {
            return new NonTeamMemberLogInfo(this.accountId, this.displayName, this.email);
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
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<NonTeamMemberLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("non_team_member".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public NonTeamMemberLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            String str3 = null;
            String str4 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("account_id".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("display_name".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else if (Scopes.EMAIL.equals(mo4081)) {
                    str4 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            NonTeamMemberLogInfo nonTeamMemberLogInfo = new NonTeamMemberLogInfo(str2, str3, str4);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(nonTeamMemberLogInfo, nonTeamMemberLogInfo.toStringMultiline());
            return nonTeamMemberLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(NonTeamMemberLogInfo nonTeamMemberLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("non_team_member", w51Var);
            if (nonTeamMemberLogInfo.accountId != null) {
                zw1.m10447("account_id", w51Var).serialize((StoneSerializer) nonTeamMemberLogInfo.accountId, w51Var);
            }
            if (nonTeamMemberLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) nonTeamMemberLogInfo.displayName, w51Var);
            }
            if (nonTeamMemberLogInfo.email != null) {
                zw1.m10447(Scopes.EMAIL, w51Var).serialize((StoneSerializer) nonTeamMemberLogInfo.email, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public NonTeamMemberLogInfo() {
        this(null, null, null);
    }

    public NonTeamMemberLogInfo(String str, String str2, String str3) {
        super(str, str2, str3);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public boolean equals(Object obj) {
        NonTeamMemberLogInfo nonTeamMemberLogInfo;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.accountId) == (str2 = (nonTeamMemberLogInfo = (NonTeamMemberLogInfo) obj).accountId) || (str != null && str.equals(str2))) && ((str3 = this.displayName) == (str4 = nonTeamMemberLogInfo.displayName) || (str3 != null && str3.equals(str4))))) {
            String str5 = this.email;
            String str6 = nonTeamMemberLogInfo.email;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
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

    @Override // com.dropbox.core.v2.teamlog.UserLogInfo
    public int hashCode() {
        return getClass().toString().hashCode();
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
