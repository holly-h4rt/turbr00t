package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
/* loaded from: classes2.dex */
public class GroupLogInfo {
    protected final String displayName;
    protected final String externalId;
    protected final String groupId;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final String displayName;
        protected String externalId;
        protected String groupId;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'displayName' is null");
                throw null;
            }
            this.displayName = str;
            this.groupId = null;
            this.externalId = null;
        }

        public GroupLogInfo build() {
            return new GroupLogInfo(this.displayName, this.groupId, this.externalId);
        }

        public Builder withExternalId(String str) {
            this.externalId = str;
            return this;
        }

        public Builder withGroupId(String str) {
            this.groupId = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GroupLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupLogInfo groupLogInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("display_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("group_id".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("external_id".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    groupLogInfo = new GroupLogInfo(str2, str3, str4);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(groupLogInfo, groupLogInfo.toStringMultiline());
                    return groupLogInfo;
                }
                m5288 = "Required field \"display_name\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupLogInfo groupLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("display_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) groupLogInfo.displayName, w51Var);
            if (groupLogInfo.groupId != null) {
                zw1.m10447("group_id", w51Var).serialize((StoneSerializer) groupLogInfo.groupId, w51Var);
            }
            if (groupLogInfo.externalId != null) {
                zw1.m10447("external_id", w51Var).serialize((StoneSerializer) groupLogInfo.externalId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupLogInfo(String str) {
        this(str, null, null);
    }

    public GroupLogInfo(String str, String str2, String str3) {
        this.groupId = str2;
        if (str == null) {
            jk.m6316("Required value for 'displayName' is null");
            throw null;
        }
        this.displayName = str;
        this.externalId = str3;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        GroupLogInfo groupLogInfo;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.displayName) == (str2 = (groupLogInfo = (GroupLogInfo) obj).displayName) || str.equals(str2)) && ((str3 = this.groupId) == (str4 = groupLogInfo.groupId) || (str3 != null && str3.equals(str4))))) {
            String str5 = this.externalId;
            String str6 = groupLogInfo.externalId;
            if (str5 == str6) {
                return true;
            }
            if (str5 != null && str5.equals(str6)) {
                return true;
            }
        }
        return false;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getExternalId() {
        return this.externalId;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.groupId, this.displayName, this.externalId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
