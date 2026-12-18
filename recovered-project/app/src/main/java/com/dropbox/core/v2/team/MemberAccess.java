package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupAccessType;
import com.dropbox.core.v2.team.UserSelectorArg;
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
public class MemberAccess {
    protected final GroupAccessType accessType;
    protected final UserSelectorArg user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MemberAccess> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberAccess deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MemberAccess memberAccess = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UserSelectorArg userSelectorArg = null;
                GroupAccessType groupAccessType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("user".equals(mo4081)) {
                        userSelectorArg = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("access_type".equals(mo4081)) {
                        groupAccessType = GroupAccessType.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userSelectorArg == null) {
                    m5288 = "Required field \"user\" missing.";
                } else {
                    if (groupAccessType != null) {
                        memberAccess = new MemberAccess(userSelectorArg, groupAccessType);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(memberAccess, memberAccess.toStringMultiline());
                        return memberAccess;
                    }
                    m5288 = "Required field \"access_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return memberAccess;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberAccess memberAccess, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserSelectorArg.Serializer.INSTANCE.serialize(memberAccess.user, w51Var);
            w51Var.mo5803("access_type");
            GroupAccessType.Serializer.INSTANCE.serialize(memberAccess.accessType, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberAccess(UserSelectorArg userSelectorArg, GroupAccessType groupAccessType) {
        if (userSelectorArg == null) {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
        this.user = userSelectorArg;
        if (groupAccessType != null) {
            this.accessType = groupAccessType;
        } else {
            jk.m6316("Required value for 'accessType' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        MemberAccess memberAccess;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        GroupAccessType groupAccessType;
        GroupAccessType groupAccessType2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((userSelectorArg = this.user) == (userSelectorArg2 = (memberAccess = (MemberAccess) obj).user) || userSelectorArg.equals(userSelectorArg2)) && ((groupAccessType = this.accessType) == (groupAccessType2 = memberAccess.accessType) || groupAccessType.equals(groupAccessType2));
        }
        return true;
    }

    public GroupAccessType getAccessType() {
        return this.accessType;
    }

    public UserSelectorArg getUser() {
        return this.user;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.user, this.accessType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
