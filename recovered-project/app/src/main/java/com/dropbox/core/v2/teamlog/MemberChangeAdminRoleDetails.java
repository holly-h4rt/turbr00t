package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AdminRole;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MemberChangeAdminRoleDetails {
    protected final AdminRole newValue;
    protected final AdminRole previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected AdminRole newValue = null;
        protected AdminRole previousValue = null;

        public MemberChangeAdminRoleDetails build() {
            return new MemberChangeAdminRoleDetails(this.newValue, this.previousValue);
        }

        public Builder withNewValue(AdminRole adminRole) {
            this.newValue = adminRole;
            return this;
        }

        public Builder withPreviousValue(AdminRole adminRole) {
            this.previousValue = adminRole;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MemberChangeAdminRoleDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MemberChangeAdminRoleDetails deserialize(f61 f61Var, boolean z) {
            String str;
            AdminRole adminRole = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            AdminRole adminRole2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("new_value".equals(mo4081)) {
                    adminRole = (AdminRole) StoneSerializers.nullable(AdminRole.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("previous_value".equals(mo4081)) {
                    adminRole2 = (AdminRole) StoneSerializers.nullable(AdminRole.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            MemberChangeAdminRoleDetails memberChangeAdminRoleDetails = new MemberChangeAdminRoleDetails(adminRole, adminRole2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(memberChangeAdminRoleDetails, memberChangeAdminRoleDetails.toStringMultiline());
            return memberChangeAdminRoleDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MemberChangeAdminRoleDetails memberChangeAdminRoleDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (memberChangeAdminRoleDetails.newValue != null) {
                w51Var.mo5803("new_value");
                StoneSerializers.nullable(AdminRole.Serializer.INSTANCE).serialize((StoneSerializer) memberChangeAdminRoleDetails.newValue, w51Var);
            }
            if (memberChangeAdminRoleDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(AdminRole.Serializer.INSTANCE).serialize((StoneSerializer) memberChangeAdminRoleDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MemberChangeAdminRoleDetails() {
        this(null, null);
    }

    public MemberChangeAdminRoleDetails(AdminRole adminRole, AdminRole adminRole2) {
        this.newValue = adminRole;
        this.previousValue = adminRole2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        MemberChangeAdminRoleDetails memberChangeAdminRoleDetails;
        AdminRole adminRole;
        AdminRole adminRole2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((adminRole = this.newValue) == (adminRole2 = (memberChangeAdminRoleDetails = (MemberChangeAdminRoleDetails) obj).newValue) || (adminRole != null && adminRole.equals(adminRole2)))) {
            AdminRole adminRole3 = this.previousValue;
            AdminRole adminRole4 = memberChangeAdminRoleDetails.previousValue;
            if (adminRole3 == adminRole4) {
                return true;
            }
            if (adminRole3 != null && adminRole3.equals(adminRole4)) {
                return true;
            }
        }
        return false;
    }

    public AdminRole getNewValue() {
        return this.newValue;
    }

    public AdminRole getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
