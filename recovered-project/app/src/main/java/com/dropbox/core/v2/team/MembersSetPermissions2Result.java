package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.TeamMemberRole;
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
public class MembersSetPermissions2Result {
    protected final List<TeamMemberRole> roles;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersSetPermissions2Result> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersSetPermissions2Result deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersSetPermissions2Result membersSetPermissions2Result = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_member_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("roles".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(TeamMemberRole.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    membersSetPermissions2Result = new MembersSetPermissions2Result(str2, list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(membersSetPermissions2Result, membersSetPermissions2Result.toStringMultiline());
                    return membersSetPermissions2Result;
                }
                m5288 = "Required field \"team_member_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersSetPermissions2Result;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersSetPermissions2Result membersSetPermissions2Result, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_member_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) membersSetPermissions2Result.teamMemberId, w51Var);
            if (membersSetPermissions2Result.roles != null) {
                w51Var.mo5803("roles");
                StoneSerializers.nullable(StoneSerializers.list(TeamMemberRole.Serializer.INSTANCE)).serialize((StoneSerializer) membersSetPermissions2Result.roles, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersSetPermissions2Result(String str) {
        this(str, null);
    }

    public MembersSetPermissions2Result(String str, List<TeamMemberRole> list) {
        if (str == null) {
            jk.m6316("Required value for 'teamMemberId' is null");
            throw null;
        }
        this.teamMemberId = str;
        if (list != null) {
            Iterator<TeamMemberRole> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'roles' is null");
                    throw null;
                }
            }
        }
        this.roles = list;
    }

    public boolean equals(Object obj) {
        MembersSetPermissions2Result membersSetPermissions2Result;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.teamMemberId) == (str2 = (membersSetPermissions2Result = (MembersSetPermissions2Result) obj).teamMemberId) || str.equals(str2))) {
            List<TeamMemberRole> list = this.roles;
            List<TeamMemberRole> list2 = membersSetPermissions2Result.roles;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public List<TeamMemberRole> getRoles() {
        return this.roles;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamMemberId, this.roles});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
