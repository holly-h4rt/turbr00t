package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupAccessType;
import com.dropbox.core.v2.team.GroupSelector;
import com.dropbox.core.v2.team.UserSelectorArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupMembersSetAccessTypeArg extends GroupMemberSelector {
    protected final GroupAccessType accessType;
    protected final boolean returnMembers;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupMembersSetAccessTypeArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupMembersSetAccessTypeArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupMembersSetAccessTypeArg groupMembersSetAccessTypeArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.TRUE;
                GroupSelector groupSelector = null;
                UserSelectorArg userSelectorArg = null;
                GroupAccessType groupAccessType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("group".equals(mo4081)) {
                        groupSelector = GroupSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("user".equals(mo4081)) {
                        userSelectorArg = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("access_type".equals(mo4081)) {
                        groupAccessType = GroupAccessType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("return_members".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (groupSelector == null) {
                    m5288 = "Required field \"group\" missing.";
                } else if (userSelectorArg == null) {
                    m5288 = "Required field \"user\" missing.";
                } else {
                    if (groupAccessType != null) {
                        groupMembersSetAccessTypeArg = new GroupMembersSetAccessTypeArg(groupSelector, userSelectorArg, groupAccessType, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(groupMembersSetAccessTypeArg, groupMembersSetAccessTypeArg.toStringMultiline());
                        return groupMembersSetAccessTypeArg;
                    }
                    m5288 = "Required field \"access_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupMembersSetAccessTypeArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupMembersSetAccessTypeArg groupMembersSetAccessTypeArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group");
            GroupSelector.Serializer.INSTANCE.serialize(groupMembersSetAccessTypeArg.group, w51Var);
            w51Var.mo5803("user");
            UserSelectorArg.Serializer.INSTANCE.serialize(groupMembersSetAccessTypeArg.user, w51Var);
            w51Var.mo5803("access_type");
            GroupAccessType.Serializer.INSTANCE.serialize(groupMembersSetAccessTypeArg.accessType, w51Var);
            w51Var.mo5803("return_members");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(groupMembersSetAccessTypeArg.returnMembers), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupMembersSetAccessTypeArg(GroupSelector groupSelector, UserSelectorArg userSelectorArg, GroupAccessType groupAccessType) {
        this(groupSelector, userSelectorArg, groupAccessType, true);
    }

    public GroupMembersSetAccessTypeArg(GroupSelector groupSelector, UserSelectorArg userSelectorArg, GroupAccessType groupAccessType, boolean z) {
        super(groupSelector, userSelectorArg);
        if (groupAccessType == null) {
            jk.m6316("Required value for 'accessType' is null");
            throw null;
        }
        this.accessType = groupAccessType;
        this.returnMembers = z;
    }

    @Override // com.dropbox.core.v2.team.GroupMemberSelector
    public boolean equals(Object obj) {
        GroupMembersSetAccessTypeArg groupMembersSetAccessTypeArg;
        GroupSelector groupSelector;
        GroupSelector groupSelector2;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        GroupAccessType groupAccessType;
        GroupAccessType groupAccessType2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((groupSelector = this.group) == (groupSelector2 = (groupMembersSetAccessTypeArg = (GroupMembersSetAccessTypeArg) obj).group) || groupSelector.equals(groupSelector2)) && (((userSelectorArg = this.user) == (userSelectorArg2 = groupMembersSetAccessTypeArg.user) || userSelectorArg.equals(userSelectorArg2)) && (((groupAccessType = this.accessType) == (groupAccessType2 = groupMembersSetAccessTypeArg.accessType) || groupAccessType.equals(groupAccessType2)) && this.returnMembers == groupMembersSetAccessTypeArg.returnMembers));
        }
        return true;
    }

    public GroupAccessType getAccessType() {
        return this.accessType;
    }

    @Override // com.dropbox.core.v2.team.GroupMemberSelector
    public GroupSelector getGroup() {
        return this.group;
    }

    public boolean getReturnMembers() {
        return this.returnMembers;
    }

    @Override // com.dropbox.core.v2.team.GroupMemberSelector
    public UserSelectorArg getUser() {
        return this.user;
    }

    @Override // com.dropbox.core.v2.team.GroupMemberSelector
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.accessType, Boolean.valueOf(this.returnMembers)});
    }

    @Override // com.dropbox.core.v2.team.GroupMemberSelector
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.GroupMemberSelector
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
