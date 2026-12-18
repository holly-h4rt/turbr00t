package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MemberAddArgBase {
    protected final Boolean isDirectoryRestricted;
    protected final String memberEmail;
    protected final String memberExternalId;
    protected final String memberGivenName;
    protected final String memberPersistentId;
    protected final String memberSurname;
    protected final boolean sendWelcomeEmail;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected Boolean isDirectoryRestricted;
        protected final String memberEmail;
        protected String memberExternalId;
        protected String memberGivenName;
        protected String memberPersistentId;
        protected String memberSurname;
        protected boolean sendWelcomeEmail;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'memberEmail' is null");
                throw null;
            }
            if (str.length() > 255) {
                jk.m6316("String 'memberEmail' is longer than 255");
                throw null;
            }
            if (!Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                jk.m6316("String 'memberEmail' does not match pattern");
                throw null;
            }
            this.memberEmail = str;
            this.memberGivenName = null;
            this.memberSurname = null;
            this.memberExternalId = null;
            this.memberPersistentId = null;
            this.sendWelcomeEmail = true;
            this.isDirectoryRestricted = null;
        }

        public MemberAddArgBase build() {
            return new MemberAddArgBase(this.memberEmail, this.memberGivenName, this.memberSurname, this.memberExternalId, this.memberPersistentId, this.sendWelcomeEmail, this.isDirectoryRestricted);
        }

        public Builder withIsDirectoryRestricted(Boolean bool) {
            this.isDirectoryRestricted = bool;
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

        public Builder withMemberGivenName(String str) {
            String str2;
            if (str != null) {
                if (str.length() <= 100) {
                    str2 = Pattern.matches("[^/:?*<>\"|]*", str) ? "String 'memberGivenName' is longer than 100" : "String 'memberGivenName' does not match pattern";
                }
                jk.m6316(str2);
                return null;
            }
            this.memberGivenName = str;
            return this;
        }

        public Builder withMemberPersistentId(String str) {
            this.memberPersistentId = str;
            return this;
        }

        public Builder withMemberSurname(String str) {
            String str2;
            if (str != null) {
                if (str.length() <= 100) {
                    str2 = Pattern.matches("[^/:?*<>\"|]*", str) ? "String 'memberSurname' is longer than 100" : "String 'memberSurname' does not match pattern";
                }
                jk.m6316(str2);
                return null;
            }
            this.memberSurname = str;
            return this;
        }

        public Builder withSendWelcomeEmail(Boolean bool) {
            this.sendWelcomeEmail = bool != null ? bool.booleanValue() : true;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MemberAddArgBase> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberAddArgBase deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.TRUE;
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                Boolean bool2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("member_email".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("member_given_name".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("member_surname".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("member_external_id".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("member_persistent_id".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("send_welcome_email".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("is_directory_restricted".equals(mo4081)) {
                        bool2 = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    MemberAddArgBase memberAddArgBase = new MemberAddArgBase(str2, str3, str4, str5, str6, bool.booleanValue(), bool2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberAddArgBase, memberAddArgBase.toStringMultiline());
                    return memberAddArgBase;
                }
                m5288 = "Required field \"member_email\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberAddArgBase memberAddArgBase, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("member_email");
            StoneSerializers.string().serialize((StoneSerializer<String>) memberAddArgBase.memberEmail, w51Var);
            if (memberAddArgBase.memberGivenName != null) {
                zw1.m10447("member_given_name", w51Var).serialize((StoneSerializer) memberAddArgBase.memberGivenName, w51Var);
            }
            if (memberAddArgBase.memberSurname != null) {
                zw1.m10447("member_surname", w51Var).serialize((StoneSerializer) memberAddArgBase.memberSurname, w51Var);
            }
            if (memberAddArgBase.memberExternalId != null) {
                zw1.m10447("member_external_id", w51Var).serialize((StoneSerializer) memberAddArgBase.memberExternalId, w51Var);
            }
            if (memberAddArgBase.memberPersistentId != null) {
                zw1.m10447("member_persistent_id", w51Var).serialize((StoneSerializer) memberAddArgBase.memberPersistentId, w51Var);
            }
            w51Var.mo5803("send_welcome_email");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(memberAddArgBase.sendWelcomeEmail), w51Var);
            if (memberAddArgBase.isDirectoryRestricted != null) {
                zw1.m10453("is_directory_restricted", w51Var).serialize((StoneSerializer) memberAddArgBase.isDirectoryRestricted, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberAddArgBase(String str) {
        this(str, null, null, null, null, true, null);
    }

    public MemberAddArgBase(String str, String str2, String str3, String str4, String str5, boolean z, Boolean bool) {
        if (str == null) {
            jk.m6316("Required value for 'memberEmail' is null");
            throw null;
        }
        if (str.length() > 255) {
            jk.m6316("String 'memberEmail' is longer than 255");
            throw null;
        }
        if (!Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
            jk.m6316("String 'memberEmail' does not match pattern");
            throw null;
        }
        this.memberEmail = str;
        if (str2 != null) {
            if (str2.length() > 100) {
                jk.m6316("String 'memberGivenName' is longer than 100");
                throw null;
            }
            if (!Pattern.matches("[^/:?*<>\"|]*", str2)) {
                jk.m6316("String 'memberGivenName' does not match pattern");
                throw null;
            }
        }
        this.memberGivenName = str2;
        if (str3 != null) {
            if (str3.length() > 100) {
                jk.m6316("String 'memberSurname' is longer than 100");
                throw null;
            }
            if (!Pattern.matches("[^/:?*<>\"|]*", str3)) {
                jk.m6316("String 'memberSurname' does not match pattern");
                throw null;
            }
        }
        this.memberSurname = str3;
        if (str4 != null && str4.length() > 64) {
            jk.m6316("String 'memberExternalId' is longer than 64");
            throw null;
        }
        this.memberExternalId = str4;
        this.memberPersistentId = str5;
        this.sendWelcomeEmail = z;
        this.isDirectoryRestricted = bool;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        MemberAddArgBase memberAddArgBase;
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
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.memberEmail) == (str2 = (memberAddArgBase = (MemberAddArgBase) obj).memberEmail) || str.equals(str2)) && (((str3 = this.memberGivenName) == (str4 = memberAddArgBase.memberGivenName) || (str3 != null && str3.equals(str4))) && (((str5 = this.memberSurname) == (str6 = memberAddArgBase.memberSurname) || (str5 != null && str5.equals(str6))) && (((str7 = this.memberExternalId) == (str8 = memberAddArgBase.memberExternalId) || (str7 != null && str7.equals(str8))) && (((str9 = this.memberPersistentId) == (str10 = memberAddArgBase.memberPersistentId) || (str9 != null && str9.equals(str10))) && this.sendWelcomeEmail == memberAddArgBase.sendWelcomeEmail)))))) {
            Boolean bool = this.isDirectoryRestricted;
            Boolean bool2 = memberAddArgBase.isDirectoryRestricted;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public Boolean getIsDirectoryRestricted() {
        return this.isDirectoryRestricted;
    }

    public String getMemberEmail() {
        return this.memberEmail;
    }

    public String getMemberExternalId() {
        return this.memberExternalId;
    }

    public String getMemberGivenName() {
        return this.memberGivenName;
    }

    public String getMemberPersistentId() {
        return this.memberPersistentId;
    }

    public String getMemberSurname() {
        return this.memberSurname;
    }

    public boolean getSendWelcomeEmail() {
        return this.sendWelcomeEmail;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.memberEmail, this.memberGivenName, this.memberSurname, this.memberExternalId, this.memberPersistentId, Boolean.valueOf(this.sendWelcomeEmail), this.isDirectoryRestricted});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
