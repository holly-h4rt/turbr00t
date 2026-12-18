package com.dropbox.core.v2.users;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.common.RootInfo;
import com.dropbox.core.v2.users.FullTeam;
import com.dropbox.core.v2.users.Name;
import com.dropbox.core.v2.userscommon.AccountType;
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
public class FullAccount extends Account {
    protected final AccountType accountType;
    protected final String country;
    protected final boolean isPaired;
    protected final String locale;
    protected final String referralLink;
    protected final RootInfo rootInfo;
    protected final FullTeam team;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final String accountId;
        protected final AccountType accountType;
        protected String country;
        protected final boolean disabled;
        protected final String email;
        protected final boolean emailVerified;
        protected final boolean isPaired;
        protected final String locale;
        protected final Name name;
        protected String profilePhotoUrl;
        protected final String referralLink;
        protected final RootInfo rootInfo;
        protected FullTeam team;
        protected String teamMemberId;

        public Builder(String str, Name name, String str2, boolean z, boolean z2, String str3, String str4, boolean z3, AccountType accountType, RootInfo rootInfo) {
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
            if (str3 == null) {
                jk.m6316("Required value for 'locale' is null");
                throw null;
            }
            if (str3.length() < 2) {
                jk.m6316("String 'locale' is shorter than 2");
                throw null;
            }
            this.locale = str3;
            if (str4 == null) {
                jk.m6316("Required value for 'referralLink' is null");
                throw null;
            }
            this.referralLink = str4;
            this.isPaired = z3;
            if (accountType == null) {
                jk.m6316("Required value for 'accountType' is null");
                throw null;
            }
            this.accountType = accountType;
            if (rootInfo == null) {
                jk.m6316("Required value for 'rootInfo' is null");
                throw null;
            }
            this.rootInfo = rootInfo;
            this.profilePhotoUrl = null;
            this.country = null;
            this.team = null;
            this.teamMemberId = null;
        }

        public FullAccount build() {
            return new FullAccount(this.accountId, this.name, this.email, this.emailVerified, this.disabled, this.locale, this.referralLink, this.isPaired, this.accountType, this.rootInfo, this.profilePhotoUrl, this.country, this.team, this.teamMemberId);
        }

