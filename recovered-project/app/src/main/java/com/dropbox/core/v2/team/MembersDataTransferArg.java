package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.UserSelectorArg;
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
public class MembersDataTransferArg extends MembersDeactivateBaseArg {
    protected final UserSelectorArg transferAdminId;
    protected final UserSelectorArg transferDestId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersDataTransferArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersDataTransferArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            MembersDataTransferArg membersDataTransferArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                UserSelectorArg userSelectorArg = null;
                UserSelectorArg userSelectorArg2 = null;
                UserSelectorArg userSelectorArg3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("user".equals(mo4081)) {
                        userSelectorArg = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("transfer_dest_id".equals(mo4081)) {
                        userSelectorArg2 = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("transfer_admin_id".equals(mo4081)) {
                        userSelectorArg3 = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userSelectorArg == null) {
                    m5288 = "Required field \"user\" missing.";
                } else if (userSelectorArg2 == null) {
                    m5288 = "Required field \"transfer_dest_id\" missing.";
                } else {
                    if (userSelectorArg3 != null) {
                        membersDataTransferArg = new MembersDataTransferArg(userSelectorArg, userSelectorArg2, userSelectorArg3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(membersDataTransferArg, membersDataTransferArg.toStringMultiline());
                        return membersDataTransferArg;
                    }
                    m5288 = "Required field \"transfer_admin_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return membersDataTransferArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersDataTransferArg membersDataTransferArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserSelectorArg.Serializer serializer = UserSelectorArg.Serializer.INSTANCE;
            serializer.serialize(membersDataTransferArg.user, w51Var);
            w51Var.mo5803("transfer_dest_id");
            serializer.serialize(membersDataTransferArg.transferDestId, w51Var);
            w51Var.mo5803("transfer_admin_id");
            serializer.serialize(membersDataTransferArg.transferAdminId, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersDataTransferArg(UserSelectorArg userSelectorArg, UserSelectorArg userSelectorArg2, UserSelectorArg userSelectorArg3) {
        super(userSelectorArg);
        if (userSelectorArg2 == null) {
            jk.m6316("Required value for 'transferDestId' is null");
            throw null;
        }
        this.transferDestId = userSelectorArg2;
        if (userSelectorArg3 != null) {
            this.transferAdminId = userSelectorArg3;
        } else {
            jk.m6316("Required value for 'transferAdminId' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public boolean equals(Object obj) {
        MembersDataTransferArg membersDataTransferArg;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        UserSelectorArg userSelectorArg3;
        UserSelectorArg userSelectorArg4;
        UserSelectorArg userSelectorArg5;
        UserSelectorArg userSelectorArg6;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((userSelectorArg = this.user) == (userSelectorArg2 = (membersDataTransferArg = (MembersDataTransferArg) obj).user) || userSelectorArg.equals(userSelectorArg2)) && (((userSelectorArg3 = this.transferDestId) == (userSelectorArg4 = membersDataTransferArg.transferDestId) || userSelectorArg3.equals(userSelectorArg4)) && ((userSelectorArg5 = this.transferAdminId) == (userSelectorArg6 = membersDataTransferArg.transferAdminId) || userSelectorArg5.equals(userSelectorArg6)));
        }
        return true;
    }

    public UserSelectorArg getTransferAdminId() {
        return this.transferAdminId;
    }

    public UserSelectorArg getTransferDestId() {
        return this.transferDestId;
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public UserSelectorArg getUser() {
        return this.user;
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.transferDestId, this.transferAdminId});
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
