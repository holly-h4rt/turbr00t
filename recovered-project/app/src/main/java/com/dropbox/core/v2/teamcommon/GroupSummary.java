package com.dropbox.core.v2.teamcommon;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamcommon.GroupManagementType;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupSummary {
    protected final String groupExternalId;
    protected final String groupId;
    protected final GroupManagementType groupManagementType;
    protected final String groupName;
    protected final Long memberCount;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String groupExternalId;
        protected final String groupId;
        protected final GroupManagementType groupManagementType;
        protected final String groupName;
        protected Long memberCount;

        public Builder(String str, String str2, GroupManagementType groupManagementType) {
            if (str == null) {
                jk.m6316("Required value for 'groupName' is null");
                throw null;
            }
            this.groupName = str;
            if (str2 == null) {
                jk.m6316("Required value for 'groupId' is null");
                throw null;
            }
            this.groupId = str2;
            if (groupManagementType == null) {
                jk.m6316("Required value for 'groupManagementType' is null");
                throw null;
            }
            this.groupManagementType = groupManagementType;
            this.groupExternalId = null;
            this.memberCount = null;
        }

        public GroupSummary build() {
            return new GroupSummary(this.groupName, this.groupId, this.groupManagementType, this.groupExternalId, this.memberCount);
        }

        public Builder withGroupExternalId(String str) {
            this.groupExternalId = str;
            return this;
        }

        public Builder withMemberCount(Long l) {
            this.memberCount = l;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupSummary> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupSummary deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                GroupManagementType groupManagementType = null;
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
                } else {
                    if (groupManagementType != null) {
                        GroupSummary groupSummary = new GroupSummary(str2, str3, groupManagementType, str4, l);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(groupSummary, groupSummary.toStringMultiline());
                        return groupSummary;
                    }
                    m5288 = "Required field \"group_management_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupSummary groupSummary, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group_name");
            zw1.m10459(StoneSerializers.string(), groupSummary.groupName, w51Var, "group_id").serialize((StoneSerializer) groupSummary.groupId, w51Var);
            w51Var.mo5803("group_management_type");
            GroupManagementType.Serializer.INSTANCE.serialize(groupSummary.groupManagementType, w51Var);
            if (groupSummary.groupExternalId != null) {
                zw1.m10447("group_external_id", w51Var).serialize((StoneSerializer) groupSummary.groupExternalId, w51Var);
            }
            if (groupSummary.memberCount != null) {
                w51Var.mo5803("member_count");
                StoneSerializers.nullable(StoneSerializers.uInt32()).serialize((StoneSerializer) groupSummary.memberCount, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupSummary(String str, String str2, GroupManagementType groupManagementType) {
        this(str, str2, groupManagementType, null, null);
    }

    public GroupSummary(String str, String str2, GroupManagementType groupManagementType, String str3, Long l) {
        if (str == null) {
            jk.m6316("Required value for 'groupName' is null");
            throw null;
        }
        this.groupName = str;
        if (str2 == null) {
            jk.m6316("Required value for 'groupId' is null");
            throw null;
        }
        this.groupId = str2;
        this.groupExternalId = str3;
        this.memberCount = l;
        if (groupManagementType != null) {
            this.groupManagementType = groupManagementType;
        } else {
            jk.m6316("Required value for 'groupManagementType' is null");
            throw null;
        }
    }

    public static Builder newBuilder(String str, String str2, GroupManagementType groupManagementType) {
        return new Builder(str, str2, groupManagementType);
    }

    public boolean equals(Object obj) {
        GroupSummary groupSummary;
        String str;
        String str2;
        String str3;
        String str4;
        GroupManagementType groupManagementType;
        GroupManagementType groupManagementType2;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.groupName) == (str2 = (groupSummary = (GroupSummary) obj).groupName) || str.equals(str2)) && (((str3 = this.groupId) == (str4 = groupSummary.groupId) || str3.equals(str4)) && (((groupManagementType = this.groupManagementType) == (groupManagementType2 = groupSummary.groupManagementType) || groupManagementType.equals(groupManagementType2)) && ((str5 = this.groupExternalId) == (str6 = groupSummary.groupExternalId) || (str5 != null && str5.equals(str6))))))) {
            Long l = this.memberCount;
            Long l2 = groupSummary.memberCount;
            if (l == l2) {
                return true;
            }
            if (l != null && l.equals(l2)) {
                return true;
            }
        }
        return false;
    }

    public String getGroupExternalId() {
        return this.groupExternalId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public GroupManagementType getGroupManagementType() {
        return this.groupManagementType;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public Long getMemberCount() {
        return this.memberCount;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.groupName, this.groupId, this.groupExternalId, this.memberCount, this.groupManagementType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