        public Builder withCountry(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 2) {
                    str2 = str.length() > 2 ? "String 'country' is longer than 2" : "String 'country' is shorter than 2";
                }
                jk.m6316(str2);
                return null;
            }
            this.country = str;
            return this;
        }

        public Builder withProfilePhotoUrl(String str) {
            this.profilePhotoUrl = str;
            return this;
        }

        public Builder withTeam(FullTeam fullTeam) {
            this.team = fullTeam;
            return this;
        }

        public Builder withTeamMemberId(String str) {
            this.teamMemberId = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FullAccount> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FullAccount deserialize(f61 f61Var, boolean z) {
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
                AccountType accountType = null;
                RootInfo rootInfo = null;
                String str6 = null;
                String str7 = null;
                FullTeam fullTeam = null;
                String str8 = null;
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
                    } else if ("locale".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("referral_link".equals(mo4081)) {
                        str5 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("is_paired".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("account_type".equals(mo4081)) {
                        accountType = AccountType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("root_info".equals(mo4081)) {
                        rootInfo = RootInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("profile_photo_url".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("country".equals(mo4081)) {
                        str7 = (String) zw1.m10448(f61Var);
                    } else if ("team".equals(mo4081)) {
                        fullTeam = (FullTeam) StoneSerializers.nullableStruct(FullTeam.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("team_member_id".equals(mo4081)) {
                        str8 = (String) zw1.m10448(f61Var);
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
                } else if (str4 == null) {
                    m5288 = "Required field \"locale\" missing.";
                } else if (str5 == null) {
                    m5288 = "Required field \"referral_link\" missing.";
                } else if (bool3 == null) {
                    m5288 = "Required field \"is_paired\" missing.";
                } else if (accountType == null) {
                    m5288 = "Required field \"account_type\" missing.";
                } else {
                    if (rootInfo != null) {
                        FullAccount fullAccount = new FullAccount(str2, name, str3, bool.booleanValue(), bool2.booleanValue(), str4, str5, bool3.booleanValue(), accountType, rootInfo, str6, str7, fullTeam, str8);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fullAccount, fullAccount.toStringMultiline());
                        return fullAccount;
                    }
                    m5288 = "Required field \"root_info\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FullAccount fullAccount, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("account_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) fullAccount.accountId, w51Var);
            w51Var.mo5803("name");
            Name.Serializer.INSTANCE.serialize((Name.Serializer) fullAccount.name, w51Var);
            w51Var.mo5803(Scopes.EMAIL);
            vs1.m9744(fullAccount.emailVerified, zw1.m10443(StoneSerializers.string(), fullAccount.email, w51Var, "email_verified"), w51Var, "disabled").serialize((StoneSerializer) Boolean.valueOf(fullAccount.disabled), w51Var);
            w51Var.mo5803("locale");
            zw1.m10443(zw1.m10459(StoneSerializers.string(), fullAccount.locale, w51Var, "referral_link"), fullAccount.referralLink, w51Var, "is_paired").serialize((StoneSerializer) Boolean.valueOf(fullAccount.isPaired), w51Var);
            w51Var.mo5803("account_type");
            AccountType.Serializer.INSTANCE.serialize(fullAccount.accountType, w51Var);
            w51Var.mo5803("root_info");
            RootInfo.Serializer.INSTANCE.serialize((RootInfo.Serializer) fullAccount.rootInfo, w51Var);
            if (fullAccount.profilePhotoUrl != null) {
                zw1.m10447("profile_photo_url", w51Var).serialize((StoneSerializer) fullAccount.profilePhotoUrl, w51Var);
            }
            if (fullAccount.country != null) {
                zw1.m10447("country", w51Var).serialize((StoneSerializer) fullAccount.country, w51Var);
            }
            if (fullAccount.team != null) {
                w51Var.mo5803("team");
                StoneSerializers.nullableStruct(FullTeam.Serializer.INSTANCE).serialize((StructSerializer) fullAccount.team, w51Var);
            }
            if (fullAccount.teamMemberId != null) {
                zw1.m10447("team_member_id", w51Var).serialize((StoneSerializer) fullAccount.teamMemberId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FullAccount(String str, Name name, String str2, boolean z, boolean z2, String str3, String str4, boolean z3, AccountType accountType, RootInfo rootInfo) {
        this(str, name, str2, z, z2, str3, str4, z3, accountType, rootInfo, null, null, null, null);
    }

    public FullAccount(String str, Name name, String str2, boolean z, boolean z2, String str3, String str4, boolean z3, AccountType accountType, RootInfo rootInfo, String str5, String str6, FullTeam fullTeam, String str7) {
        super(str, name, str2, z, z2, str5);
        if (str6 != null) {
            if (str6.length() < 2) {
                jk.m6316("String 'country' is shorter than 2");
                throw null;
            }
            if (str6.length() > 2) {
                jk.m6316("String 'country' is longer than 2");
                throw null;
            }
        }
        this.country = str6;
        if (str3 == null) {
            jk.m6316("Required value for 'locale' is null");
            throw null;
        }
        if (str3.length() < 2) {
            jk.m6316("String 'locale' is shorter than 2");
            throw null;
        }
        this.locale = str3;
        if (str4 == null) {
            jk.m6316("Required value for 'referralLink' is null");
            throw null;
        }
        this.referralLink = str4;
        this.team = fullTeam;
        this.teamMemberId = str7;
        this.isPaired = z3;
        if (accountType == null) {
            jk.m6316("Required value for 'accountType' is null");
            throw null;
        }
        this.accountType = accountType;
        if (rootInfo != null) {
            this.rootInfo = rootInfo;
        } else {
            jk.m6316("Required value for 'rootInfo' is null");
            throw null;
        }
    }

    public static Builder newBuilder(String str, Name name, String str2, boolean z, boolean z2, String str3, String str4, boolean z3, AccountType accountType, RootInfo rootInfo) {
        return new Builder(str, name, str2, z, z2, str3, str4, z3, accountType, rootInfo);
    }

    @Override // com.dropbox.core.v2.users.Account
    public boolean equals(Object obj) {
        FullAccount fullAccount;
        String str;
        String str2;
        Name name;
        Name name2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        AccountType accountType;
        AccountType accountType2;
        RootInfo rootInfo;
        RootInfo rootInfo2;
        String str9;
        String str10;
        String str11;
        String str12;
        FullTeam fullTeam;
        FullTeam fullTeam2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.accountId) == (str2 = (fullAccount = (FullAccount) obj).accountId) || str.equals(str2)) && (((name = this.name) == (name2 = fullAccount.name) || name.equals(name2)) && (((str3 = this.email) == (str4 = fullAccount.email) || str3.equals(str4)) && this.emailVerified == fullAccount.emailVerified && this.disabled == fullAccount.disabled && (((str5 = this.locale) == (str6 = fullAccount.locale) || str5.equals(str6)) && (((str7 = this.referralLink) == (str8 = fullAccount.referralLink) || str7.equals(str8)) && this.isPaired == fullAccount.isPaired && (((accountType = this.accountType) == (accountType2 = fullAccount.accountType) || accountType.equals(accountType2)) && (((rootInfo = this.rootInfo) == (rootInfo2 = fullAccount.rootInfo) || rootInfo.equals(rootInfo2)) && (((str9 = this.profilePhotoUrl) == (str10 = fullAccount.profilePhotoUrl) || (str9 != null && str9.equals(str10))) && (((str11 = this.country) == (str12 = fullAccount.country) || (str11 != null && str11.equals(str12))) && ((fullTeam = this.team) == (fullTeam2 = fullAccount.team) || (fullTeam != null && fullTeam.equals(fullTeam2))))))))))))) {
            String str13 = this.teamMemberId;
            String str14 = fullAccount.teamMemberId;
            if (str13 == str14) {
                return true;
            }
            if (str13 != null && str13.equals(str14)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.users.Account
    public String getAccountId() {
        return this.accountId;
    }

    public AccountType getAccountType() {
        return this.accountType;
    }

    public String getCountry() {
        return this.country;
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

    public boolean getIsPaired() {
        return this.isPaired;
    }

    public String getLocale() {
        return this.locale;
    }

    @Override // com.dropbox.core.v2.users.Account
    public Name getName() {
        return this.name;
    }

    @Override // com.dropbox.core.v2.users.Account
    public String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    public String getReferralLink() {
        return this.referralLink;
    }

    public RootInfo getRootInfo() {
        return this.rootInfo;
    }

    public FullTeam getTeam() {
        return this.team;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    @Override // com.dropbox.core.v2.users.Account
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.country, this.locale, this.referralLink, this.team, this.teamMemberId, Boolean.valueOf(this.isPaired), this.accountType, this.rootInfo});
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
