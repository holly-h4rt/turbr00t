package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupSelector;
import com.dropbox.core.v2.team.UserSelectorArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupMembersRemoveArg extends IncludeMembersArg {
    protected final GroupSelector group;
    protected final List<UserSelectorArg> users;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupMembersRemoveArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupMembersRemoveArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupMembersRemoveArg groupMembersRemoveArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.TRUE;
                GroupSelector groupSelector = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("group".equals(mo4081)) {
                        groupSelector = GroupSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("users".equals(mo4081)) {
                        list = (List) StoneSerializers.list(UserSelectorArg.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("return_members".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (groupSelector == null) {
                    m5288 = "Required field \"group\" missing.";
                } else {
                    if (list != null) {
                        groupMembersRemoveArg = new GroupMembersRemoveArg(groupSelector, list, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(groupMembersRemoveArg, groupMembersRemoveArg.toStringMultiline());
                        return groupMembersRemoveArg;
                    }
                    m5288 = "Required field \"users\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupMembersRemoveArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupMembersRemoveArg groupMembersRemoveArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group");
            GroupSelector.Serializer.INSTANCE.serialize(groupMembersRemoveArg.group, w51Var);
            w51Var.mo5803("users");
            vs1.m9739(StoneSerializers.list(UserSelectorArg.Serializer.INSTANCE), groupMembersRemoveArg.users, w51Var, "return_members").serialize((StoneSerializer) Boolean.valueOf(groupMembersRemoveArg.returnMembers), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupMembersRemoveArg(GroupSelector groupSelector, List<UserSelectorArg> list) {
        this(groupSelector, list, true);
    }

    public GroupMembersRemoveArg(GroupSelector groupSelector, List<UserSelectorArg> list, boolean z) {
        super(z);
        if (groupSelector == null) {
            jk.m6316("Required value for 'group' is null");
            throw null;
        }
        this.group = groupSelector;
        if (list == null) {
            jk.m6316("Required value for 'users' is null");
            throw null;
        }
        Iterator<UserSelectorArg> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'users' is null");
                throw null;
            }
        }
        this.users = list;
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public boolean equals(Object obj) {
        GroupMembersRemoveArg groupMembersRemoveArg;
        GroupSelector groupSelector;
        GroupSelector groupSelector2;
        List<UserSelectorArg> list;
        List<UserSelectorArg> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((groupSelector = this.group) == (groupSelector2 = (groupMembersRemoveArg = (GroupMembersRemoveArg) obj).group) || groupSelector.equals(groupSelector2)) && (((list = this.users) == (list2 = groupMembersRemoveArg.users) || list.equals(list2)) && this.returnMembers == groupMembersRemoveArg.returnMembers);
        }
        return true;
    }

    public GroupSelector getGroup() {
        return this.group;
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public boolean getReturnMembers() {
        return this.returnMembers;
    }

    public List<UserSelectorArg> getUsers() {
        return this.users;
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.group, this.users});
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
