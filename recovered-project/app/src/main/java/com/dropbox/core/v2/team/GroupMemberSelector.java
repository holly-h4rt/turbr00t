package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupSelector;
import com.dropbox.core.v2.team.UserSelectorArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class GroupMemberSelector {
    protected final GroupSelector group;
    protected final UserSelectorArg user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupMemberSelector> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupMemberSelector deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupMemberSelector groupMemberSelector = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                GroupSelector groupSelector = null;
                UserSelectorArg userSelectorArg = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("group".equals(mo4081)) {
                        groupSelector = GroupSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("user".equals(mo4081)) {
                        userSelectorArg = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (groupSelector == null) {
                    m5288 = "Required field \"group\" missing.";
                } else {
                    if (userSelectorArg != null) {
                        groupMemberSelector = new GroupMemberSelector(groupSelector, userSelectorArg);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(groupMemberSelector, groupMemberSelector.toStringMultiline());
                        return groupMemberSelector;
                    }
                    m5288 = "Required field \"user\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupMemberSelector;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupMemberSelector groupMemberSelector, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group");
            GroupSelector.Serializer.INSTANCE.serialize(groupMemberSelector.group, w51Var);
            w51Var.mo5803("user");
            UserSelectorArg.Serializer.INSTANCE.serialize(groupMemberSelector.user, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupMemberSelector(GroupSelector groupSelector, UserSelectorArg userSelectorArg) {
        if (groupSelector == null) {
            jk.m6316("Required value for 'group' is null");
            throw null;
        }
        this.group = groupSelector;
        if (userSelectorArg != null) {
            this.user = userSelectorArg;
        } else {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GroupMemberSelector groupMemberSelector;
        GroupSelector groupSelector;
        GroupSelector groupSelector2;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((groupSelector = this.group) == (groupSelector2 = (groupMemberSelector = (GroupMemberSelector) obj).group) || groupSelector.equals(groupSelector2)) && ((userSelectorArg = this.user) == (userSelectorArg2 = groupMemberSelector.user) || userSelectorArg.equals(userSelectorArg2));
        }
        return true;
    }

    public GroupSelector getGroup() {
        return this.group;
    }

    public UserSelectorArg getUser() {
        return this.user;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.group, this.user});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
