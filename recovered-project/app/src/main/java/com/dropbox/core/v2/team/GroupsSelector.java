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
public final class GroupsSelector {
    private Tag _tag;
    private List<String> groupExternalIdsValue;
    private List<String> groupIdsValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupsSelector$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupsSelector$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupsSelector$Tag = iArr;
            try {
                iArr[Tag.GROUP_IDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupsSelector$Tag[Tag.GROUP_EXTERNAL_IDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupsSelector> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupsSelector deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupsSelector groupExternalIds;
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
                if ("group_ids".equals(readTag)) {
                    StoneSerializer.expectField("group_ids", f61Var);
                    groupExternalIds = GroupsSelector.groupIds((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
                } else if ("group_external_ids".equals(readTag)) {
                    StoneSerializer.expectField("group_external_ids", f61Var);
                    groupExternalIds = GroupsSelector.groupExternalIds((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return groupExternalIds;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return groupExternalIds;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupsSelector groupsSelector, w51 w51Var) {
            StoneSerializer list;
            List list2;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupsSelector$Tag[groupsSelector.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("group_ids", w51Var);
                w51Var.mo5803("group_ids");
                list = StoneSerializers.list(StoneSerializers.string());
                list2 = groupsSelector.groupIdsValue;
            } else {
                if (i2 != 2) {
                    ab2.m3406(groupsSelector.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("group_external_ids", w51Var);
                w51Var.mo5803("group_external_ids");
                list = StoneSerializers.list(StoneSerializers.string());
                list2 = groupsSelector.groupExternalIdsValue;
            }
            list.serialize((StoneSerializer) list2, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        GROUP_IDS,
        GROUP_EXTERNAL_IDS
    }

    private GroupsSelector() {
    }

    public static GroupsSelector groupExternalIds(List<String> list) {
        String str;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new GroupsSelector().withTagAndGroupExternalIds(Tag.GROUP_EXTERNAL_IDS, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    public static GroupsSelector groupIds(List<String> list) {
        String str;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    str = "An item in list is null";
                }
            }
            return new GroupsSelector().withTagAndGroupIds(Tag.GROUP_IDS, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    private GroupsSelector withTag(Tag tag) {
        GroupsSelector groupsSelector = new GroupsSelector();
        groupsSelector._tag = tag;
        return groupsSelector;
    }

    private GroupsSelector withTagAndGroupExternalIds(Tag tag, List<String> list) {
        GroupsSelector groupsSelector = new GroupsSelector();
        groupsSelector._tag = tag;
        groupsSelector.groupExternalIdsValue = list;
        return groupsSelector;
    }

    private GroupsSelector withTagAndGroupIds(Tag tag, List<String> list) {
        GroupsSelector groupsSelector = new GroupsSelector();
        groupsSelector._tag = tag;
        groupsSelector.groupIdsValue = list;
        return groupsSelector;
    }

    public boolean equals(Object obj) {
        List<String> list;
        List<String> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof GroupsSelector)) {
            GroupsSelector groupsSelector = (GroupsSelector) obj;
            Tag tag = this._tag;
            if (tag == groupsSelector._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupsSelector$Tag[tag.ordinal()];
                if (i2 == 1) {
                    List<String> list3 = this.groupIdsValue;
                    List<String> list4 = groupsSelector.groupIdsValue;
                    if (list3 == list4 || list3.equals(list4)) {
                        return true;
                    }
                } else if (i2 == 2 && ((list = this.groupExternalIdsValue) == (list2 = groupsSelector.groupExternalIdsValue) || list.equals(list2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<String> getGroupExternalIdsValue() {
        Tag tag = this._tag;
        if (tag == Tag.GROUP_EXTERNAL_IDS) {
            return this.groupExternalIdsValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.GROUP_EXTERNAL_IDS, but was Tag.");
        return null;
    }

    public List<String> getGroupIdsValue() {
        Tag tag = this._tag;
        if (tag == Tag.GROUP_IDS) {
            return this.groupIdsValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.GROUP_IDS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.groupIdsValue, this.groupExternalIdsValue});
    }

    public boolean isGroupExternalIds() {
        return this._tag == Tag.GROUP_EXTERNAL_IDS;
    }

    public boolean isGroupIds() {
        return this._tag == Tag.GROUP_IDS;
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
