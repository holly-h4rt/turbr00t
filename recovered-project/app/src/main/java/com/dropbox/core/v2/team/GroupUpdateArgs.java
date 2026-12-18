package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupSelector;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupUpdateArgs extends IncludeMembersArg {
    protected final GroupSelector group;
    protected final String newGroupExternalId;
    protected final GroupManagementType newGroupManagementType;
    protected final String newGroupName;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected final GroupSelector group;
        protected String newGroupExternalId;
        protected GroupManagementType newGroupManagementType;
        protected String newGroupName;
        protected boolean returnMembers;

        public Builder(GroupSelector groupSelector) {
            if (groupSelector == null) {
                jk.m6316("Required value for 'group' is null");
                throw null;
            }
            this.group = groupSelector;
            this.returnMembers = true;
            this.newGroupName = null;
            this.newGroupExternalId = null;
            this.newGroupManagementType = null;
        }

        public GroupUpdateArgs build() {
            return new GroupUpdateArgs(this.group, this.returnMembers, this.newGroupName, this.newGroupExternalId, this.newGroupManagementType);
        }

        public Builder withNewGroupExternalId(String str) {
            this.newGroupExternalId = str;
            return this;
        }

        public Builder withNewGroupManagementType(GroupManagementType groupManagementType) {
            this.newGroupManagementType = groupManagementType;
            return this;
        }

        public Builder withNewGroupName(String str) {
            this.newGroupName = str;
            return this;
        }

        public Builder withReturnMembers(Boolean bool) {
            this.returnMembers = bool != null ? bool.booleanValue() : true;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupUpdateArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupUpdateArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.TRUE;
                GroupSelector groupSelector = null;
                String str2 = null;
                String str3 = null;
                GroupManagementType groupManagementType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("group".equals(mo4081)) {
                        groupSelector = GroupSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("return_members".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("new_group_name".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("new_group_external_id".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("new_group_management_type".equals(mo4081)) {
                        groupManagementType = (GroupManagementType) StoneSerializers.nullable(GroupManagementType.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (groupSelector != null) {
                    GroupUpdateArgs groupUpdateArgs = new GroupUpdateArgs(groupSelector, bool.booleanValue(), str2, str3, groupManagementType);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(groupUpdateArgs, groupUpdateArgs.toStringMultiline());
                    return groupUpdateArgs;
                }
                m5288 = "Required field \"group\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupUpdateArgs groupUpdateArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group");
            GroupSelector.Serializer.INSTANCE.serialize(groupUpdateArgs.group, w51Var);
            w51Var.mo5803("return_members");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(groupUpdateArgs.returnMembers), w51Var);
            if (groupUpdateArgs.newGroupName != null) {
                zw1.m10447("new_group_name", w51Var).serialize((StoneSerializer) groupUpdateArgs.newGroupName, w51Var);
            }
            if (groupUpdateArgs.newGroupExternalId != null) {
                zw1.m10447("new_group_external_id", w51Var).serialize((StoneSerializer) groupUpdateArgs.newGroupExternalId, w51Var);
            }
            if (groupUpdateArgs.newGroupManagementType != null) {
                w51Var.mo5803("new_group_management_type");
                StoneSerializers.nullable(GroupManagementType.Serializer.INSTANCE).serialize((StoneSerializer) groupUpdateArgs.newGroupManagementType, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupUpdateArgs(GroupSelector groupSelector) {
        this(groupSelector, true, null, null, null);
    }

    public GroupUpdateArgs(GroupSelector groupSelector, boolean z, String str, String str2, GroupManagementType groupManagementType) {
        super(z);
        if (groupSelector == null) {
            jk.m6316("Required value for 'group' is null");
            throw null;
        }
        this.group = groupSelector;
        this.newGroupName = str;
        this.newGroupExternalId = str2;
        this.newGroupManagementType = groupManagementType;
    }

    public static Builder newBuilder(GroupSelector groupSelector) {
        return new Builder(groupSelector);
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public boolean equals(Object obj) {
        GroupUpdateArgs groupUpdateArgs;
        GroupSelector groupSelector;
        GroupSelector groupSelector2;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((groupSelector = this.group) == (groupSelector2 = (groupUpdateArgs = (GroupUpdateArgs) obj).group) || groupSelector.equals(groupSelector2)) && this.returnMembers == groupUpdateArgs.returnMembers && (((str = this.newGroupName) == (str2 = groupUpdateArgs.newGroupName) || (str != null && str.equals(str2))) && ((str3 = this.newGroupExternalId) == (str4 = groupUpdateArgs.newGroupExternalId) || (str3 != null && str3.equals(str4)))))) {
            GroupManagementType groupManagementType = this.newGroupManagementType;
            GroupManagementType groupManagementType2 = groupUpdateArgs.newGroupManagementType;
            if (groupManagementType == groupManagementType2) {
                return true;
            }
            if (groupManagementType != null && groupManagementType.equals(groupManagementType2)) {
                return true;
            }
        }
        return false;
    }

    public GroupSelector getGroup() {
        return this.group;
    }

    public String getNewGroupExternalId() {
        return this.newGroupExternalId;
    }

    public GroupManagementType getNewGroupManagementType() {
        return this.newGroupManagementType;
    }

    public String getNewGroupName() {
        return this.newGroupName;
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public boolean getReturnMembers() {
        return this.returnMembers;
    }

    @Override // com.dropbox.core.v2.team.IncludeMembersArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.group, this.newGroupName, this.newGroupExternalId, this.newGroupManagementType});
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
