package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupSelector;
import com.dropbox.core.v2.team.MemberAccess;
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
public class GroupMembersAddArg extends IncludeMembersArg {
    protected final GroupSelector group;
    protected final List<MemberAccess> members;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupMembersAddArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupMembersAddArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupMembersAddArg groupMembersAddArg = null;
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
                    } else if ("members".equals(mo4081)) {
                        list = (List) StoneSerializers.list(MemberAccess.Serializer.INSTANCE).deserialize(f61Var);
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
                        groupMembersAddArg = new GroupMembersAddArg(groupSelector, list, bool.booleanValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(groupMembersAddArg, groupMembersAddArg.toStringMultiline());
                        return groupMembersAddArg;
                    }
                    m5288 = "Required field \"members\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupMembersAddArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupMembersAddArg groupMembersAddArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group");
            GroupSelector.Serializer.INSTANCE.serialize(groupMembersAddArg.group, w51Var);
            w51Var.mo5803("members");
            vs1.m9739(StoneSerializers.list(MemberAccess.Serializer.INSTANCE), groupMembersAddArg.members, w51Var, "return_members").serialize((StoneSerializer) Boolean.valueOf(groupMembersAddArg.returnMembers), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupMembersAddArg(GroupSelector groupSelector, List<MemberAccess> list) {
        this(groupSelector, list, true);
    }

    public GroupMembersAddArg(GroupSelector groupSelector, List<MemberAccess> list, boolean z) {
        super(z);
        if (groupSelector == null) {
            jk.m6316("Required value for 'group' is null");
            throw null;
        }
        this.group = groupSelector;
        if (list == null) {
            jk.m6316("Required value for 'members' is null");
            throw null;
        }
        Iterator<MemberAccess> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'members' is null");
                throw null;
            }
        }
        this.members = list;
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public boolean equals(Object obj) {
        GroupMembersAddArg groupMembersAddArg;
        GroupSelector groupSelector;
        GroupSelector groupSelector2;
        List<MemberAccess> list;
        List<MemberAccess> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((groupSelector = this.group) == (groupSelector2 = (groupMembersAddArg = (GroupMembersAddArg) obj).group) || groupSelector.equals(groupSelector2)) && (((list = this.members) == (list2 = groupMembersAddArg.members) || list.equals(list2)) && this.returnMembers == groupMembersAddArg.returnMembers);
        }
        return true;
    }

    public GroupSelector getGroup() {
        return this.group;
    }

    public List<MemberAccess> getMembers() {
        return this.members;
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public boolean getReturnMembers() {
        return this.returnMembers;
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.group, this.members});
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
