package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
/* loaded from: classes.dex */
public class UserInfo {
    protected final String accountId;
    protected final String displayName;
    protected final String email;
    protected final boolean sameTeam;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UserInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("account_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if (Scopes.EMAIL.equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("display_name".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("same_team".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("team_member_id".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"account_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"email\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"display_name\" missing.";
                } else {
                    if (bool != null) {
                        UserInfo userInfo = new UserInfo(str2, str3, str4, bool.booleanValue(), str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(userInfo, userInfo.toStringMultiline());
                        return userInfo;
                    }
                    m5288 = "Required field \"same_team\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserInfo userInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("account_id");
            zw1.m10443(zw1.m10459(zw1.m10459(StoneSerializers.string(), userInfo.accountId, w51Var, Scopes.EMAIL), userInfo.email, w51Var, "display_name"), userInfo.displayName, w51Var, "same_team").serialize((StoneSerializer) Boolean.valueOf(userInfo.sameTeam), w51Var);
            if (userInfo.teamMemberId != null) {
                zw1.m10447("team_member_id", w51Var).serialize((StoneSerializer) userInfo.teamMemberId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserInfo(String str, String str2, String str3, boolean z) {
        this(str, str2, str3, z, null);
    }

    public UserInfo(String str, String str2, String str3, boolean z, String str4) {
        if (str == null) {
            jk.m6316("Required value for 'accountId' is null");
            throw null;
        }
        if (str.length() < 40) {
            jk.m6316("String 'accountId' is shorter than 40");
            throw null;
        }
        if (str.length() > 40) {
            jk.m6316("String 'accountId' is longer than 40");
            throw null;
        }
        this.accountId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'email' is null");
            throw null;
        }
        this.email = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'displayName' is null");
            throw null;
        }
        this.displayName = str3;
        this.sameTeam = z;
        this.teamMemberId = str4;
    }

    public boolean equals(Object obj) {
        UserInfo userInfo;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.accountId) == (str2 = (userInfo = (UserInfo) obj).accountId) || str.equals(str2)) && (((str3 = this.email) == (str4 = userInfo.email) || str3.equals(str4)) && (((str5 = this.displayName) == (str6 = userInfo.displayName) || str5.equals(str6)) && this.sameTeam == userInfo.sameTeam)))) {
            String str7 = this.teamMemberId;
            String str8 = userInfo.teamMemberId;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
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

    public boolean getSameTeam() {
        return this.sameTeam;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accountId, this.email, this.displayName, Boolean.valueOf(this.sameTeam), this.teamMemberId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
