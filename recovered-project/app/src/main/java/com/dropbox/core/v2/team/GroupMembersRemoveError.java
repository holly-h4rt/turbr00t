package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.ab2;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class GroupMembersRemoveError {
    private Tag _tag;
    private List<String> membersNotInTeamValue;
    private List<String> usersNotFoundValue;
    public static final GroupMembersRemoveError GROUP_NOT_FOUND = new GroupMembersRemoveError().withTag(Tag.GROUP_NOT_FOUND);
    public static final GroupMembersRemoveError OTHER = new GroupMembersRemoveError().withTag(Tag.OTHER);
    public static final GroupMembersRemoveError SYSTEM_MANAGED_GROUP_DISALLOWED = new GroupMembersRemoveError().withTag(Tag.SYSTEM_MANAGED_GROUP_DISALLOWED);
    public static final GroupMembersRemoveError MEMBER_NOT_IN_GROUP = new GroupMembersRemoveError().withTag(Tag.MEMBER_NOT_IN_GROUP);
    public static final GroupMembersRemoveError GROUP_NOT_IN_TEAM = new GroupMembersRemoveError().withTag(Tag.GROUP_NOT_IN_TEAM);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupMembersRemoveError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag = iArr;
            try {
                iArr[Tag.GROUP_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag[Tag.SYSTEM_MANAGED_GROUP_DISALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag[Tag.MEMBER_NOT_IN_GROUP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag[Tag.GROUP_NOT_IN_TEAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag[Tag.MEMBERS_NOT_IN_TEAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag[Tag.USERS_NOT_FOUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupMembersRemoveError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupMembersRemoveError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupMembersRemoveError usersNotFound;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag != null) {
                if ("group_not_found".equals(readTag)) {
                    usersNotFound = GroupMembersRemoveError.GROUP_NOT_FOUND;
                } else if ("other".equals(readTag)) {
                    usersNotFound = GroupMembersRemoveError.OTHER;
                } else if ("system_managed_group_disallowed".equals(readTag)) {
                    usersNotFound = GroupMembersRemoveError.SYSTEM_MANAGED_GROUP_DISALLOWED;
                } else if ("member_not_in_group".equals(readTag)) {
                    usersNotFound = GroupMembersRemoveError.MEMBER_NOT_IN_GROUP;
                } else if ("group_not_in_team".equals(readTag)) {
                    usersNotFound = GroupMembersRemoveError.GROUP_NOT_IN_TEAM;
                } else if ("members_not_in_team".equals(readTag)) {
                    StoneSerializer.expectField("members_not_in_team", f61Var);
                    usersNotFound = GroupMembersRemoveError.membersNotInTeam((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
                } else if ("users_not_found".equals(readTag)) {
                    StoneSerializer.expectField("users_not_found", f61Var);
                    usersNotFound = GroupMembersRemoveError.usersNotFound((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return usersNotFound;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return usersNotFound;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupMembersRemoveError groupMembersRemoveError, w51 w51Var) {
            String str;
            StoneSerializer list;
            List list2;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag[groupMembersRemoveError.tag().ordinal()]) {
                case 1:
                    str = "group_not_found";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "system_managed_group_disallowed";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "member_not_in_group";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "group_not_in_team";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    w51Var.mo5816();
                    writeTag("members_not_in_team", w51Var);
                    w51Var.mo5803("members_not_in_team");
                    list = StoneSerializers.list(StoneSerializers.string());
                    list2 = groupMembersRemoveError.membersNotInTeamValue;
                    break;
                case 7:
                    w51Var.mo5816();
                    writeTag("users_not_found", w51Var);
                    w51Var.mo5803("users_not_found");
                    list = StoneSerializers.list(StoneSerializers.string());
                    list2 = groupMembersRemoveError.usersNotFoundValue;
                    break;
                default:
                    ab2.m3406(groupMembersRemoveError.tag(), "Unrecognized tag: ");
                    return;
            }
            list.serialize((StoneSerializer) list2, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        GROUP_NOT_FOUND,
        OTHER,
        SYSTEM_MANAGED_GROUP_DISALLOWED,
        MEMBER_NOT_IN_GROUP,
        GROUP_NOT_IN_TEAM,
        MEMBERS_NOT_IN_TEAM,
        USERS_NOT_FOUND
    }

    private GroupMembersRemoveError() {
    }

    public static GroupMembersRemoveError membersNotInTeam(List<String> list) {
        String str;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new GroupMembersRemoveError().withTagAndMembersNotInTeam(Tag.MEMBERS_NOT_IN_TEAM, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    public static GroupMembersRemoveError usersNotFound(List<String> list) {
        String str;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new GroupMembersRemoveError().withTagAndUsersNotFound(Tag.USERS_NOT_FOUND, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    private GroupMembersRemoveError withTag(Tag tag) {
        GroupMembersRemoveError groupMembersRemoveError = new GroupMembersRemoveError();
        groupMembersRemoveError._tag = tag;
        return groupMembersRemoveError;
    }

    private GroupMembersRemoveError withTagAndMembersNotInTeam(Tag tag, List<String> list) {
        GroupMembersRemoveError groupMembersRemoveError = new GroupMembersRemoveError();
        groupMembersRemoveError._tag = tag;
        groupMembersRemoveError.membersNotInTeamValue = list;
        return groupMembersRemoveError;
    }

    private GroupMembersRemoveError withTagAndUsersNotFound(Tag tag, List<String> list) {
        GroupMembersRemoveError groupMembersRemoveError = new GroupMembersRemoveError();
        groupMembersRemoveError._tag = tag;
        groupMembersRemoveError.usersNotFoundValue = list;
        return groupMembersRemoveError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof GroupMembersRemoveError)) {
            GroupMembersRemoveError groupMembersRemoveError = (GroupMembersRemoveError) obj;
            Tag tag = this._tag;
            if (tag == groupMembersRemoveError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupMembersRemoveError$Tag[tag.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        return true;
                    case 6:
                        List<String> list = this.membersNotInTeamValue;
                        List<String> list2 = groupMembersRemoveError.membersNotInTeamValue;
                        if (list == list2 || list.equals(list2)) {
                            return true;
                        }
                        break;
                    case 7:
                        List<String> list3 = this.usersNotFoundValue;
                        List<String> list4 = groupMembersRemoveError.usersNotFoundValue;
                        if (list3 == list4 || list3.equals(list4)) {
                            return true;
                        }
                        break;
                }
            }
        }
        return false;
    }

    public List<String> getMembersNotInTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.MEMBERS_NOT_IN_TEAM) {
            return this.membersNotInTeamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.MEMBERS_NOT_IN_TEAM, but was Tag.");
        return null;
    }

    public List<String> getUsersNotFoundValue() {
        Tag tag = this._tag;
        if (tag == Tag.USERS_NOT_FOUND) {
            return this.usersNotFoundValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USERS_NOT_FOUND, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.membersNotInTeamValue, this.usersNotFoundValue});
    }

    public boolean isGroupNotFound() {
        return this._tag == Tag.GROUP_NOT_FOUND;
    }

    public boolean isGroupNotInTeam() {
        return this._tag == Tag.GROUP_NOT_IN_TEAM;
    }

    public boolean isMemberNotInGroup() {
        return this._tag == Tag.MEMBER_NOT_IN_GROUP;
    }

    public boolean isMembersNotInTeam() {
        return this._tag == Tag.MEMBERS_NOT_IN_TEAM;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isSystemManagedGroupDisallowed() {
        return this._tag == Tag.SYSTEM_MANAGED_GROUP_DISALLOWED;
    }

    public boolean isUsersNotFound() {
        return this._tag == Tag.USERS_NOT_FOUND;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
