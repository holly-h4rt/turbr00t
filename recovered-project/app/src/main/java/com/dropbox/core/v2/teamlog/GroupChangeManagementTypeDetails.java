package com.dropbox.core.v2.teamlog;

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
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GroupChangeManagementTypeDetails {
    protected final GroupManagementType newValue;
    protected final GroupManagementType previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GroupChangeManagementTypeDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupChangeManagementTypeDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupChangeManagementTypeDetails groupChangeManagementTypeDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                GroupManagementType groupManagementType = null;
                GroupManagementType groupManagementType2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        groupManagementType = GroupManagementType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        groupManagementType2 = (GroupManagementType) StoneSerializers.nullable(GroupManagementType.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (groupManagementType != null) {
                    groupChangeManagementTypeDetails = new GroupChangeManagementTypeDetails(groupManagementType, groupManagementType2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(groupChangeManagementTypeDetails, groupChangeManagementTypeDetails.toStringMultiline());
                    return groupChangeManagementTypeDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupChangeManagementTypeDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupChangeManagementTypeDetails groupChangeManagementTypeDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            GroupManagementType.Serializer serializer = GroupManagementType.Serializer.INSTANCE;
            serializer.serialize(groupChangeManagementTypeDetails.newValue, w51Var);
            if (groupChangeManagementTypeDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) groupChangeManagementTypeDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupChangeManagementTypeDetails(GroupManagementType groupManagementType) {
        this(groupManagementType, null);
    }

    public GroupChangeManagementTypeDetails(GroupManagementType groupManagementType, GroupManagementType groupManagementType2) {
        if (groupManagementType == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = groupManagementType;
        this.previousValue = groupManagementType2;
    }

    public boolean equals(Object obj) {
        GroupChangeManagementTypeDetails groupChangeManagementTypeDetails;
        GroupManagementType groupManagementType;
        GroupManagementType groupManagementType2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((groupManagementType = this.newValue) == (groupManagementType2 = (groupChangeManagementTypeDetails = (GroupChangeManagementTypeDetails) obj).newValue) || groupManagementType.equals(groupManagementType2))) {
            GroupManagementType groupManagementType3 = this.previousValue;
            GroupManagementType groupManagementType4 = groupChangeManagementTypeDetails.previousValue;
            if (groupManagementType3 == groupManagementType4) {
                return true;
            }
            if (groupManagementType3 != null && groupManagementType3.equals(groupManagementType4)) {
                return true;
            }
        }
        return false;
    }

    public GroupManagementType getNewValue() {
        return this.newValue;
    }

    public GroupManagementType getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
