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
import i.vs1;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class MembersRemoveArg extends MembersDeactivateArg {
    protected final boolean keepAccount;
    protected final boolean retainTeamShares;
    protected final UserSelectorArg transferAdminId;
    protected final UserSelectorArg transferDestId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected boolean keepAccount;
        protected boolean retainTeamShares;
        protected UserSelectorArg transferAdminId;
        protected UserSelectorArg transferDestId;
        protected final UserSelectorArg user;
        protected boolean wipeData;

        public Builder(UserSelectorArg userSelectorArg) {
            if (userSelectorArg == null) {
                jk.m6316("Required value for 'user' is null");
                throw null;
            }
            this.user = userSelectorArg;
            this.wipeData = true;
            this.transferDestId = null;
            this.transferAdminId = null;
            this.keepAccount = false;
            this.retainTeamShares = false;
        }

        public MembersRemoveArg build() {
            return new MembersRemoveArg(this.user, this.wipeData, this.transferDestId, this.transferAdminId, this.keepAccount, this.retainTeamShares);
        }

        public Builder withKeepAccount(Boolean bool) {
            this.keepAccount = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withRetainTeamShares(Boolean bool) {
            this.retainTeamShares = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withTransferAdminId(UserSelectorArg userSelectorArg) {
            this.transferAdminId = userSelectorArg;
            return this;
        }

        public Builder withTransferDestId(UserSelectorArg userSelectorArg) {
            this.transferDestId = userSelectorArg;
            return this;
        }

        public Builder withWipeData(Boolean bool) {
            this.wipeData = bool != null ? bool.booleanValue() : true;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MembersRemoveArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MembersRemoveArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = Boolean.FALSE;
                UserSelectorArg userSelectorArg = null;
                UserSelectorArg userSelectorArg2 = null;
                UserSelectorArg userSelectorArg3 = null;
                Boolean bool3 = bool2;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("user".equals(mo4081)) {
                        userSelectorArg = UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("wipe_data".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("transfer_dest_id".equals(mo4081)) {
                        userSelectorArg2 = (UserSelectorArg) StoneSerializers.nullable(UserSelectorArg.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("transfer_admin_id".equals(mo4081)) {
                        userSelectorArg3 = (UserSelectorArg) StoneSerializers.nullable(UserSelectorArg.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("keep_account".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("retain_team_shares".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (userSelectorArg != null) {
                    MembersRemoveArg membersRemoveArg = new MembersRemoveArg(userSelectorArg, bool.booleanValue(), userSelectorArg2, userSelectorArg3, bool2.booleanValue(), bool3.booleanValue());
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(membersRemoveArg, membersRemoveArg.toStringMultiline());
                    return membersRemoveArg;
                }
                m5288 = "Required field \"user\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MembersRemoveArg membersRemoveArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("user");
            UserSelectorArg.Serializer serializer = UserSelectorArg.Serializer.INSTANCE;
            serializer.serialize(membersRemoveArg.user, w51Var);
            w51Var.mo5803("wipe_data");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(membersRemoveArg.wipeData), w51Var);
            if (membersRemoveArg.transferDestId != null) {
                w51Var.mo5803("transfer_dest_id");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) membersRemoveArg.transferDestId, w51Var);
            }
            if (membersRemoveArg.transferAdminId != null) {
                w51Var.mo5803("transfer_admin_id");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) membersRemoveArg.transferAdminId, w51Var);
            }
            w51Var.mo5803("keep_account");
            vs1.m9744(membersRemoveArg.keepAccount, StoneSerializers.boolean_(), w51Var, "retain_team_shares").serialize((StoneSerializer) Boolean.valueOf(membersRemoveArg.retainTeamShares), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MembersRemoveArg(UserSelectorArg userSelectorArg) {
        this(userSelectorArg, true, null, null, false, false);
    }

    public MembersRemoveArg(UserSelectorArg userSelectorArg, boolean z, UserSelectorArg userSelectorArg2, UserSelectorArg userSelectorArg3, boolean z2, boolean z3) {
        super(userSelectorArg, z);
        this.transferDestId = userSelectorArg2;
        this.transferAdminId = userSelectorArg3;
        this.keepAccount = z2;
        this.retainTeamShares = z3;
    }

    public static Builder newBuilder(UserSelectorArg userSelectorArg) {
        return new Builder(userSelectorArg);
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateArg, com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public boolean equals(Object obj) {
        MembersRemoveArg membersRemoveArg;
        UserSelectorArg userSelectorArg;
        UserSelectorArg userSelectorArg2;
        UserSelectorArg userSelectorArg3;
        UserSelectorArg userSelectorArg4;
        UserSelectorArg userSelectorArg5;
        UserSelectorArg userSelectorArg6;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((userSelectorArg = this.user) == (userSelectorArg2 = (membersRemoveArg = (MembersRemoveArg) obj).user) || userSelectorArg.equals(userSelectorArg2)) && this.wipeData == membersRemoveArg.wipeData && (((userSelectorArg3 = this.transferDestId) == (userSelectorArg4 = membersRemoveArg.transferDestId) || (userSelectorArg3 != null && userSelectorArg3.equals(userSelectorArg4))) && (((userSelectorArg5 = this.transferAdminId) == (userSelectorArg6 = membersRemoveArg.transferAdminId) || (userSelectorArg5 != null && userSelectorArg5.equals(userSelectorArg6))) && this.keepAccount == membersRemoveArg.keepAccount && this.retainTeamShares == membersRemoveArg.retainTeamShares));
        }
        return true;
    }

    public boolean getKeepAccount() {
        return this.keepAccount;
    }

    public boolean getRetainTeamShares() {
        return this.retainTeamShares;
    }

    public UserSelectorArg getTransferAdminId() {
        return this.transferAdminId;
    }

    public UserSelectorArg getTransferDestId() {
        return this.transferDestId;
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateArg, com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public UserSelectorArg getUser() {
        return this.user;
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateArg
    public boolean getWipeData() {
        return this.wipeData;
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateArg, com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.transferDestId, this.transferAdminId, Boolean.valueOf(this.keepAccount), Boolean.valueOf(this.retainTeamShares)});
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateArg, com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.MembersDeactivateArg, com.dropbox.core.v2.team.MembersDeactivateBaseArg
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
