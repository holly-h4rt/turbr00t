package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.sharing.SharedFileMembers;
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
public class ListFileMembersCountResult {
    protected final long memberCount;
    protected final SharedFileMembers members;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ListFileMembersCountResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ListFileMembersCountResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ListFileMembersCountResult listFileMembersCountResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                SharedFileMembers sharedFileMembers = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("members".equals(mo4081)) {
                        sharedFileMembers = SharedFileMembers.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("member_count".equals(mo4081)) {
                        l = StoneSerializers.uInt32().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (sharedFileMembers == null) {
                    m5288 = "Required field \"members\" missing.";
                } else {
                    if (l != null) {
                        listFileMembersCountResult = new ListFileMembersCountResult(sharedFileMembers, l.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(listFileMembersCountResult, listFileMembersCountResult.toStringMultiline());
                        return listFileMembersCountResult;
                    }
                    m5288 = "Required field \"member_count\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return listFileMembersCountResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ListFileMembersCountResult listFileMembersCountResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("members");
            SharedFileMembers.Serializer.INSTANCE.serialize((SharedFileMembers.Serializer) listFileMembersCountResult.members, w51Var);
            w51Var.mo5803("member_count");
            StoneSerializers.uInt32().serialize((StoneSerializer<Long>) Long.valueOf(listFileMembersCountResult.memberCount), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ListFileMembersCountResult(SharedFileMembers sharedFileMembers, long j) {
        if (sharedFileMembers == null) {
            jk.m6316("Required value for 'members' is null");
            throw null;
        }
        this.members = sharedFileMembers;
        this.memberCount = j;
    }

    public boolean equals(Object obj) {
        ListFileMembersCountResult listFileMembersCountResult;
        SharedFileMembers sharedFileMembers;
        SharedFileMembers sharedFileMembers2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((sharedFileMembers = this.members) == (sharedFileMembers2 = (listFileMembersCountResult = (ListFileMembersCountResult) obj).members) || sharedFileMembers.equals(sharedFileMembers2)) && this.memberCount == listFileMembersCountResult.memberCount;
        }
        return true;
    }

    public long getMemberCount() {
        return this.memberCount;
    }

    public SharedFileMembers getMembers() {
        return this.members;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.members, Long.valueOf(this.memberCount)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
