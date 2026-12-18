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
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TeamMemberRole {
    protected final String description;
    protected final String name;
    protected final String roleId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<TeamMemberRole> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TeamMemberRole deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TeamMemberRole teamMemberRole = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("role_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("description".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"role_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (str4 != null) {
                        teamMemberRole = new TeamMemberRole(str2, str3, str4);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(teamMemberRole, teamMemberRole.toStringMultiline());
                        return teamMemberRole;
                    }
                    m5288 = "Required field \"description\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return teamMemberRole;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TeamMemberRole teamMemberRole, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("role_id");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), teamMemberRole.roleId, w51Var, "name"), teamMemberRole.name, w51Var, "description").serialize((StoneSerializer) teamMemberRole.description, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TeamMemberRole(String str, String str2, String str3) {
        if (str == null) {
            jk.m6316("Required value for 'roleId' is null");
            throw null;
        }
        if (str.length() > 128) {
            jk.m6316("String 'roleId' is longer than 128");
            throw null;
        }
        if (!Pattern.matches("pid_dbtmr:.*", str)) {
            jk.m6316("String 'roleId' does not match pattern");
            throw null;
        }
        this.roleId = str;
        if (str2 == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        if (str2.length() > 32) {
            jk.m6316("String 'name' is longer than 32");
            throw null;
        }
        this.name = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'description' is null");
            throw null;
        }
        if (str3.length() <= 256) {
            this.description = str3;
        } else {
            jk.m6316("String 'description' is longer than 256");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        TeamMemberRole teamMemberRole;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.roleId) == (str2 = (teamMemberRole = (TeamMemberRole) obj).roleId) || str.equals(str2)) && (((str3 = this.name) == (str4 = teamMemberRole.name) || str3.equals(str4)) && ((str5 = this.description) == (str6 = teamMemberRole.description) || str5.equals(str6)));
        }
        return true;
    }

    public String getDescription() {
        return this.description;
    }

    public String getName() {
        return this.name;
    }

    public String getRoleId() {
        return this.roleId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.roleId, this.name, this.description});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
