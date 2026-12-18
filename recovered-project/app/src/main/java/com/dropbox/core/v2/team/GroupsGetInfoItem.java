package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.GroupFullInfo;
import i.ab2;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class GroupsGetInfoItem {
    private Tag _tag;
    private GroupFullInfo groupInfoValue;
    private String idNotFoundValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupsGetInfoItem$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupsGetInfoItem$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupsGetInfoItem$Tag = iArr;
            try {
                iArr[Tag.ID_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupsGetInfoItem$Tag[Tag.GROUP_INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupsGetInfoItem> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupsGetInfoItem deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupsGetInfoItem groupInfo;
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
                if ("id_not_found".equals(readTag)) {
                    groupInfo = GroupsGetInfoItem.idNotFound((String) f30.m5273("id_not_found", f61Var, f61Var));
                } else if ("group_info".equals(readTag)) {
                    groupInfo = GroupsGetInfoItem.groupInfo(GroupFullInfo.Serializer.INSTANCE.deserialize(f61Var, true));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return groupInfo;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return groupInfo;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupsGetInfoItem groupsGetInfoItem, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupsGetInfoItem$Tag[groupsGetInfoItem.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("id_not_found", w51Var);
                w51Var.mo5803("id_not_found");
                StoneSerializers.string().serialize((StoneSerializer<String>) groupsGetInfoItem.idNotFoundValue, w51Var);
            } else if (i2 != 2) {
                ab2.m3406(groupsGetInfoItem.tag(), "Unrecognized tag: ");
                return;
            } else {
                w51Var.mo5816();
                writeTag("group_info", w51Var);
                GroupFullInfo.Serializer.INSTANCE.serialize(groupsGetInfoItem.groupInfoValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ID_NOT_FOUND,
        GROUP_INFO
    }

    private GroupsGetInfoItem() {
    }

    public static GroupsGetInfoItem groupInfo(GroupFullInfo groupFullInfo) {
        if (groupFullInfo != null) {
            return new GroupsGetInfoItem().withTagAndGroupInfo(Tag.GROUP_INFO, groupFullInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static GroupsGetInfoItem idNotFound(String str) {
        if (str != null) {
            return new GroupsGetInfoItem().withTagAndIdNotFound(Tag.ID_NOT_FOUND, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private GroupsGetInfoItem withTag(Tag tag) {
        GroupsGetInfoItem groupsGetInfoItem = new GroupsGetInfoItem();
        groupsGetInfoItem._tag = tag;
        return groupsGetInfoItem;
    }

    private GroupsGetInfoItem withTagAndGroupInfo(Tag tag, GroupFullInfo groupFullInfo) {
        GroupsGetInfoItem groupsGetInfoItem = new GroupsGetInfoItem();
        groupsGetInfoItem._tag = tag;
        groupsGetInfoItem.groupInfoValue = groupFullInfo;
        return groupsGetInfoItem;
    }

    private GroupsGetInfoItem withTagAndIdNotFound(Tag tag, String str) {
        GroupsGetInfoItem groupsGetInfoItem = new GroupsGetInfoItem();
        groupsGetInfoItem._tag = tag;
        groupsGetInfoItem.idNotFoundValue = str;
        return groupsGetInfoItem;
    }

    public boolean equals(Object obj) {
        GroupFullInfo groupFullInfo;
        GroupFullInfo groupFullInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof GroupsGetInfoItem)) {
            GroupsGetInfoItem groupsGetInfoItem = (GroupsGetInfoItem) obj;
            Tag tag = this._tag;
            if (tag == groupsGetInfoItem._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupsGetInfoItem$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.idNotFoundValue;
                    String str2 = groupsGetInfoItem.idNotFoundValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2 && ((groupFullInfo = this.groupInfoValue) == (groupFullInfo2 = groupsGetInfoItem.groupInfoValue) || groupFullInfo.equals(groupFullInfo2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public GroupFullInfo getGroupInfoValue() {
        Tag tag = this._tag;
        if (tag == Tag.GROUP_INFO) {
            return this.groupInfoValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.GROUP_INFO, but was Tag.");
        return null;
    }

    public String getIdNotFoundValue() {
        Tag tag = this._tag;
        if (tag == Tag.ID_NOT_FOUND) {
            return this.idNotFoundValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ID_NOT_FOUND, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.idNotFoundValue, this.groupInfoValue});
    }

    public boolean isGroupInfo() {
        return this._tag == Tag.GROUP_INFO;
    }

    public boolean isIdNotFound() {
        return this._tag == Tag.ID_NOT_FOUND;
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
