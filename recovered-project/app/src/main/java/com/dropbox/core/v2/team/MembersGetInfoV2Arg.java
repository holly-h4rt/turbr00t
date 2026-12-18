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
public class MembersGetInfoV2Arg {
    protected final List<UserSelectorArg> members;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersGetInfoV2Arg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersGetInfoV2Arg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersGetInfoV2Arg membersGetInfoV2Arg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("members", f61Var)) {
                        list = (List) StoneSerializers.list(UserSelectorArg.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    membersGetInfoV2Arg = new MembersGetInfoV2Arg(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(membersGetInfoV2Arg, membersGetInfoV2Arg.toStringMultiline());
                    return membersGetInfoV2Arg;
                }
                m5288 = "Required field \"members\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersGetInfoV2Arg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersGetInfoV2Arg membersGetInfoV2Arg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("members");
            StoneSerializers.list(UserSelectorArg.Serializer.INSTANCE).serialize((StoneSerializer) membersGetInfoV2Arg.members, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersGetInfoV2Arg(List<UserSelectorArg> list) {
        if (list == null) {
            jk.m6316("Required value for 'members' is null");
            throw null;
        }
        Iterator<UserSelectorArg> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'members' is null");
                throw null;
            }
        }
        this.members = list;
    }

    public boolean equals(Object obj) {
        List<UserSelectorArg> list;
        List<UserSelectorArg> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.members) == (list2 = ((MembersGetInfoV2Arg) obj).members) || list.equals(list2));
        }
        return true;
    }

    public List<UserSelectorArg> getMembers() {
        return this.members;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.members});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
