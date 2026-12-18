package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.MembersGetInfoItemV2;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersGetInfoV2Result {
    protected final List<MembersGetInfoItemV2> membersInfo;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersGetInfoV2Result> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersGetInfoV2Result deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersGetInfoV2Result membersGetInfoV2Result = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("members_info", f61Var)) {
                        list = (List) StoneSerializers.list(MembersGetInfoItemV2.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    membersGetInfoV2Result = new MembersGetInfoV2Result(list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(membersGetInfoV2Result, membersGetInfoV2Result.toStringMultiline());
                    return membersGetInfoV2Result;
                }
                m5288 = "Required field \"members_info\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersGetInfoV2Result;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersGetInfoV2Result membersGetInfoV2Result, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("members_info");
            StoneSerializers.list(MembersGetInfoItemV2.Serializer.INSTANCE).serialize((StoneSerializer) membersGetInfoV2Result.membersInfo, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersGetInfoV2Result(List<MembersGetInfoItemV2> list) {
        if (list == null) {
            jk.m6316("Required value for 'membersInfo' is null");
            throw null;
        }
        Iterator<MembersGetInfoItemV2> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'membersInfo' is null");
                throw null;
            }
        }
        this.membersInfo = list;
    }

    public boolean equals(Object obj) {
        List<MembersGetInfoItemV2> list;
        List<MembersGetInfoItemV2> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.membersInfo) == (list2 = ((MembersGetInfoV2Result) obj).membersInfo) || list.equals(list2));
        }
        return true;
    }

    public List<MembersGetInfoItemV2> getMembersInfo() {
        return this.membersInfo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.membersInfo});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
