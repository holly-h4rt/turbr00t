package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.UserSelectorArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersSetPermissions2Arg {
    protected final List<String> newRoles;
    protected final UserSelectorArg user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersSetPermissions2Arg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersSetPermissions2Arg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersSetPermissions2Arg membersSetPermissions2Arg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UserSelectorArg userSelectorArg = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("user".equals(mo4081)) {
                        userSelectorArg = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_roles".equals(mo4081)) {
                        list = (List) zw1.m10452(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userSelectorArg != null) {
                    membersSetPermissions2Arg = new MembersSetPermissions2Arg(userSelectorArg, list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(membersSetPermissions2Arg, membersSetPermissions2Arg.toStringMultiline());
                    return membersSetPermissions2Arg;
                }
                m5288 = "Required field \"user\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersSetPermissions2Arg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersSetPermissions2Arg membersSetPermissions2Arg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserSelectorArg.Serializer.INSTANCE.serialize(membersSetPermissions2Arg.user, w51Var);
            if (membersSetPermissions2Arg.newRoles != null) {
                zw1.m10454("new_roles", w51Var).serialize((StoneSerializer) membersSetPermissions2Arg.newRoles, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersSetPermissions2Arg(UserSelectorArg userSelectorArg) {
        this(userSelectorArg, null);
    }

    public MembersSetPermissions2Arg(UserSelectorArg userSelectorArg, List<String> list) {
        if (userSelectorArg == null) {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
        this.user = userSelectorArg;
        if (list != null) {
            if (list.size() > 1) {
                jk.m6316("List 'newRoles' has more than 1 items");
                throw null;
            }
            for (String str : list) {
                if (str == null) {
                    jk.m6316("An item in list 'newRoles' is null");
                    throw null;
                }
                if (str.length() > 128) {
                    jk.m6316("Stringan item in list 'newRoles' is longer than 128");
                    throw null;
                }
                if (!Pattern.matches("pid_dbtmr:.*", str)) {
                    jk.m6316("Stringan item in list 'newRoles' does not match pattern");
                    throw null;
                }
            }
        }
        this.newRoles = list;
    }

    public boolean equals(Object obj) {
        MembersSetPermissions2Arg membersSetPermissions2Arg;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((userSelectorArg = this.user) == (userSelectorArg2 = (membersSetPermissions2Arg = (MembersSetPermissions2Arg) obj).user) || userSelectorArg.equals(userSelectorArg2))) {
            List<String> list = this.newRoles;
            List<String> list2 = membersSetPermissions2Arg.newRoles;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getNewRoles() {
        return this.newRoles;
    }

    public UserSelectorArg getUser() {
        return this.user;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.user, this.newRoles});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
