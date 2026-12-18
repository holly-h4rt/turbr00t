package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.GroupSelector;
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
public class GroupsMembersListArg {
    protected final GroupSelector group;
    protected final long limit;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GroupsMembersListArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GroupsMembersListArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GroupsMembersListArg groupsMembersListArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = 1000L;
                GroupSelector groupSelector = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("group".equals(mo4081)) {
                        groupSelector = GroupSelector.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("limit".equals(mo4081)) {
                        l = StoneSerializers.uInt32().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (groupSelector != null) {
                    groupsMembersListArg = new GroupsMembersListArg(groupSelector, l.longValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(groupsMembersListArg, groupsMembersListArg.toStringMultiline());
                    return groupsMembersListArg;
                }
                m5288 = "Required field \"group\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return groupsMembersListArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GroupsMembersListArg groupsMembersListArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("group");
            GroupSelector.Serializer.INSTANCE.serialize(groupsMembersListArg.group, w51Var);
            w51Var.mo5803("limit");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(groupsMembersListArg.limit), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GroupsMembersListArg(GroupSelector groupSelector) {
        this(groupSelector, 1000L);
    }

    public GroupsMembersListArg(GroupSelector groupSelector, long j) {
        if (groupSelector == null) {
            jk.m6316("Required value for 'group' is null");
            throw null;
        }
        this.group = groupSelector;
        if (j < 1) {
            jk.m6316("Number 'limit' is smaller than 1L");
            throw null;
        }
        if (j <= 1000) {
            this.limit = j;
        } else {
            jk.m6316("Number 'limit' is larger than 1000L");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GroupsMembersListArg groupsMembersListArg;
        GroupSelector groupSelector;
        GroupSelector groupSelector2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((groupSelector = this.group) == (groupSelector2 = (groupsMembersListArg = (GroupsMembersListArg) obj).group) || groupSelector.equals(groupSelector2)) && this.limit == groupsMembersListArg.limit;
        }
        return true;
    }

    public GroupSelector getGroup() {
        return this.group;
    }

    public long getLimit() {
        return this.limit;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.group, Long.valueOf(this.limit)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
