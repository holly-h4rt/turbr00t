package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.NonTeamMemberLogInfo;
import com.dropbox.core.v2.teamlog.TeamMemberLogInfo;
import com.dropbox.core.v2.teamlog.TrustedNonTeamMemberLogInfo;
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
public class UserLogInfo {
    protected final String accountId;
    protected final String displayName;
    protected final String email;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String accountId = null;
        protected String displayName = null;
        protected String email = null;

        public UserLogInfo build() {
            return new UserLogInfo(this.accountId, this.displayName, this.email);
        }

        public Builder withAccountId(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 40) {
                    str2 = str.length() > 40 ? "String 'accountId' is longer than 40" : "String 'accountId' is shorter than 40";
                }
                jk.m6316(str2);
                return null;
            }
            this.accountId = str;
            return this;
        }

        public Builder withDisplayName(String str) {
            this.displayName = str;
            return this;
        }

        public Builder withEmail(String str) {
            if (str == null || str.length() <= 255) {
                this.email = str;
                return this;
            }
            jk.m6316("String 'email' is longer than 255");
            return null;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<UserLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("".equals(r1) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public UserLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            UserLogInfo deserialize;
            UserLogInfo userLogInfo = null;
            String str2 = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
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
                userLogInfo = new UserLogInfo(str2, str3, str4);
            } else {
                if ("".equals(str)) {
                    deserialize = INSTANCE.deserialize(f61Var, true);
                } else if ("team_member".equals(str)) {
                    deserialize = TeamMemberLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                } else if ("trusted_non_team_member".equals(str)) {
                    deserialize = TrustedNonTeamMemberLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                } else {
                    if (!"non_team_member".equals(str)) {
                        hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                        return userLogInfo;
                    }
                    deserialize = NonTeamMemberLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                }
                userLogInfo = deserialize;
            }
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(userLogInfo, userLogInfo.toStringMultiline());
            return userLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserLogInfo userLogInfo, w51 w51Var, boolean z) {
            if (userLogInfo instanceof TeamMemberLogInfo) {
                TeamMemberLogInfo.Serializer.INSTANCE.serialize((TeamMemberLogInfo) userLogInfo, w51Var, z);
                return;
            }
            if (userLogInfo instanceof TrustedNonTeamMemberLogInfo) {
                TrustedNonTeamMemberLogInfo.Serializer.INSTANCE.serialize((TrustedNonTeamMemberLogInfo) userLogInfo, w51Var, z);
                return;
            }
            if (userLogInfo instanceof NonTeamMemberLogInfo) {
                NonTeamMemberLogInfo.Serializer.INSTANCE.serialize((NonTeamMemberLogInfo) userLogInfo, w51Var, z);
                return;
            }
            if (!z) {
                w51Var.mo5816();
            }
            if (userLogInfo.accountId != null) {
                zw1.m10447("account_id", w51Var).serialize((StoneSerializer) userLogInfo.accountId, w51Var);
            }
            if (userLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) userLogInfo.displayName, w51Var);
            }
            if (userLogInfo.email != null) {
                zw1.m10447(Scopes.EMAIL, w51Var).serialize((StoneSerializer) userLogInfo.email, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserLogInfo() {
        this(null, null, null);
    }

    public UserLogInfo(String str, String str2, String str3) {
        if (str != null) {
            if (str.length() < 40) {
                jk.m6316("String 'accountId' is shorter than 40");
                throw null;
            }
            if (str.length() > 40) {
                jk.m6316("String 'accountId' is longer than 40");
                throw null;
            }
        }
        this.accountId = str;
        this.displayName = str2;
        if (str3 == null || str3.length() <= 255) {
            this.email = str3;
        } else {
            jk.m6316("String 'email' is longer than 255");
            throw null;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        UserLogInfo userLogInfo;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.accountId) == (str2 = (userLogInfo = (UserLogInfo) obj).accountId) || (str != null && str.equals(str2))) && ((str3 = this.displayName) == (str4 = userLogInfo.displayName) || (str3 != null && str3.equals(str4))))) {
            String str5 = this.email;
            String str6 = userLogInfo.email;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getEmail() {
        return this.email;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accountId, this.displayName, this.email});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
