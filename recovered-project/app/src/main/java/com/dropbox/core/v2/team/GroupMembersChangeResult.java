package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupFullInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupMembersChangeResult {
    protected final String asyncJobId;
    protected final GroupFullInfo groupInfo;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupMembersChangeResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupMembersChangeResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupMembersChangeResult groupMembersChangeResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                GroupFullInfo groupFullInfo = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("group_info".equals(mo4081)) {
                        groupFullInfo = GroupFullInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("async_job_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (groupFullInfo == null) {
                    m5288 = "Required field \"group_info\" missing.";
                } else {
                    if (str2 != null) {
                        groupMembersChangeResult = new GroupMembersChangeResult(groupFullInfo, str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(groupMembersChangeResult, groupMembersChangeResult.toStringMultiline());
                        return groupMembersChangeResult;
                    }
                    m5288 = "Required field \"async_job_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupMembersChangeResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupMembersChangeResult groupMembersChangeResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group_info");
            GroupFullInfo.Serializer.INSTANCE.serialize((GroupFullInfo.Serializer) groupMembersChangeResult.groupInfo, w51Var);
            w51Var.mo5803("async_job_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) groupMembersChangeResult.asyncJobId, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupMembersChangeResult(GroupFullInfo groupFullInfo, String str) {
        if (groupFullInfo == null) {
            jk.m6316("Required value for 'groupInfo' is null");
            throw null;
        }
        this.groupInfo = groupFullInfo;
        if (str == null) {
            jk.m6316("Required value for 'asyncJobId' is null");
            throw null;
        }
        if (str.length() >= 1) {
            this.asyncJobId = str;
        } else {
            jk.m6316("String 'asyncJobId' is shorter than 1");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GroupMembersChangeResult groupMembersChangeResult;
        GroupFullInfo groupFullInfo;
        GroupFullInfo groupFullInfo2;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((groupFullInfo = this.groupInfo) == (groupFullInfo2 = (groupMembersChangeResult = (GroupMembersChangeResult) obj).groupInfo) || groupFullInfo.equals(groupFullInfo2)) && ((str = this.asyncJobId) == (str2 = groupMembersChangeResult.asyncJobId) || str.equals(str2));
        }
        return true;
    }

    public String getAsyncJobId() {
        return this.asyncJobId;
    }

    public GroupFullInfo getGroupInfo() {
        return this.groupInfo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.groupInfo, this.asyncJobId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
