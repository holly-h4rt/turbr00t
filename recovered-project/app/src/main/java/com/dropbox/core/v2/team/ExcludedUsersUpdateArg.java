package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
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
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ExcludedUsersUpdateArg {
    protected final List<UserSelectorArg> users;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ExcludedUsersUpdateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExcludedUsersUpdateArg deserialize(f61 f61Var, boolean z) {
            String str;
            List list = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            while (((cu1) f61Var).f3865 == o61.f10578) {
                if (zw1.m10458("users", f61Var)) {
                    list = (List) StoneSerializers.nullable(StoneSerializers.list(UserSelectorArg.Serializer.INSTANCE)).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            ExcludedUsersUpdateArg excludedUsersUpdateArg = new ExcludedUsersUpdateArg(list);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(excludedUsersUpdateArg, excludedUsersUpdateArg.toStringMultiline());
            return excludedUsersUpdateArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExcludedUsersUpdateArg excludedUsersUpdateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (excludedUsersUpdateArg.users != null) {
                w51Var.mo5803("users");
                StoneSerializers.nullable(StoneSerializers.list(UserSelectorArg.Serializer.INSTANCE)).serialize((StoneSerializer) excludedUsersUpdateArg.users, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExcludedUsersUpdateArg() {
        this(null);
    }

    public ExcludedUsersUpdateArg(List<UserSelectorArg> list) {
        if (list != null) {
            Iterator<UserSelectorArg> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'users' is null");
                    throw null;
                }
            }
        }
        this.users = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            List<UserSelectorArg> list = this.users;
            List<UserSelectorArg> list2 = ((ExcludedUsersUpdateArg) obj).users;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public List<UserSelectorArg> getUsers() {
        return this.users;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.users});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
