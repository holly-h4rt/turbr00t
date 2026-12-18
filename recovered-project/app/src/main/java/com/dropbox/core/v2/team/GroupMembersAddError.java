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
public final class GroupMembersAddError {
    private Tag _tag;
    private List<String> membersNotInTeamValue;
    private List<String> userCannotBeManagerOfCompanyManagedGroupValue;
    private List<String> usersNotFoundValue;
    public static final GroupMembersAddError GROUP_NOT_FOUND = new GroupMembersAddError().withTag(Tag.GROUP_NOT_FOUND);
    public static final GroupMembersAddError OTHER = new GroupMembersAddError().withTag(Tag.OTHER);
    public static final GroupMembersAddError SYSTEM_MANAGED_GROUP_DISALLOWED = new GroupMembersAddError().withTag(Tag.SYSTEM_MANAGED_GROUP_DISALLOWED);
    public static final GroupMembersAddError DUPLICATE_USER = new GroupMembersAddError().withTag(Tag.DUPLICATE_USER);
    public static final GroupMembersAddError GROUP_NOT_IN_TEAM = new GroupMembersAddError().withTag(Tag.GROUP_NOT_IN_TEAM);
    public static final GroupMembersAddError USER_MUST_BE_ACTIVE_TO_BE_OWNER = new GroupMembersAddError().withTag(Tag.USER_MUST_BE_ACTIVE_TO_BE_OWNER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupMembersAddError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag = iArr;
            try {
                iArr[Tag.GROUP_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[Tag.SYSTEM_MANAGED_GROUP_DISALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[Tag.DUPLICATE_USER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[Tag.GROUP_NOT_IN_TEAM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[Tag.MEMBERS_NOT_IN_TEAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[Tag.USERS_NOT_FOUND.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[Tag.USER_MUST_BE_ACTIVE_TO_BE_OWNER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[Tag.USER_CANNOT_BE_MANAGER_OF_COMPANY_MANAGED_GROUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupMembersAddError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupMembersAddError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupMembersAddError userCannotBeManagerOfCompanyManagedGroup;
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
                    userCannotBeManagerOfCompanyManagedGroup = GroupMembersAddError.GROUP_NOT_FOUND;
                } else if ("other".equals(readTag)) {
                    userCannotBeManagerOfCompanyManagedGroup = GroupMembersAddError.OTHER;
                } else if ("system_managed_group_disallowed".equals(readTag)) {
                    userCannotBeManagerOfCompanyManagedGroup = GroupMembersAddError.SYSTEM_MANAGED_GROUP_DISALLOWED;
                } else if ("duplicate_user".equals(readTag)) {
                    userCannotBeManagerOfCompanyManagedGroup = GroupMembersAddError.DUPLICATE_USER;
                } else if ("group_not_in_team".equals(readTag)) {
                    userCannotBeManagerOfCompanyManagedGroup = GroupMembersAddError.GROUP_NOT_IN_TEAM;
                } else if ("members_not_in_team".equals(readTag)) {
                    StoneSerializer.expectField("members_not_in_team", f61Var);
                    userCannotBeManagerOfCompanyManagedGroup = GroupMembersAddError.membersNotInTeam((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
                } else if ("users_not_found".equals(readTag)) {
                    StoneSerializer.expectField("users_not_found", f61Var);
                    userCannotBeManagerOfCompanyManagedGroup = GroupMembersAddError.usersNotFound((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
                } else if ("user_must_be_active_to_be_owner".equals(readTag)) {
                    userCannotBeManagerOfCompanyManagedGroup = GroupMembersAddError.USER_MUST_BE_ACTIVE_TO_BE_OWNER;
                } else if ("user_cannot_be_manager_of_company_managed_group".equals(readTag)) {
                    StoneSerializer.expectField("user_cannot_be_manager_of_company_managed_group", f61Var);
                    userCannotBeManagerOfCompanyManagedGroup = GroupMembersAddError.userCannotBeManagerOfCompanyManagedGroup((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return userCannotBeManagerOfCompanyManagedGroup;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return userCannotBeManagerOfCompanyManagedGroup;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupMembersAddError groupMembersAddError, w51 w51Var) {
            String str;
            StoneSerializer list;
            List list2;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[groupMembersAddError.tag().ordinal()]) {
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
                    str = "duplicate_user";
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
                    list2 = groupMembersAddError.membersNotInTeamValue;
                    break;
                case 7:
                    w51Var.mo5816();
                    writeTag("users_not_found", w51Var);
                    w51Var.mo5803("users_not_found");
                    list = StoneSerializers.list(StoneSerializers.string());
                    list2 = groupMembersAddError.usersNotFoundValue;
                    break;
                case 8:
                    str = "user_must_be_active_to_be_owner";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    w51Var.mo5816();
                    writeTag("user_cannot_be_manager_of_company_managed_group", w51Var);
                    w51Var.mo5803("user_cannot_be_manager_of_company_managed_group");
                    list = StoneSerializers.list(StoneSerializers.string());
                    list2 = groupMembersAddError.userCannotBeManagerOfCompanyManagedGroupValue;
                    break;
                default:
                    ab2.m3406(groupMembersAddError.tag(), "Unrecognized tag: ");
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
        DUPLICATE_USER,
        GROUP_NOT_IN_TEAM,
        MEMBERS_NOT_IN_TEAM,
        USERS_NOT_FOUND,
        USER_MUST_BE_ACTIVE_TO_BE_OWNER,
        USER_CANNOT_BE_MANAGER_OF_COMPANY_MANAGED_GROUP
    }

    private GroupMembersAddError() {
    }

    public static GroupMembersAddError membersNotInTeam(List<String> list) {
        String str;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new GroupMembersAddError().withTagAndMembersNotInTeam(Tag.MEMBERS_NOT_IN_TEAM, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    public static GroupMembersAddError userCannotBeManagerOfCompanyManagedGroup(List<String> list) {
        String str;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new GroupMembersAddError().withTagAndUserCannotBeManagerOfCompanyManagedGroup(Tag.USER_CANNOT_BE_MANAGER_OF_COMPANY_MANAGED_GROUP, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    public static GroupMembersAddError usersNotFound(List<String> list) {
        String str;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new GroupMembersAddError().withTagAndUsersNotFound(Tag.USERS_NOT_FOUND, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    private GroupMembersAddError withTag(Tag tag) {
        GroupMembersAddError groupMembersAddError = new GroupMembersAddError();
        groupMembersAddError._tag = tag;
        return groupMembersAddError;
    }

    private GroupMembersAddError withTagAndMembersNotInTeam(Tag tag, List<String> list) {
        GroupMembersAddError groupMembersAddError = new GroupMembersAddError();
        groupMembersAddError._tag = tag;
        groupMembersAddError.membersNotInTeamValue = list;
        return groupMembersAddError;
    }

    private GroupMembersAddError withTagAndUserCannotBeManagerOfCompanyManagedGroup(Tag tag, List<String> list) {
        GroupMembersAddError groupMembersAddError = new GroupMembersAddError();
        groupMembersAddError._tag = tag;
        groupMembersAddError.userCannotBeManagerOfCompanyManagedGroupValue = list;
        return groupMembersAddError;
    }

    private GroupMembersAddError withTagAndUsersNotFound(Tag tag, List<String> list) {
        GroupMembersAddError groupMembersAddError = new GroupMembersAddError();
        groupMembersAddError._tag = tag;
        groupMembersAddError.usersNotFoundValue = list;
        return groupMembersAddError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof GroupMembersAddError)) {
            GroupMembersAddError groupMembersAddError = (GroupMembersAddError) obj;
            Tag tag = this._tag;
            if (tag == groupMembersAddError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupMembersAddError$Tag[tag.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 8:
                        return true;
                    case 6:
                        List<String> list = this.membersNotInTeamValue;
                        List<String> list2 = groupMembersAddError.membersNotInTeamValue;
                        if (list == list2 || list.equals(list2)) {
                            return true;
                        }
                        break;
                    case 7:
                        List<String> list3 = this.usersNotFoundValue;
                        List<String> list4 = groupMembersAddError.usersNotFoundValue;
                        if (list3 == list4 || list3.equals(list4)) {
                            return true;
                        }
                        break;
                    case 9:
                        List<String> list5 = this.userCannotBeManagerOfCompanyManagedGroupValue;
                        List<String> list6 = groupMembersAddError.userCannotBeManagerOfCompanyManagedGroupValue;
                        if (list5 == list6 || list5.equals(list6)) {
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

    public List<String> getUserCannotBeManagerOfCompanyManagedGroupValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER_CANNOT_BE_MANAGER_OF_COMPANY_MANAGED_GROUP) {
            return this.userCannotBeManagerOfCompanyManagedGroupValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER_CANNOT_BE_MANAGER_OF_COMPANY_MANAGED_GROUP, but was Tag.");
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.membersNotInTeamValue, this.usersNotFoundValue, this.userCannotBeManagerOfCompanyManagedGroupValue});
    }

    public boolean isDuplicateUser() {
        return this._tag == Tag.DUPLICATE_USER;
    }

    public boolean isGroupNotFound() {
        return this._tag == Tag.GROUP_NOT_FOUND;
    }

    public boolean isGroupNotInTeam() {
        return this._tag == Tag.GROUP_NOT_IN_TEAM;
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

    public boolean isUserCannotBeManagerOfCompanyManagedGroup() {
        return this._tag == Tag.USER_CANNOT_BE_MANAGER_OF_COMPANY_MANAGED_GROUP;
    }

    public boolean isUserMustBeActiveToBeOwner() {
        return this._tag == Tag.USER_MUST_BE_ACTIVE_TO_BE_OWNER;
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
