package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.AddSecondaryEmailResult;
import com.dropbox.core.v2.team.UserSelectorArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UserSecondaryEmailsResult {
    protected final List<AddSecondaryEmailResult> results;
    protected final UserSelectorArg user;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UserSecondaryEmailsResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UserSecondaryEmailsResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UserSecondaryEmailsResult userSecondaryEmailsResult = null;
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
                    } else if ("results".equals(mo4081)) {
                        list = (List) StoneSerializers.list(AddSecondaryEmailResult.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userSelectorArg == null) {
                    m5288 = "Required field \"user\" missing.";
                } else {
                    if (list != null) {
                        userSecondaryEmailsResult = new UserSecondaryEmailsResult(userSelectorArg, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(userSecondaryEmailsResult, userSecondaryEmailsResult.toStringMultiline());
                        return userSecondaryEmailsResult;
                    }
                    m5288 = "Required field \"results\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return userSecondaryEmailsResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UserSecondaryEmailsResult userSecondaryEmailsResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserSelectorArg.Serializer.INSTANCE.serialize(userSecondaryEmailsResult.user, w51Var);
            w51Var.mo5803("results");
            StoneSerializers.list(AddSecondaryEmailResult.Serializer.INSTANCE).serialize((StoneSerializer) userSecondaryEmailsResult.results, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UserSecondaryEmailsResult(UserSelectorArg userSelectorArg, List<AddSecondaryEmailResult> list) {
        if (userSelectorArg == null) {
            jk.m6316("Required value for 'user' is null");
            throw null;
        }
        this.user = userSelectorArg;
        if (list == null) {
            jk.m6316("Required value for 'results' is null");
            throw null;
        }
        Iterator<AddSecondaryEmailResult> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'results' is null");
                throw null;
            }
        }
        this.results = list;
    }

    public boolean equals(Object obj) {
        UserSecondaryEmailsResult userSecondaryEmailsResult;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        List<AddSecondaryEmailResult> list;
        List<AddSecondaryEmailResult> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((userSelectorArg = this.user) == (userSelectorArg2 = (userSecondaryEmailsResult = (UserSecondaryEmailsResult) obj).user) || userSelectorArg.equals(userSelectorArg2)) && ((list = this.results) == (list2 = userSecondaryEmailsResult.results) || list.equals(list2));
        }
        return true;
    }

    public List<AddSecondaryEmailResult> getResults() {
        return this.results;
    }

    public UserSelectorArg getUser() {
        return this.user;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.user, this.results});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
