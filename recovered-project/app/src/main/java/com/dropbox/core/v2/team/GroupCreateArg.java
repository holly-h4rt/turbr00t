package com.dropbox.core.v2.team;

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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupCreateArg {
    protected final boolean addCreatorAsOwner;
    protected final String groupExternalId;
    protected final GroupManagementType groupManagementType;
    protected final String groupName;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected boolean addCreatorAsOwner;
        protected String groupExternalId;
        protected GroupManagementType groupManagementType;
        protected final String groupName;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'groupName' is null");
                throw null;
            }
            this.groupName = str;
            this.addCreatorAsOwner = false;
            this.groupExternalId = null;
            this.groupManagementType = null;
        }

        public GroupCreateArg build() {
            return new GroupCreateArg(this.groupName, this.addCreatorAsOwner, this.groupExternalId, this.groupManagementType);
        }

        public Builder withAddCreatorAsOwner(Boolean bool) {
            this.addCreatorAsOwner = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withGroupExternalId(String str) {
            this.groupExternalId = str;
            return this;
        }

        public Builder withGroupManagementType(GroupManagementType groupManagementType) {
            this.groupManagementType = groupManagementType;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupCreateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupCreateArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupCreateArg groupCreateArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                String str3 = null;
                GroupManagementType groupManagementType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("group_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("add_creator_as_owner".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("group_external_id".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("group_management_type".equals(mo4081)) {
                        groupManagementType = (GroupManagementType) StoneSerializers.nullable(GroupManagementType.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    groupCreateArg = new GroupCreateArg(str2, bool.booleanValue(), str3, groupManagementType);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(groupCreateArg, groupCreateArg.toStringMultiline());
                    return groupCreateArg;
                }
                m5288 = "Required field \"group_name\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupCreateArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupCreateArg groupCreateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group_name");
            zw1.m10443(StoneSerializers.string(), groupCreateArg.groupName, w51Var, "add_creator_as_owner").serialize((StoneSerializer) Boolean.valueOf(groupCreateArg.addCreatorAsOwner), w51Var);
            if (groupCreateArg.groupExternalId != null) {
                zw1.m10447("group_external_id", w51Var).serialize((StoneSerializer) groupCreateArg.groupExternalId, w51Var);
            }
            if (groupCreateArg.groupManagementType != null) {
                w51Var.mo5803("group_management_type");
                StoneSerializers.nullable(GroupManagementType.Serializer.INSTANCE).serialize((StoneSerializer) groupCreateArg.groupManagementType, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupCreateArg(String str) {
        this(str, false, null, null);
    }

    public GroupCreateArg(String str, boolean z, String str2, GroupManagementType groupManagementType) {
        if (str == null) {
            jk.m6316("Required value for 'groupName' is null");
            throw null;
        }
        this.groupName = str;
        this.addCreatorAsOwner = z;
        this.groupExternalId = str2;
        this.groupManagementType = groupManagementType;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        GroupCreateArg groupCreateArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.groupName) == (str2 = (groupCreateArg = (GroupCreateArg) obj).groupName) || str.equals(str2)) && this.addCreatorAsOwner == groupCreateArg.addCreatorAsOwner && ((str3 = this.groupExternalId) == (str4 = groupCreateArg.groupExternalId) || (str3 != null && str3.equals(str4))))) {
            GroupManagementType groupManagementType = this.groupManagementType;
            GroupManagementType groupManagementType2 = groupCreateArg.groupManagementType;
            if (groupManagementType == groupManagementType2) {
                return true;
            }
            if (groupManagementType != null && groupManagementType.equals(groupManagementType2)) {
                return true;
            }
        }
        return false;
    }

    public boolean getAddCreatorAsOwner() {
        return this.addCreatorAsOwner;
    }

    public String getGroupExternalId() {
        return this.groupExternalId;
    }

    public GroupManagementType getGroupManagementType() {
        return this.groupManagementType;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.groupName, Boolean.valueOf(this.addCreatorAsOwner), this.groupExternalId, this.groupManagementType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
