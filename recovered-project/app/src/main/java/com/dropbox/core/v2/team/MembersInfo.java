package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersInfo {
    protected final long permanentlyDeletedUsers;
    protected final List<String> teamMemberIds;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersInfo membersInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_member_ids".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("permanently_deleted_users".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list == null) {
                    m5288 = "Required field \"team_member_ids\" missing.";
                } else {
                    if (l != null) {
                        membersInfo = new MembersInfo(list, l.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(membersInfo, membersInfo.toStringMultiline());
                        return membersInfo;
                    }
                    m5288 = "Required field \"permanently_deleted_users\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersInfo membersInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("team_member_ids", w51Var).serialize((StoneSerializer) membersInfo.teamMemberIds, w51Var);
            w51Var.mo5803("permanently_deleted_users");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(membersInfo.permanentlyDeletedUsers), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersInfo(List<String> list, long j) {
        if (list == null) {
            jk.m6316("Required value for 'teamMemberIds' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'teamMemberIds' is null");
                throw null;
            }
        }
        this.teamMemberIds = list;
        this.permanentlyDeletedUsers = j;
    }

    public boolean equals(Object obj) {
        MembersInfo membersInfo;
        List<String> list;
        List<String> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.teamMemberIds) == (list2 = (membersInfo = (MembersInfo) obj).teamMemberIds) || list.equals(list2)) && this.permanentlyDeletedUsers == membersInfo.permanentlyDeletedUsers;
        }
        return true;
    }

    public long getPermanentlyDeletedUsers() {
        return this.permanentlyDeletedUsers;
    }

    public List<String> getTeamMemberIds() {
        return this.teamMemberIds;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamMemberIds, Long.valueOf(this.permanentlyDeletedUsers)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
