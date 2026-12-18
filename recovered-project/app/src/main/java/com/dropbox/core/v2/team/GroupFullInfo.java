package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupMemberInfo;
import com.dropbox.core.v2.teamcommon.GroupManagementType;
import com.dropbox.core.v2.teamcommon.GroupSummary;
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
public class GroupFullInfo extends GroupSummary {
    protected final long created;
    protected final List<GroupMemberInfo> members;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends GroupSummary.Builder {
        protected final long created;
        protected List<GroupMemberInfo> members;

        public Builder(String str, String str2, GroupManagementType groupManagementType, long j) {
            super(str, str2, groupManagementType);
            this.created = j;
            this.members = null;
        }

        @Override // com.dropbox.core.v2.teamcommon.GroupSummary.Builder
        public GroupFullInfo build() {
            return new GroupFullInfo(this.groupName, this.groupId, this.groupManagementType, this.created, this.groupExternalId, this.memberCount, this.members);
        }

        @Override // com.dropbox.core.v2.teamcommon.GroupSummary.Builder
        public Builder withGroupExternalId(String str) {
            super.withGroupExternalId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.teamcommon.GroupSummary.Builder
        public Builder withMemberCount(Long l) {
            super.withMemberCount(l);
            return this;
        }

        public Builder withMembers(List<GroupMemberInfo> list) {
            if (list != null) {
                Iterator<GroupMemberInfo> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'members' is null");
                        return null;
                    }
                }
            }
            this.members = list;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupFullInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupFullInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                String str2 = null;
                String str3 = null;
                GroupManagementType groupManagementType = null;
                String str4 = null;
                Long l2 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("group_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("group_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("group_management_type".equals(mo4081)) {
                        groupManagementType = GroupManagementType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("created".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("group_external_id".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("member_count".equals(mo4081)) {
                        l2 = (Long) StoneSerializers.nullable(StoneSerializers.uInt32()).deserialize(f61Var);
                    } else if ("members".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(GroupMemberInfo.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"group_name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"group_id\" missing.";
                } else if (groupManagementType == null) {
                    m5288 = "Required field \"group_management_type\" missing.";
                } else {
                    if (l != null) {
                        GroupFullInfo groupFullInfo = new GroupFullInfo(str2, str3, groupManagementType, l.longValue(), str4, l2, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(groupFullInfo, groupFullInfo.toStringMultiline());
                        return groupFullInfo;
                    }
                    m5288 = "Required field \"created\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupFullInfo groupFullInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) ((GroupSummary) groupFullInfo).groupName, w51Var);
            w51Var.mo5803("group_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) ((GroupSummary) groupFullInfo).groupId, w51Var);
            w51Var.mo5803("group_management_type");
            GroupManagementType.Serializer.INSTANCE.serialize(((GroupSummary) groupFullInfo).groupManagementType, w51Var);
            w51Var.mo5803("created");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(groupFullInfo.created), w51Var);
            if (((GroupSummary) groupFullInfo).groupExternalId != null) {
                zw1.m10447("group_external_id", w51Var).serialize((StoneSerializer) ((GroupSummary) groupFullInfo).groupExternalId, w51Var);
            }
            if (((GroupSummary) groupFullInfo).memberCount != null) {
                w51Var.mo5803("member_count");
                StoneSerializers.nullable(StoneSerializers.uInt32()).serialize((StoneSerializer) ((GroupSummary) groupFullInfo).memberCount, w51Var);
            }
            if (groupFullInfo.members != null) {
                w51Var.mo5803("members");
                StoneSerializers.nullable(StoneSerializers.list(GroupMemberInfo.Serializer.INSTANCE)).serialize((StoneSerializer) groupFullInfo.members, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupFullInfo(String str, String str2, GroupManagementType groupManagementType, long j) {
        this(str, str2, groupManagementType, j, null, null, null);
    }

    public GroupFullInfo(String str, String str2, GroupManagementType groupManagementType, long j, String str3, Long l, List<GroupMemberInfo> list) {
        super(str, str2, groupManagementType, str3, l);
        if (list != null) {
            Iterator<GroupMemberInfo> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'members' is null");
                    throw null;
                }
            }
        }
        this.members = list;
        this.created = j;
    }

    public static Builder newBuilder(String str, String str2, GroupManagementType groupManagementType, long j) {
        return new Builder(str, str2, groupManagementType, j);
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public boolean equals(Object obj) {
        GroupFullInfo groupFullInfo;
        String str;
        String str2;
        String str3;
        String str4;
        GroupManagementType groupManagementType;
        GroupManagementType groupManagementType2;
        String str5;
        String str6;
        Long l;
        Long l2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.groupName) == (str2 = (groupFullInfo = (GroupFullInfo) obj).groupName) || str.equals(str2)) && (((str3 = this.groupId) == (str4 = groupFullInfo.groupId) || str3.equals(str4)) && (((groupManagementType = this.groupManagementType) == (groupManagementType2 = groupFullInfo.groupManagementType) || groupManagementType.equals(groupManagementType2)) && this.created == groupFullInfo.created && (((str5 = this.groupExternalId) == (str6 = groupFullInfo.groupExternalId) || (str5 != null && str5.equals(str6))) && ((l = this.memberCount) == (l2 = groupFullInfo.memberCount) || (l != null && l.equals(l2)))))))) {
            List<GroupMemberInfo> list = this.members;
            List<GroupMemberInfo> list2 = groupFullInfo.members;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public long getCreated() {
        return this.created;
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public String getGroupExternalId() {
        return this.groupExternalId;
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public String getGroupId() {
        return this.groupId;
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public GroupManagementType getGroupManagementType() {
        return this.groupManagementType;
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public String getGroupName() {
        return this.groupName;
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public Long getMemberCount() {
        return this.memberCount;
    }

    public List<GroupMemberInfo> getMembers() {
        return this.members;
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.members, Long.valueOf(this.created)});
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
