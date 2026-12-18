package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MemberAddV2Arg extends MemberAddArgBase {
    protected final List<String> roleIds;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends MemberAddArgBase.Builder {
        protected List<String> roleIds;

        public Builder(String str) {
            super(str);
            this.roleIds = null;
        }

        @Override // com.dropbox.core.v2.team.MemberAddArgBase.Builder
        public MemberAddV2Arg build() {
            return new MemberAddV2Arg(this.memberEmail, this.memberGivenName, this.memberSurname, this.memberExternalId, this.memberPersistentId, this.sendWelcomeEmail, this.isDirectoryRestricted, this.roleIds);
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

        public Builder withRoleIds(List<String> list) {
            String str;
            if (list != null) {
                if (list.size() <= 1) {
                    for (String str2 : list) {
                        if (str2 == null) {
                            str = "An item in list 'roleIds' is null";
                        } else if (str2.length() > 128) {
                            str = "Stringan item in list 'roleIds' is longer than 128";
                        } else if (!Pattern.matches("pid_dbtmr:.*", str2)) {
                            str = "Stringan item in list 'roleIds' does not match pattern";
                        }
                    }
                } else {
                    str = "List 'roleIds' has more than 1 items";
                }
                jk.m6316(str);
                return null;
            }
            this.roleIds = list;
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
    public static class Serializer extends StructSerializer<MemberAddV2Arg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberAddV2Arg deserialize(f61 f61Var, boolean z) {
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
                List list = null;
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
                    } else if ("role_ids".equals(mo4081)) {
                        list = (List) zw1.m10452(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    MemberAddV2Arg memberAddV2Arg = new MemberAddV2Arg(str2, str3, str4, str5, str6, bool.booleanValue(), bool2, list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(memberAddV2Arg, memberAddV2Arg.toStringMultiline());
                    return memberAddV2Arg;
                }
                m5288 = "Required field \"member_email\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberAddV2Arg memberAddV2Arg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("member_email");
            StoneSerializers.string().serialize((StoneSerializer<String>) memberAddV2Arg.memberEmail, w51Var);
            if (memberAddV2Arg.memberGivenName != null) {
                zw1.m10447("member_given_name", w51Var).serialize((StoneSerializer) memberAddV2Arg.memberGivenName, w51Var);
            }
            if (memberAddV2Arg.memberSurname != null) {
                zw1.m10447("member_surname", w51Var).serialize((StoneSerializer) memberAddV2Arg.memberSurname, w51Var);
            }
            if (memberAddV2Arg.memberExternalId != null) {
                zw1.m10447("member_external_id", w51Var).serialize((StoneSerializer) memberAddV2Arg.memberExternalId, w51Var);
            }
            if (memberAddV2Arg.memberPersistentId != null) {
                zw1.m10447("member_persistent_id", w51Var).serialize((StoneSerializer) memberAddV2Arg.memberPersistentId, w51Var);
            }
            w51Var.mo5803("send_welcome_email");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(memberAddV2Arg.sendWelcomeEmail), w51Var);
            if (memberAddV2Arg.isDirectoryRestricted != null) {
                zw1.m10453("is_directory_restricted", w51Var).serialize((StoneSerializer) memberAddV2Arg.isDirectoryRestricted, w51Var);
            }
            if (memberAddV2Arg.roleIds != null) {
                zw1.m10454("role_ids", w51Var).serialize((StoneSerializer) memberAddV2Arg.roleIds, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberAddV2Arg(String str) {
        this(str, null, null, null, null, true, null, null);
    }

    public MemberAddV2Arg(String str, String str2, String str3, String str4, String str5, boolean z, Boolean bool, List<String> list) {
        super(str, str2, str3, str4, str5, z, bool);
        if (list != null) {
            if (list.size() > 1) {
                jk.m6316("List 'roleIds' has more than 1 items");
                throw null;
            }
            for (String str6 : list) {
                if (str6 == null) {
                    jk.m6316("An item in list 'roleIds' is null");
                    throw null;
                }
                if (str6.length() > 128) {
                    jk.m6316("Stringan item in list 'roleIds' is longer than 128");
                    throw null;
                }
                if (!Pattern.matches("pid_dbtmr:.*", str6)) {
                    jk.m6316("Stringan item in list 'roleIds' does not match pattern");
                    throw null;
                }
            }
        }
        this.roleIds = list;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public boolean equals(Object obj) {
        MemberAddV2Arg memberAddV2Arg;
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
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.memberEmail) == (str2 = (memberAddV2Arg = (MemberAddV2Arg) obj).memberEmail) || str.equals(str2)) && (((str3 = this.memberGivenName) == (str4 = memberAddV2Arg.memberGivenName) || (str3 != null && str3.equals(str4))) && (((str5 = this.memberSurname) == (str6 = memberAddV2Arg.memberSurname) || (str5 != null && str5.equals(str6))) && (((str7 = this.memberExternalId) == (str8 = memberAddV2Arg.memberExternalId) || (str7 != null && str7.equals(str8))) && (((str9 = this.memberPersistentId) == (str10 = memberAddV2Arg.memberPersistentId) || (str9 != null && str9.equals(str10))) && this.sendWelcomeEmail == memberAddV2Arg.sendWelcomeEmail && ((bool = this.isDirectoryRestricted) == (bool2 = memberAddV2Arg.isDirectoryRestricted) || (bool != null && bool.equals(bool2))))))))) {
            List<String> list = this.roleIds;
            List<String> list2 = memberAddV2Arg.roleIds;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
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

    public List<String> getRoleIds() {
        return this.roleIds;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public boolean getSendWelcomeEmail() {
        return this.sendWelcomeEmail;
    }

    @Override // com.dropbox.core.v2.team.MemberAddArgBase
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.roleIds});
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
