package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.AdminTier;
import com.dropbox.core.v2.team.MemberAddArgBase;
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
public class MemberAddArg extends MemberAddArgBase {
    protected final AdminTier role;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends MemberAddArgBase.Builder {
        protected AdminTier role;

        public Builder(String str) {
            super(str);
            this.role = AdminTier.MEMBER_ONLY;
        }

        @Override // com.dropbox.core.v2.team.MemberAddArgBase.Builder
        public MemberAddArg build() {
            return new MemberAddArg(this.memberEmail, this.memberGivenName, this.memberSurname, this.memberExternalId, this.memberPersistentId, this.sendWelcomeEmail, this.isDirectoryRestricted, this.role);
        }

        @Override // com.dropbox.core.v2.team.MemberAddArgBase.Builder
        public Builder withIsDirectoryRestricted(Boolean bool) {
            super.withIsDirectoryRestricted(bool);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberAddArgBase.Builder
        public Builder withMemberExternalId(String str) {
            super.withMemberExternalId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberAddArgBase.Builder
        public Builder withMemberGivenName(String str) {
            super.withMemberGivenName(str);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberAddArgBase.Builder
        public Builder withMemberPersistentId(String str) {
            super.withMemberPersistentId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberAddArgBase.Builder
        public Builder withMemberSurname(String str) {
            super.withMemberSurname(str);
            return this;
        }

        public Builder withRole(AdminTier adminTier) {
            if (adminTier == null) {
                adminTier = AdminTier.MEMBER_ONLY;
            }
            this.role = adminTier;
            return this;
        }

        @Override // com.dropbox.core.v2.team.MemberAddArgBase.Builder
        public Builder withSendWelcomeEmail(Boolean bool) {
            super.withSendWelcomeEmail(bool);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MemberAddArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberAddArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            Boolean bool;
            String str2;
            String str3;
            String str4;
            String str5;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool2 = Boolean.TRUE;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                Boolean bool3 = null;
                String str9 = null;
                AdminTier adminTier = AdminTier.MEMBER_ONLY;
                String str10 = null;
                loop0: while (true) {
                    bool = bool3;
                    str2 = str8;
                    str3 = str9;
                    str4 = str6;
                    str5 = str10;
                    while (((cu1) f61Var).f3865 == o61.f10578) {
                        String mo4081 = f61Var.mo4081();
                        f61Var.mo5318();
                        if ("member_email".equals(mo4081)) {
                            str5 = StoneSerializers.string().deserialize(f61Var);
                        } else if ("member_given_name".equals(mo4081)) {
                            str7 = (String) zw1.m10448(f61Var);
                        } else if ("member_surname".equals(mo4081)) {
                            str3 = (String) zw1.m10448(f61Var);
                        } else if ("member_external_id".equals(mo4081)) {
                            str2 = (String) zw1.m10448(f61Var);
                        } else if ("member_persistent_id".equals(mo4081)) {
                            str4 = (String) zw1.m10448(f61Var);
                        } else if ("send_welcome_email".equals(mo4081)) {
                            bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                        } else if ("is_directory_restricted".equals(mo4081)) {
                            bool = (Boolean) zw1.m10456(f61Var);
                        } else {
                            if ("role".equals(mo4081)) {
                                break;
                            }
                            StoneSerializer.skipValue(f61Var);
                        }
                    }
                    adminTier = AdminTier.Serializer.INSTANCE.deserialize(f61Var);
                    str10 = str5;
                    str6 = str4;
                    str9 = str3;
                    str8 = str2;
                    bool3 = bool;
                }
                if (str5 != null) {
                    MemberAddArg memberAddArg = new MemberAddArg(str5, str7, str3, str2, str4, bool2.booleanValue(), bool, adminTier);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberAddArg, memberAddArg.toStringMultiline());
                    return memberAddArg;
                }
                m5288 = "Required field \"member_email\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberAddArg memberAddArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("member_email");
            StoneSerializers.string().serialize((StoneSerializer<String>) memberAddArg.memberEmail, w51Var);
            if (memberAddArg.memberGivenName != null) {
                zw1.m10447("member_given_name", w51Var).serialize((StoneSerializer) memberAddArg.memberGivenName, w51Var);
            }
            if (memberAddArg.memberSurname != null) {
                zw1.m10447("member_surname", w51Var).serialize((StoneSerializer) memberAddArg.memberSurname, w51Var);
            }
            if (memberAddArg.memberExternalId != null) {
                zw1.m10447("member_external_id", w51Var).serialize((StoneSerializer) memberAddArg.memberExternalId, w51Var);
            }
            if (memberAddArg.memberPersistentId != null) {
                zw1.m10447("member_persistent_id", w51Var).serialize((StoneSerializer) memberAddArg.memberPersistentId, w51Var);
            }
            w51Var.mo5803("send_welcome_email");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(memberAddArg.sendWelcomeEmail), w51Var);
            if (memberAddArg.isDirectoryRestricted != null) {
                zw1.m10453("is_directory_restricted", w51Var).serialize((StoneSerializer) memberAddArg.isDirectoryRestricted, w51Var);
            }
            w51Var.mo5803("role");
            AdminTier.Serializer.INSTANCE.serialize(memberAddArg.role, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberAddArg(String str) {
        this(str, null, null, null, null, true, null, AdminTier.MEMBER_ONLY);
    }

    public MemberAddArg(String str, String str2, String str3, String str4, String str5, boolean z, Boolean bool, AdminTier adminTier) {
        super(str, str2, str3, str4, str5, z, bool);
        if (adminTier != null) {
            this.role = adminTier;
        } else {
            jk.m6316("Required value for 'role' is null");
            throw null;
        }
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public boolean equals(Object obj) {
        MemberAddArg memberAddArg;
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
        Boolean bool;
        Boolean bool2;
        AdminTier adminTier;
        AdminTier adminTier2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.memberEmail) == (str2 = (memberAddArg = (MemberAddArg) obj).memberEmail) || str.equals(str2)) && (((str3 = this.memberGivenName) == (str4 = memberAddArg.memberGivenName) || (str3 != null && str3.equals(str4))) && (((str5 = this.memberSurname) == (str6 = memberAddArg.memberSurname) || (str5 != null && str5.equals(str6))) && (((str7 = this.memberExternalId) == (str8 = memberAddArg.memberExternalId) || (str7 != null && str7.equals(str8))) && (((str9 = this.memberPersistentId) == (str10 = memberAddArg.memberPersistentId) || (str9 != null && str9.equals(str10))) && this.sendWelcomeEmail == memberAddArg.sendWelcomeEmail && (((bool = this.isDirectoryRestricted) == (bool2 = memberAddArg.isDirectoryRestricted) || (bool != null && bool.equals(bool2))) && ((adminTier = this.role) == (adminTier2 = memberAddArg.role) || adminTier.equals(adminTier2)))))));
        }
        return true;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public Boolean getIsDirectoryRestricted() {
        return this.isDirectoryRestricted;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public String getMemberEmail() {
        return this.memberEmail;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public String getMemberExternalId() {
        return this.memberExternalId;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public String getMemberGivenName() {
        return this.memberGivenName;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public String getMemberPersistentId() {
        return this.memberPersistentId;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public String getMemberSurname() {
        return this.memberSurname;
    }

    public AdminTier getRole() {
        return this.role;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public boolean getSendWelcomeEmail() {
        return this.sendWelcomeEmail;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.role});
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
