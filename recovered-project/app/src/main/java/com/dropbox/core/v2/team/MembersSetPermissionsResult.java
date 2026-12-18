package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.AdminTier;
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
public class MembersSetPermissionsResult {
    protected final AdminTier role;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersSetPermissionsResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersSetPermissionsResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersSetPermissionsResult membersSetPermissionsResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                AdminTier adminTier = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_member_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("role".equals(mo4081)) {
                        adminTier = AdminTier.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"team_member_id\" missing.";
                } else {
                    if (adminTier != null) {
                        membersSetPermissionsResult = new MembersSetPermissionsResult(str2, adminTier);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(membersSetPermissionsResult, membersSetPermissionsResult.toStringMultiline());
                        return membersSetPermissionsResult;
                    }
                    m5288 = "Required field \"role\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersSetPermissionsResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersSetPermissionsResult membersSetPermissionsResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_member_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) membersSetPermissionsResult.teamMemberId, w51Var);
            w51Var.mo5803("role");
            AdminTier.Serializer.INSTANCE.serialize(membersSetPermissionsResult.role, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersSetPermissionsResult(String str, AdminTier adminTier) {
        if (str == null) {
            jk.m6316("Required value for 'teamMemberId' is null");
            throw null;
        }
        this.teamMemberId = str;
        if (adminTier != null) {
            this.role = adminTier;
        } else {
            jk.m6316("Required value for 'role' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        MembersSetPermissionsResult membersSetPermissionsResult;
        String str;
        String str2;
        AdminTier adminTier;
        AdminTier adminTier2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.teamMemberId) == (str2 = (membersSetPermissionsResult = (MembersSetPermissionsResult) obj).teamMemberId) || str.equals(str2)) && ((adminTier = this.role) == (adminTier2 = membersSetPermissionsResult.role) || adminTier.equals(adminTier2));
        }
        return true;
    }

    public AdminTier getRole() {
        return this.role;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamMemberId, this.role});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
