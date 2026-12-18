package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamcommon.GroupManagementType;
import com.dropbox.core.v2.teamcommon.GroupSummary;
import com.dropbox.core.v2.teamcommon.GroupType;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupInfo extends GroupSummary {
    protected final GroupType groupType;
    protected final boolean isMember;
    protected final boolean isOwner;
    protected final boolean sameTeam;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends GroupSummary.Builder {
        protected final GroupType groupType;
        protected final boolean isMember;
        protected final boolean isOwner;
        protected final boolean sameTeam;

        public Builder(String str, String str2, GroupManagementType groupManagementType, GroupType groupType, boolean z, boolean z2, boolean z3) {
            super(str, str2, groupManagementType);
            if (groupType == null) {
                jk.m6316("Required value for 'groupType' is null");
                throw null;
            }
            this.groupType = groupType;
            this.isMember = z;
            this.isOwner = z2;
            this.sameTeam = z3;
        }

        @Override // com.dropbox.core.v2.teamcommon.GroupSummary.Builder
        public GroupInfo build() {
            return new GroupInfo(this.groupName, this.groupId, this.groupManagementType, this.groupType, this.isMember, this.isOwner, this.sameTeam, this.groupExternalId, this.memberCount);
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
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                String str2 = null;
                String str3 = null;
                GroupManagementType groupManagementType = null;
                GroupType groupType = null;
                Boolean bool2 = null;
                Boolean bool3 = null;
                String str4 = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("group_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("group_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("group_management_type".equals(mo4081)) {
                        groupManagementType = GroupManagementType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("group_type".equals(mo4081)) {
                        groupType = GroupType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("is_member".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("is_owner".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("same_team".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("group_external_id".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("member_count".equals(mo4081)) {
                        l = (Long) StoneSerializers.nullable(StoneSerializers.uInt32()).deserialize(f61Var);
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
                } else if (groupType == null) {
                    m5288 = "Required field \"group_type\" missing.";
                } else if (bool == null) {
                    m5288 = "Required field \"is_member\" missing.";
                } else if (bool2 == null) {
                    m5288 = "Required field \"is_owner\" missing.";
                } else {
                    if (bool3 != null) {
                        GroupInfo groupInfo = new GroupInfo(str2, str3, groupManagementType, groupType, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), str4, l);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(groupInfo, groupInfo.toStringMultiline());
                        return groupInfo;
                    }
                    m5288 = "Required field \"same_team\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupInfo groupInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) ((GroupSummary) groupInfo).groupName, w51Var);
            w51Var.mo5803("group_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) ((GroupSummary) groupInfo).groupId, w51Var);
            w51Var.mo5803("group_management_type");
            GroupManagementType.Serializer.INSTANCE.serialize(((GroupSummary) groupInfo).groupManagementType, w51Var);
            w51Var.mo5803("group_type");
            GroupType.Serializer.INSTANCE.serialize(groupInfo.groupType, w51Var);
            w51Var.mo5803("is_member");
            vs1.m9744(groupInfo.isOwner, vs1.m9744(groupInfo.isMember, StoneSerializers.boolean_(), w51Var, "is_owner"), w51Var, "same_team").serialize((StoneSerializer) Boolean.valueOf(groupInfo.sameTeam), w51Var);
            if (((GroupSummary) groupInfo).groupExternalId != null) {
                zw1.m10447("group_external_id", w51Var).serialize((StoneSerializer) ((GroupSummary) groupInfo).groupExternalId, w51Var);
            }
            if (((GroupSummary) groupInfo).memberCount != null) {
                w51Var.mo5803("member_count");
                StoneSerializers.nullable(StoneSerializers.uInt32()).serialize((StoneSerializer) ((GroupSummary) groupInfo).memberCount, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupInfo(String str, String str2, GroupManagementType groupManagementType, GroupType groupType, boolean z, boolean z2, boolean z3) {
        this(str, str2, groupManagementType, groupType, z, z2, z3, null, null);
    }

    public GroupInfo(String str, String str2, GroupManagementType groupManagementType, GroupType groupType, boolean z, boolean z2, boolean z3, String str3, Long l) {
        super(str, str2, groupManagementType, str3, l);
        if (groupType == null) {
            jk.m6316("Required value for 'groupType' is null");
            throw null;
        }
        this.groupType = groupType;
        this.isMember = z;
        this.isOwner = z2;
        this.sameTeam = z3;
    }

    public static Builder newBuilder(String str, String str2, GroupManagementType groupManagementType, GroupType groupType, boolean z, boolean z2, boolean z3) {
        return new Builder(str, str2, groupManagementType, groupType, z, z2, z3);
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public boolean equals(Object obj) {
        GroupInfo groupInfo;
        String str;
        String str2;
        String str3;
        String str4;
        GroupManagementType groupManagementType;
        GroupManagementType groupManagementType2;
        GroupType groupType;
        GroupType groupType2;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.groupName) == (str2 = (groupInfo = (GroupInfo) obj).groupName) || str.equals(str2)) && (((str3 = this.groupId) == (str4 = groupInfo.groupId) || str3.equals(str4)) && (((groupManagementType = this.groupManagementType) == (groupManagementType2 = groupInfo.groupManagementType) || groupManagementType.equals(groupManagementType2)) && (((groupType = this.groupType) == (groupType2 = groupInfo.groupType) || groupType.equals(groupType2)) && this.isMember == groupInfo.isMember && this.isOwner == groupInfo.isOwner && this.sameTeam == groupInfo.sameTeam && ((str5 = this.groupExternalId) == (str6 = groupInfo.groupExternalId) || (str5 != null && str5.equals(str6)))))))) {
            Long l = this.memberCount;
            Long l2 = groupInfo.memberCount;
            if (l == l2) {
                return true;
            }
            if (l != null && l.equals(l2)) {
                return true;
            }
        }
        return false;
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

    public GroupType getGroupType() {
        return this.groupType;
    }

    public boolean getIsMember() {
        return this.isMember;
    }

    public boolean getIsOwner() {
        return this.isOwner;
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public Long getMemberCount() {
        return this.memberCount;
    }

    public boolean getSameTeam() {
        return this.sameTeam;
    }

    @Override // com.dropbox.core.v2.teamcommon.GroupSummary
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.groupType, Boolean.valueOf(this.isMember), Boolean.valueOf(this.isOwner), Boolean.valueOf(this.sameTeam)});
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
