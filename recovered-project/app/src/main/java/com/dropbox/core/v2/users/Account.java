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
public class Account {
    protected final String accountId;
    protected final boolean disabled;
    protected final String email;
    protected final boolean emailVerified;
    protected final Name name;
    protected final String profilePhotoUrl;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<Account> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public Account deserialize(f61 f61Var, boolean z) {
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
                String str4 = null;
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
                    } else if ("profile_photo_url".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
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
                } else {
                    if (bool2 != null) {
                        Account account = new Account(str2, name, str3, bool.booleanValue(), bool2.booleanValue(), str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(account, account.toStringMultiline());
                        return account;
                    }
                    m5288 = "Required field \"disabled\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(Account account, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("account_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) account.accountId, w51Var);
            w51Var.mo5803("name");
            Name.Serializer.INSTANCE.serialize((Name.Serializer) account.name, w51Var);
            w51Var.mo5803(Scopes.EMAIL);
            vs1.m9744(account.emailVerified, zw1.m10443(StoneSerializers.string(), account.email, w51Var, "email_verified"), w51Var, "disabled").serialize((StoneSerializer) Boolean.valueOf(account.disabled), w51Var);
            if (account.profilePhotoUrl != null) {
                zw1.m10447("profile_photo_url", w51Var).serialize((StoneSerializer) account.profilePhotoUrl, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public Account(String str, Name name, String str2, boolean z, boolean z2) {
        this(str, name, str2, z, z2, null);
    }

    public Account(String str, Name name, String str2, boolean z, boolean z2, String str3) {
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
        this.profilePhotoUrl = str3;
        this.disabled = z2;
    }

    public boolean equals(Object obj) {
        Account account;
        String str;
        String str2;
        Name name;
        Name name2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.accountId) == (str2 = (account = (Account) obj).accountId) || str.equals(str2)) && (((name = this.name) == (name2 = account.name) || name.equals(name2)) && (((str3 = this.email) == (str4 = account.email) || str3.equals(str4)) && this.emailVerified == account.emailVerified && this.disabled == account.disabled)))) {
            String str5 = this.profilePhotoUrl;
            String str6 = account.profilePhotoUrl;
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

    public boolean getDisabled() {
        return this.disabled;
    }

    public String getEmail() {
        return this.email;
    }

    public boolean getEmailVerified() {
        return this.emailVerified;
    }

    public Name getName() {
        return this.name;
    }

    public String getProfilePhotoUrl() {
        return this.profilePhotoUrl;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.accountId, this.name, this.email, Boolean.valueOf(this.emailVerified), this.profilePhotoUrl, Boolean.valueOf(this.disabled)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
