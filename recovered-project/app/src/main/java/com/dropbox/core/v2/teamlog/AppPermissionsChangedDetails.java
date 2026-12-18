package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AdminConsoleAppPermission;
import com.dropbox.core.v2.teamlog.AdminConsoleAppPolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AppPermissionsChangedDetails {
    protected final String appName;
    protected final AdminConsoleAppPolicy newValue;
    protected final AdminConsoleAppPermission permission;
    protected final AdminConsoleAppPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String appName;
        protected final AdminConsoleAppPolicy newValue;
        protected AdminConsoleAppPermission permission;
        protected final AdminConsoleAppPolicy previousValue;

        public Builder(AdminConsoleAppPolicy adminConsoleAppPolicy, AdminConsoleAppPolicy adminConsoleAppPolicy2) {
            if (adminConsoleAppPolicy == null) {
                jk.m6316("Required value for 'previousValue' is null");
                throw null;
            }
            this.previousValue = adminConsoleAppPolicy;
            if (adminConsoleAppPolicy2 == null) {
                jk.m6316("Required value for 'newValue' is null");
                throw null;
            }
            this.newValue = adminConsoleAppPolicy2;
            this.appName = null;
            this.permission = null;
        }

        public AppPermissionsChangedDetails build() {
            return new AppPermissionsChangedDetails(this.previousValue, this.newValue, this.appName, this.permission);
        }

        public Builder withAppName(String str) {
            this.appName = str;
            return this;
        }

        public Builder withPermission(AdminConsoleAppPermission adminConsoleAppPermission) {
            this.permission = adminConsoleAppPermission;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<AppPermissionsChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AppPermissionsChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AppPermissionsChangedDetails appPermissionsChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AdminConsoleAppPolicy adminConsoleAppPolicy = null;
                AdminConsoleAppPolicy adminConsoleAppPolicy2 = null;
                String str2 = null;
                AdminConsoleAppPermission adminConsoleAppPermission = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        adminConsoleAppPolicy = AdminConsoleAppPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        adminConsoleAppPolicy2 = AdminConsoleAppPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("app_name".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("permission".equals(mo4081)) {
                        adminConsoleAppPermission = (AdminConsoleAppPermission) StoneSerializers.nullable(AdminConsoleAppPermission.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (adminConsoleAppPolicy == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (adminConsoleAppPolicy2 != null) {
                        appPermissionsChangedDetails = new AppPermissionsChangedDetails(adminConsoleAppPolicy, adminConsoleAppPolicy2, str2, adminConsoleAppPermission);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(appPermissionsChangedDetails, appPermissionsChangedDetails.toStringMultiline());
                        return appPermissionsChangedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return appPermissionsChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AppPermissionsChangedDetails appPermissionsChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            AdminConsoleAppPolicy.Serializer serializer = AdminConsoleAppPolicy.Serializer.INSTANCE;
            serializer.serialize(appPermissionsChangedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(appPermissionsChangedDetails.newValue, w51Var);
            if (appPermissionsChangedDetails.appName != null) {
                zw1.m10447("app_name", w51Var).serialize((StoneSerializer) appPermissionsChangedDetails.appName, w51Var);
            }
            if (appPermissionsChangedDetails.permission != null) {
                w51Var.mo5803("permission");
                StoneSerializers.nullable(AdminConsoleAppPermission.Serializer.INSTANCE).serialize((StoneSerializer) appPermissionsChangedDetails.permission, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AppPermissionsChangedDetails(AdminConsoleAppPolicy adminConsoleAppPolicy, AdminConsoleAppPolicy adminConsoleAppPolicy2) {
        this(adminConsoleAppPolicy, adminConsoleAppPolicy2, null, null);
    }

    public AppPermissionsChangedDetails(AdminConsoleAppPolicy adminConsoleAppPolicy, AdminConsoleAppPolicy adminConsoleAppPolicy2, String str, AdminConsoleAppPermission adminConsoleAppPermission) {
        this.appName = str;
        this.permission = adminConsoleAppPermission;
        if (adminConsoleAppPolicy == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = adminConsoleAppPolicy;
        if (adminConsoleAppPolicy2 != null) {
            this.newValue = adminConsoleAppPolicy2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public static Builder newBuilder(AdminConsoleAppPolicy adminConsoleAppPolicy, AdminConsoleAppPolicy adminConsoleAppPolicy2) {
        return new Builder(adminConsoleAppPolicy, adminConsoleAppPolicy2);
    }

    public boolean equals(Object obj) {
        AppPermissionsChangedDetails appPermissionsChangedDetails;
        AdminConsoleAppPolicy adminConsoleAppPolicy;
        AdminConsoleAppPolicy adminConsoleAppPolicy2;
        AdminConsoleAppPolicy adminConsoleAppPolicy3;
        AdminConsoleAppPolicy adminConsoleAppPolicy4;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((adminConsoleAppPolicy = this.previousValue) == (adminConsoleAppPolicy2 = (appPermissionsChangedDetails = (AppPermissionsChangedDetails) obj).previousValue) || adminConsoleAppPolicy.equals(adminConsoleAppPolicy2)) && (((adminConsoleAppPolicy3 = this.newValue) == (adminConsoleAppPolicy4 = appPermissionsChangedDetails.newValue) || adminConsoleAppPolicy3.equals(adminConsoleAppPolicy4)) && ((str = this.appName) == (str2 = appPermissionsChangedDetails.appName) || (str != null && str.equals(str2)))))) {
            AdminConsoleAppPermission adminConsoleAppPermission = this.permission;
            AdminConsoleAppPermission adminConsoleAppPermission2 = appPermissionsChangedDetails.permission;
            if (adminConsoleAppPermission == adminConsoleAppPermission2) {
                return true;
            }
            if (adminConsoleAppPermission != null && adminConsoleAppPermission.equals(adminConsoleAppPermission2)) {
                return true;
            }
        }
        return false;
    }

    public String getAppName() {
        return this.appName;
    }

    public AdminConsoleAppPolicy getNewValue() {
        return this.newValue;
    }

    public AdminConsoleAppPermission getPermission() {
        return this.permission;
    }

    public AdminConsoleAppPolicy getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.appName, this.permission, this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
