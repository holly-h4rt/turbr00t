package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.AccessLevel;
import com.dropbox.core.v2.sharing.InviteeInfo;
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
public class InviteeMembershipInfo extends MembershipInfo {
    protected final InviteeInfo invitee;
    protected final UserInfo user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends MembershipInfo.Builder {
        protected final InviteeInfo invitee;
        protected UserInfo user;

        public Builder(AccessLevel accessLevel, InviteeInfo inviteeInfo) {
            super(accessLevel);
            if (inviteeInfo == null) {
                jk.m6316("Required value for 'invitee' is null");
                throw null;
            }
            this.invitee = inviteeInfo;
            this.user = null;
        }

        @Override // com.dropbox.core.v2.sharing.MembershipInfo.Builder
        public InviteeMembershipInfo build() {
            return new InviteeMembershipInfo(this.accessType, this.invitee, this.permissions, this.initials, this.isInherited, this.user);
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
        public Builder withPermissions(List<MemberPermission> list) {
            super.withPermissions(list);
            return this;
        }

        @Override // com.dropbox.core.v2.sharing.MembershipInfo.Builder
        public /* bridge */ /* synthetic */ MembershipInfo.Builder withPermissions(List list) {
            return withPermissions((List<MemberPermission>) list);
        }

        public Builder withUser(UserInfo userInfo) {
            this.user = userInfo;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<InviteeMembershipInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public InviteeMembershipInfo deserialize(f61 f61Var, boolean z) {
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
                InviteeInfo inviteeInfo = null;
                List list = null;
                String str2 = null;
                UserInfo userInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("access_type".equals(mo4081)) {
                        accessLevel = AccessLevel.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("invitee".equals(mo4081)) {
                        inviteeInfo = InviteeInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("permissions".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(MemberPermission.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("initials".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("is_inherited".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("user".equals(mo4081)) {
                        userInfo = (UserInfo) StoneSerializers.nullableStruct(UserInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessLevel == null) {
                    m5288 = "Required field \"access_type\" missing.";
                } else {
                    if (inviteeInfo != null) {
                        InviteeMembershipInfo inviteeMembershipInfo = new InviteeMembershipInfo(accessLevel, inviteeInfo, list, str2, bool.booleanValue(), userInfo);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(inviteeMembershipInfo, inviteeMembershipInfo.toStringMultiline());
                        return inviteeMembershipInfo;
                    }
                    m5288 = "Required field \"invitee\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(InviteeMembershipInfo inviteeMembershipInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("access_type");
            AccessLevel.Serializer.INSTANCE.serialize(inviteeMembershipInfo.accessType, w51Var);
            w51Var.mo5803("invitee");
            InviteeInfo.Serializer.INSTANCE.serialize(inviteeMembershipInfo.invitee, w51Var);
            if (inviteeMembershipInfo.permissions != null) {
                w51Var.mo5803("permissions");
                StoneSerializers.nullable(StoneSerializers.list(MemberPermission.Serializer.INSTANCE)).serialize((StoneSerializer) inviteeMembershipInfo.permissions, w51Var);
            }
            if (inviteeMembershipInfo.initials != null) {
                zw1.m10447("initials", w51Var).serialize((StoneSerializer) inviteeMembershipInfo.initials, w51Var);
            }
            w51Var.mo5803("is_inherited");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(inviteeMembershipInfo.isInherited), w51Var);
            if (inviteeMembershipInfo.user != null) {
                w51Var.mo5803("user");
                StoneSerializers.nullableStruct(UserInfo.Serializer.INSTANCE).serialize((StructSerializer) inviteeMembershipInfo.user, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public InviteeMembershipInfo(AccessLevel accessLevel, InviteeInfo inviteeInfo) {
        this(accessLevel, inviteeInfo, null, null, false, null);
    }

    public InviteeMembershipInfo(AccessLevel accessLevel, InviteeInfo inviteeInfo, List<MemberPermission> list, String str, boolean z, UserInfo userInfo) {
        super(accessLevel, list, str, z);
        if (inviteeInfo == null) {
            jk.m6316("Required value for 'invitee' is null");
            throw null;
        }
        this.invitee = inviteeInfo;
        this.user = userInfo;
    }

    public static Builder newBuilder(AccessLevel accessLevel, InviteeInfo inviteeInfo) {
        return new Builder(accessLevel, inviteeInfo);
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public boolean equals(Object obj) {
        InviteeMembershipInfo inviteeMembershipInfo;
        AccessLevel accessLevel;
        AccessLevel accessLevel2;
        InviteeInfo inviteeInfo;
        InviteeInfo inviteeInfo2;
        List<MemberPermission> list;
        List<MemberPermission> list2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((accessLevel = this.accessType) == (accessLevel2 = (inviteeMembershipInfo = (InviteeMembershipInfo) obj).accessType) || accessLevel.equals(accessLevel2)) && (((inviteeInfo = this.invitee) == (inviteeInfo2 = inviteeMembershipInfo.invitee) || inviteeInfo.equals(inviteeInfo2)) && (((list = this.permissions) == (list2 = inviteeMembershipInfo.permissions) || (list != null && list.equals(list2))) && (((str = this.initials) == (str2 = inviteeMembershipInfo.initials) || (str != null && str.equals(str2))) && this.isInherited == inviteeMembershipInfo.isInherited))))) {
            UserInfo userInfo = this.user;
            UserInfo userInfo2 = inviteeMembershipInfo.user;
            if (userInfo == userInfo2) {
                return true;
            }
            if (userInfo != null && userInfo.equals(userInfo2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public AccessLevel getAccessType() {
        return this.accessType;
    }

    @Override // com.dropbox.core.v2.sharing.MembershipInfo
    public String getInitials() {
        return this.initials;
    }

    public InviteeInfo getInvitee() {
        return this.invitee;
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.invitee, this.user});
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
