package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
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
public final class GroupSelector {
    private Tag _tag;
    private String groupExternalIdValue;
    private String groupIdValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.GroupSelector$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$GroupSelector$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$GroupSelector$Tag = iArr;
            try {
                iArr[Tag.GROUP_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$GroupSelector$Tag[Tag.GROUP_EXTERNAL_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<GroupSelector> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public GroupSelector deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            GroupSelector groupExternalId;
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
                if ("group_id".equals(readTag)) {
                    groupExternalId = GroupSelector.groupId((String) f30.m5273("group_id", f61Var, f61Var));
                } else if ("group_external_id".equals(readTag)) {
                    groupExternalId = GroupSelector.groupExternalId((String) f30.m5273("group_external_id", f61Var, f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return groupExternalId;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return groupExternalId;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(GroupSelector groupSelector, w51 w51Var) {
            StoneSerializer<String> string;
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupSelector$Tag[groupSelector.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("group_id", w51Var);
                w51Var.mo5803("group_id");
                string = StoneSerializers.string();
                str = groupSelector.groupIdValue;
            } else {
                if (i2 != 2) {
                    ab2.m3406(groupSelector.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("group_external_id", w51Var);
                w51Var.mo5803("group_external_id");
                string = StoneSerializers.string();
                str = groupSelector.groupExternalIdValue;
            }
            string.serialize((StoneSerializer<String>) str, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        GROUP_ID,
        GROUP_EXTERNAL_ID
    }

    private GroupSelector() {
    }

    public static GroupSelector groupExternalId(String str) {
        if (str != null) {
            return new GroupSelector().withTagAndGroupExternalId(Tag.GROUP_EXTERNAL_ID, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static GroupSelector groupId(String str) {
        if (str != null) {
            return new GroupSelector().withTagAndGroupId(Tag.GROUP_ID, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private GroupSelector withTag(Tag tag) {
        GroupSelector groupSelector = new GroupSelector();
        groupSelector._tag = tag;
        return groupSelector;
    }

    private GroupSelector withTagAndGroupExternalId(Tag tag, String str) {
        GroupSelector groupSelector = new GroupSelector();
        groupSelector._tag = tag;
        groupSelector.groupExternalIdValue = str;
        return groupSelector;
    }

    private GroupSelector withTagAndGroupId(Tag tag, String str) {
        GroupSelector groupSelector = new GroupSelector();
        groupSelector._tag = tag;
        groupSelector.groupIdValue = str;
        return groupSelector;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof GroupSelector)) {
            GroupSelector groupSelector = (GroupSelector) obj;
            Tag tag = this._tag;
            if (tag == groupSelector._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$GroupSelector$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str3 = this.groupIdValue;
                    String str4 = groupSelector.groupIdValue;
                    if (str3 == str4 || str3.equals(str4)) {
                        return true;
                    }
                } else if (i2 == 2 && ((str = this.groupExternalIdValue) == (str2 = groupSelector.groupExternalIdValue) || str.equals(str2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getGroupExternalIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.GROUP_EXTERNAL_ID) {
            return this.groupExternalIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.GROUP_EXTERNAL_ID, but was Tag.");
        return null;
    }

    public String getGroupIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.GROUP_ID) {
            return this.groupIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.GROUP_ID, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.groupIdValue, this.groupExternalIdValue});
    }

    public boolean isGroupExternalId() {
        return this._tag == Tag.GROUP_EXTERNAL_ID;
    }

    public boolean isGroupId() {
        return this._tag == Tag.GROUP_ID;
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
