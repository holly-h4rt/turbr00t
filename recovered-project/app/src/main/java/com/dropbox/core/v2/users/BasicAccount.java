package com.dropbox.core.v2.users;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.users.Name;
import com.google.android.gms.common.Scopes;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class BasicAccount extends Account {
    protected final boolean isTeammate;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final String accountId;
        protected final boolean disabled;
        protected final String email;
        protected final boolean emailVerified;
        protected final boolean isTeammate;
        protected final Name name;
        protected String profilePhotoUrl;
        protected String teamMemberId;

        public Builder(String str, Name name, String str2, boolean z, boolean z2, boolean z3) {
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
            if (name == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            this.name = name;
            if (str2 == null) {
                jk.m6316("Required value for 'email' is null");
                throw null;
            }
            this.email = str2;
            this.emailVerified = z;
            this.disabled = z2;
            this.isTeammate = z3;
            this.profilePhotoUrl = null;
            this.teamMemberId = null;
        }

        public BasicAccount build() {
            return new BasicAccount(this.accountId, this.name, this.email, this.emailVerified, this.disabled, this.isTeammate, this.profilePhotoUrl, this.teamMemberId);
        }

        public Builder withProfilePhotoUrl(String str) {
            this.profilePhotoUrl = str;
            return this;
        }

        public Builder withTeamMemberId(String str) {
            this.teamMemberId = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<BasicAccount> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public BasicAccount deserialize(f61 f61Var, boolean z) {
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
                Name name = null;
                String str3 = null;
                Boolean bool2 = null;
                Boolean bool3 = null;
                String str4 = null;
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("account_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        name = Name.Serializer.INSTANCE.deserialize(f61Var);
                    } else if (Scopes.EMAIL.equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("email_verified".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("disabled".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("is_teammate".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("profile_photo_url".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("team_member_id".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"account_id\" missing.";
                } else if (name == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"email\" missing.";
                } else if (bool == null) {
                    m5288 = "Required field \"email_verified\" missing.";
                } else if (bool2 == null) {
                    m5288 = "Required field \"disabled\" missing.";
                } else {
                    if (bool3 != null) {
                        BasicAccount basicAccount = new BasicAccount(str2, name, str3, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), str4, str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(basicAccount, basicAccount.toStringMultiline());
                        return basicAccount;
                    }
                    m5288 = "Required field \"is_teammate\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(BasicAccount basicAccount, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("account_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) basicAccount.accountId, w51Var);
            w51Var.mo5803("name");
            Name.Serializer.INSTANCE.serialize((Name.Serializer) basicAccount.name, w51Var);
            w51Var.mo5803(Scopes.EMAIL);
            vs1.m9744(basicAccount.disabled, vs1.m9744(basicAccount.emailVerified, zw1.m10443(StoneSerializers.string(), basicAccount.email, w51Var, "email_verified"), w51Var, "disabled"), w51Var, "is_teammate").serialize((StoneSerializer) Boolean.valueOf(basicAccount.isTeammate), w51Var);
            if (basicAccount.profilePhotoUrl != null) {
                zw1.m10447("profile_photo_url", w51Var).serialize((StoneSerializer) basicAccount.profilePhotoUrl, w51Var);
            }
            if (basicAccount.teamMemberId != null) {
                zw1.m10447("team_member_id", w51Var).serialize((StoneSerializer) basicAccount.teamMemberId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public BasicAccount(String str, Name name, String str2, boolean z, boolean z2, boolean z3) {
        this(str, name, str2, z, z2, z3, null, null);
    }

    public BasicAccount(String str, Name name, String str2, boolean z, boolean z2, boolean z3, String str3, String str4) {
        super(str, name, str2, z, z2, str3);
        this.isTeammate = z3;
        this.teamMemberId = str4;
    }

    public static Builder newBuilder(String str, Name name, String str2, boolean z, boolean z2, boolean z3) {
        return new Builder(str, name, str2, z, z2, z3);
    }

    @Override // com.dropbox.core.v2.users.Account
    public boolean equals(Object obj) {
        BasicAccount basicAccount;
        String str;
        String str2;
        Name name;
        Name name2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.accountId) == (str2 = (basicAccount = (BasicAccount) obj).accountId) || str.equals(str2)) && (((name = this.name) == (name2 = basicAccount.name) || name.equals(name2)) && (((str3 = this.email) == (str4 = basicAccount.email) || str3.equals(str4)) && this.emailVerified == basicAccount.emailVerified && this.disabled == basicAccount.disabled && this.isTeammate == basicAccount.isTeammate && ((str5 = this.profilePhotoUrl) == (str6 = basicAccount.profilePhotoUrl) || (str5 != null && str5.equals(str6))))))) {
            String str7 = this.teamMemberId;
            String str8 = basicAccount.teamMemberId;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.users.Account
    public String getAccountId() {
        return this.accountId;
    }

    @Override // com.dropbox.core.v2.users.Account
    public boolean getDisabled() {
        return this.disabled;
    }

    @Override // com.dropbox.core.v2.users.Account
    public String getEmail() {
        return this.email;
    }

    @Override // com.dropbox.core.v2.users.Account
    public boolean getEmailVerified() {
        return this.emailVerified;
    }

    public boolean getIsTeammate() {
        return this.isTeammate;
    }

    @Override // com.dropbox.core.v2.users.Account
    public Name getName() {
        return this.name;
    }

    @Override // com.dropbox.core.v2.users.Account
    public String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    @Override // com.dropbox.core.v2.users.Account
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{Boolean.valueOf(this.isTeammate), this.teamMemberId});
    }

    @Override // com.dropbox.core.v2.users.Account
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.users.Account
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
