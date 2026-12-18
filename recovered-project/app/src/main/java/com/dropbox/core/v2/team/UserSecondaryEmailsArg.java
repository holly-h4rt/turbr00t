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
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UserSecondaryEmailsArg {
    protected final List<String> secondaryEmails;
    protected final UserSelectorArg user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UserSecondaryEmailsArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserSecondaryEmailsArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UserSecondaryEmailsArg userSecondaryEmailsArg = null;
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
                    } else if ("secondary_emails".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userSelectorArg == null) {
                    m5288 = "Required field \"user\" missing.";
                } else {
                    if (list != null) {
                        userSecondaryEmailsArg = new UserSecondaryEmailsArg(userSelectorArg, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(userSecondaryEmailsArg, userSecondaryEmailsArg.toStringMultiline());
                        return userSecondaryEmailsArg;
                    }
                    m5288 = "Required field \"secondary_emails\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return userSecondaryEmailsArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserSecondaryEmailsArg userSecondaryEmailsArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserSelectorArg.Serializer.INSTANCE.serialize(userSecondaryEmailsArg.user, w51Var);
            vs1.m9753("secondary_emails", w51Var).serialize((StoneSerializer) userSecondaryEmailsArg.secondaryEmails, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserSecondaryEmailsArg(UserSelectorArg userSelectorArg, List<String> list) {
        if (userSelectorArg == null) {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
        this.user = userSelectorArg;
        if (list == null) {
            jk.m6316("Required value for 'secondaryEmails' is null");
            throw null;
        }
        for (String str : list) {
            if (str == null) {
                jk.m6316("An item in list 'secondaryEmails' is null");
                throw null;
            }
            if (str.length() > 255) {
                jk.m6316("Stringan item in list 'secondaryEmails' is longer than 255");
                throw null;
            }
            if (!Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                jk.m6316("Stringan item in list 'secondaryEmails' does not match pattern");
                throw null;
            }
        }
        this.secondaryEmails = list;
    }

    public boolean equals(Object obj) {
        UserSecondaryEmailsArg userSecondaryEmailsArg;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((userSelectorArg = this.user) == (userSelectorArg2 = (userSecondaryEmailsArg = (UserSecondaryEmailsArg) obj).user) || userSelectorArg.equals(userSelectorArg2)) && ((list = this.secondaryEmails) == (list2 = userSecondaryEmailsArg.secondaryEmails) || list.equals(list2));
        }
        return true;
    }

    public List<String> getSecondaryEmails() {
        return this.secondaryEmails;
    }

    public UserSelectorArg getUser() {
        return this.user;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.user, this.secondaryEmails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
