package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.MemberAddV2Arg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersAddV2Arg extends MembersAddArgBase {
    protected final List<MemberAddV2Arg> newMembers;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersAddV2Arg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersAddV2Arg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersAddV2Arg membersAddV2Arg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_members".equals(mo4081)) {
                        list = (List) StoneSerializers.list(MemberAddV2Arg.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("force_async".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    membersAddV2Arg = new MembersAddV2Arg(list, bool.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(membersAddV2Arg, membersAddV2Arg.toStringMultiline());
                    return membersAddV2Arg;
                }
                m5288 = "Required field \"new_members\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersAddV2Arg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersAddV2Arg membersAddV2Arg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_members");
            vs1.m9739(StoneSerializers.list(MemberAddV2Arg.Serializer.INSTANCE), membersAddV2Arg.newMembers, w51Var, "force_async").serialize((StoneSerializer) Boolean.valueOf(membersAddV2Arg.forceAsync), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersAddV2Arg(List<MemberAddV2Arg> list) {
        this(list, false);
    }

    public MembersAddV2Arg(List<MemberAddV2Arg> list, boolean z) {
        super(z);
        if (list == null) {
            jk.m6316("Required value for 'newMembers' is null");
            throw null;
        }
        Iterator<MemberAddV2Arg> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'newMembers' is null");
                throw null;
            }
        }
        this.newMembers = list;
    }

    @Override // com.dropbox.core.v2.team.MembersAddArgBase
    public boolean equals(Object obj) {
        MembersAddV2Arg membersAddV2Arg;
        List<MemberAddV2Arg> list;
        List<MemberAddV2Arg> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.newMembers) == (list2 = (membersAddV2Arg = (MembersAddV2Arg) obj).newMembers) || list.equals(list2)) && this.forceAsync == membersAddV2Arg.forceAsync;
        }
        return true;
    }

    @Override // com.dropbox.core.v2.team.MembersAddArgBase
    public boolean getForceAsync() {
        return this.forceAsync;
    }

    public List<MemberAddV2Arg> getNewMembers() {
        return this.newMembers;
    }

    @Override // com.dropbox.core.v2.team.MembersAddArgBase
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.newMembers});
    }

    @Override // com.dropbox.core.v2.team.MembersAddArgBase
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.MembersAddArgBase
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
