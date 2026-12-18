package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.MemberPermission;
import com.dropbox.core.v2.sharing.MembershipInfo;
import com.dropbox.core.v2.sharing.UserInfo;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UserMembershipInfo extends MembershipInfo {
    protected final UserInfo user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends MembershipInfo.Builder {
        protected final UserInfo user;

        public Builder(AccessLevel accessLevel, UserInfo userInfo) {
            super(accessLevel);
            if (userInfo != null) {
                this.user = userInfo;
            } else {
                jk.m6316("Required value for 'user' is null");
                throw null;
            }
        }

        @Override // com.dropbox.core.v2.sharing.MembershipInfo.Builder
        public UserMembershipInfo build() {
            return new UserMembershipInfo(this.accessType, this.user, this.permissions, this.initials, this.isInherited);
        }

        @Override // com.dropbox.core.v2.sharing.MembershipInfo.Builder
        public Builder withInitials(String str) {
            super.withInitials(str);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.MembershipInfo.Builder
        public Builder withIsInherited(Boolean bool) {
            super.withIsInherited(bool);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.MembershipInfo.Builder
        public /* bridge */ /* synthetic */ MembershipInfo.Builder withPermissions(List list) {
            return withPermissions((List<MemberPermission>) list);
        }

        @Override // com.dropbox.core.v2.sharing.MembershipInfo.Builder
        public Builder withPermissions(List<MemberPermission> list) {
            super.withPermissions(list);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UserMembershipInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserMembershipInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                AccessLevel accessLevel = null;
                UserInfo userInfo = null;
                List list = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("access_type".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("user".equals(mo4081)) {
                        userInfo = UserInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("permissions".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(MemberPermission.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("initials".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("is_inherited".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel == null) {
                    m5288 = "Required field \"access_type\" missing.";
                } else {
                    if (userInfo != null) {
                        UserMembershipInfo userMembershipInfo = new UserMembershipInfo(accessLevel, userInfo, list, str2, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(userMembershipInfo, userMembershipInfo.toStringMultiline());
                        return userMembershipInfo;
                    }
                    m5288 = "Required field \"user\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserMembershipInfo userMembershipInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("access_type");
            AccessLevel.Serializer.INSTANCE.serialize(userMembershipInfo.accessType, w51Var);
            w51Var.mo5803("user");
            UserInfo.Serializer.INSTANCE.serialize((UserInfo.Serializer) userMembershipInfo.user, w51Var);
            if (userMembershipInfo.permissions != null) {
                w51Var.mo5803("permissions");
                StoneSerializers.nullable(StoneSerializers.list(MemberPermission.Serializer.INSTANCE)).serialize((StoneSerializer) userMembershipInfo.permissions, w51Var);
            }
            if (userMembershipInfo.initials != null) {
                zw1.m10447("initials", w51Var).serialize((StoneSerializer) userMembershipInfo.initials, w51Var);
            }
            w51Var.mo5803("is_inherited");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(userMembershipInfo.isInherited), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserMembershipInfo(AccessLevel accessLevel, UserInfo userInfo) {
        this(accessLevel, userInfo, null, null, false);
    }

    public UserMembershipInfo(AccessLevel accessLevel, UserInfo userInfo, List<MemberPermission> list, String str, boolean z) {
        super(accessLevel, list, str, z);
        if (userInfo != null) {
            this.user = userInfo;
        } else {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
    }

    public static Builder newBuilder(AccessLevel accessLevel, UserInfo userInfo) {
        return new Builder(accessLevel, userInfo);
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public boolean equals(Object obj) {
        UserMembershipInfo userMembershipInfo;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        UserInfo userInfo;
        UserInfo userInfo2;
        List<MemberPermission> list;
        List<MemberPermission> list2;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((accessLevel = this.accessType) == (accessLevel2 = (userMembershipInfo = (UserMembershipInfo) obj).accessType) || accessLevel.equals(accessLevel2)) && (((userInfo = this.user) == (userInfo2 = userMembershipInfo.user) || userInfo.equals(userInfo2)) && (((list = this.permissions) == (list2 = userMembershipInfo.permissions) || (list != null && list.equals(list2))) && (((str = this.initials) == (str2 = userMembershipInfo.initials) || (str != null && str.equals(str2))) && this.isInherited == userMembershipInfo.isInherited)));
        }
        return true;
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public AccessLevel getAccessType() {
        return this.accessType;
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public String getInitials() {
        return this.initials;
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public boolean getIsInherited() {
        return this.isInherited;
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public List<MemberPermission> getPermissions() {
        return this.permissions;
    }

    public UserInfo getUser() {
        return this.user;
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.user});
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
