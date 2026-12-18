package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.GroupMembershipInfo;
import com.dropbox.core.v2.sharing.InviteeMembershipInfo;
import com.dropbox.core.v2.sharing.UserMembershipInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SharedFolderMembers {
    protected final String cursor;
    protected final List<GroupMembershipInfo> groups;
    protected final List<InviteeMembershipInfo> invitees;
    protected final List<UserMembershipInfo> users;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<SharedFolderMembers> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SharedFolderMembers deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SharedFolderMembers sharedFolderMembers = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                List list2 = null;
                List list3 = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("users".equals(mo4081)) {
                        list = (List) StoneSerializers.list(UserMembershipInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("groups".equals(mo4081)) {
                        list2 = (List) StoneSerializers.list(GroupMembershipInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("invitees".equals(mo4081)) {
                        list3 = (List) StoneSerializers.list(InviteeMembershipInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("cursor".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"users\" missing.";
                } else if (list2 == null) {
                    m5288 = "Required field \"groups\" missing.";
                } else {
                    if (list3 != null) {
                        sharedFolderMembers = new SharedFolderMembers(list, list2, list3, str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(sharedFolderMembers, sharedFolderMembers.toStringMultiline());
                        return sharedFolderMembers;
                    }
                    m5288 = "Required field \"invitees\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return sharedFolderMembers;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SharedFolderMembers sharedFolderMembers, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("users");
            StoneSerializers.list(UserMembershipInfo.Serializer.INSTANCE).serialize((StoneSerializer) sharedFolderMembers.users, w51Var);
            w51Var.mo5803("groups");
            StoneSerializers.list(GroupMembershipInfo.Serializer.INSTANCE).serialize((StoneSerializer) sharedFolderMembers.groups, w51Var);
            w51Var.mo5803("invitees");
            StoneSerializers.list(InviteeMembershipInfo.Serializer.INSTANCE).serialize((StoneSerializer) sharedFolderMembers.invitees, w51Var);
            if (sharedFolderMembers.cursor != null) {
                zw1.m10447("cursor", w51Var).serialize((StoneSerializer) sharedFolderMembers.cursor, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SharedFolderMembers(List<UserMembershipInfo> list, List<GroupMembershipInfo> list2, List<InviteeMembershipInfo> list3) {
        this(list, list2, list3, null);
    }

    public SharedFolderMembers(List<UserMembershipInfo> list, List<GroupMembershipInfo> list2, List<InviteeMembershipInfo> list3, String str) {
        if (list == null) {
            jk.m6316("Required value for 'users' is null");
            throw null;
        }
        Iterator<UserMembershipInfo> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'users' is null");
                throw null;
            }
        }
        this.users = list;
        if (list2 == null) {
            jk.m6316("Required value for 'groups' is null");
            throw null;
        }
        Iterator<GroupMembershipInfo> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (it2.next() == null) {
                jk.m6316("An item in list 'groups' is null");
                throw null;
            }
        }
        this.groups = list2;
        if (list3 == null) {
            jk.m6316("Required value for 'invitees' is null");
            throw null;
        }
        Iterator<InviteeMembershipInfo> it3 = list3.iterator();
        while (it3.hasNext()) {
            if (it3.next() == null) {
                jk.m6316("An item in list 'invitees' is null");
                throw null;
            }
        }
        this.invitees = list3;
        this.cursor = str;
    }

    public boolean equals(Object obj) {
        SharedFolderMembers sharedFolderMembers;
        List<UserMembershipInfo> list;
        List<UserMembershipInfo> list2;
        List<GroupMembershipInfo> list3;
        List<GroupMembershipInfo> list4;
        List<InviteeMembershipInfo> list5;
        List<InviteeMembershipInfo> list6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((list = this.users) == (list2 = (sharedFolderMembers = (SharedFolderMembers) obj).users) || list.equals(list2)) && (((list3 = this.groups) == (list4 = sharedFolderMembers.groups) || list3.equals(list4)) && ((list5 = this.invitees) == (list6 = sharedFolderMembers.invitees) || list5.equals(list6))))) {
            String str = this.cursor;
            String str2 = sharedFolderMembers.cursor;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String getCursor() {
        return this.cursor;
    }

    public List<GroupMembershipInfo> getGroups() {
        return this.groups;
    }

    public List<InviteeMembershipInfo> getInvitees() {
        return this.invitees;
    }

    public List<UserMembershipInfo> getUsers() {
        return this.users;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.users, this.groups, this.invitees, this.cursor});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
