package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupAccessType;
import com.dropbox.core.v2.team.MemberProfile;
import com.google.android.gms.common.Scopes;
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
public class GroupMemberInfo {
    protected final GroupAccessType accessType;
    protected final MemberProfile profile;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupMemberInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupMemberInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupMemberInfo groupMemberInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                MemberProfile memberProfile = null;
                GroupAccessType groupAccessType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if (Scopes.PROFILE.equals(mo4081)) {
                        memberProfile = MemberProfile.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("access_type".equals(mo4081)) {
                        groupAccessType = GroupAccessType.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (memberProfile == null) {
                    m5288 = "Required field \"profile\" missing.";
                } else {
                    if (groupAccessType != null) {
                        groupMemberInfo = new GroupMemberInfo(memberProfile, groupAccessType);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(groupMemberInfo, groupMemberInfo.toStringMultiline());
                        return groupMemberInfo;
                    }
                    m5288 = "Required field \"access_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupMemberInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupMemberInfo groupMemberInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803(Scopes.PROFILE);
            MemberProfile.Serializer.INSTANCE.serialize((MemberProfile.Serializer) groupMemberInfo.profile, w51Var);
            w51Var.mo5803("access_type");
            GroupAccessType.Serializer.INSTANCE.serialize(groupMemberInfo.accessType, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupMemberInfo(MemberProfile memberProfile, GroupAccessType groupAccessType) {
        if (memberProfile == null) {
            jk.m6316("Required value for 'profile' is null");
            throw null;
        }
        this.profile = memberProfile;
        if (groupAccessType != null) {
            this.accessType = groupAccessType;
        } else {
            jk.m6316("Required value for 'accessType' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GroupMemberInfo groupMemberInfo;
        MemberProfile memberProfile;
        MemberProfile memberProfile2;
        GroupAccessType groupAccessType;
        GroupAccessType groupAccessType2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((memberProfile = this.profile) == (memberProfile2 = (groupMemberInfo = (GroupMemberInfo) obj).profile) || memberProfile.equals(memberProfile2)) && ((groupAccessType = this.accessType) == (groupAccessType2 = groupMemberInfo.accessType) || groupAccessType.equals(groupAccessType2));
        }
        return true;
    }

    public GroupAccessType getAccessType() {
        return this.accessType;
    }

    public MemberProfile getProfile() {
        return this.profile;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.profile, this.accessType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
