package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AdminAlertingAlertConfiguration;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AdminAlertingChangedAlertConfigDetails {
    protected final String alertName;
    protected final AdminAlertingAlertConfiguration newAlertConfig;
    protected final AdminAlertingAlertConfiguration previousAlertConfig;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<AdminAlertingChangedAlertConfigDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AdminAlertingChangedAlertConfigDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AdminAlertingChangedAlertConfigDetails adminAlertingChangedAlertConfigDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                AdminAlertingAlertConfiguration adminAlertingAlertConfiguration = null;
                AdminAlertingAlertConfiguration adminAlertingAlertConfiguration2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("alert_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_alert_config".equals(mo4081)) {
                        adminAlertingAlertConfiguration = AdminAlertingAlertConfiguration.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_alert_config".equals(mo4081)) {
                        adminAlertingAlertConfiguration2 = AdminAlertingAlertConfiguration.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"alert_name\" missing.";
                } else if (adminAlertingAlertConfiguration == null) {
                    m5288 = "Required field \"previous_alert_config\" missing.";
                } else {
                    if (adminAlertingAlertConfiguration2 != null) {
                        adminAlertingChangedAlertConfigDetails = new AdminAlertingChangedAlertConfigDetails(str2, adminAlertingAlertConfiguration, adminAlertingAlertConfiguration2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(adminAlertingChangedAlertConfigDetails, adminAlertingChangedAlertConfigDetails.toStringMultiline());
                        return adminAlertingChangedAlertConfigDetails;
                    }
                    m5288 = "Required field \"new_alert_config\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return adminAlertingChangedAlertConfigDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AdminAlertingChangedAlertConfigDetails adminAlertingChangedAlertConfigDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("alert_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) adminAlertingChangedAlertConfigDetails.alertName, w51Var);
            w51Var.mo5803("previous_alert_config");
            AdminAlertingAlertConfiguration.Serializer serializer = AdminAlertingAlertConfiguration.Serializer.INSTANCE;
            serializer.serialize((AdminAlertingAlertConfiguration.Serializer) adminAlertingChangedAlertConfigDetails.previousAlertConfig, w51Var);
            w51Var.mo5803("new_alert_config");
            serializer.serialize((AdminAlertingAlertConfiguration.Serializer) adminAlertingChangedAlertConfigDetails.newAlertConfig, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AdminAlertingChangedAlertConfigDetails(String str, AdminAlertingAlertConfiguration adminAlertingAlertConfiguration, AdminAlertingAlertConfiguration adminAlertingAlertConfiguration2) {
        if (str == null) {
            jk.m6316("Required value for 'alertName' is null");
            throw null;
        }
        this.alertName = str;
        if (adminAlertingAlertConfiguration == null) {
            jk.m6316("Required value for 'previousAlertConfig' is null");
            throw null;
        }
        this.previousAlertConfig = adminAlertingAlertConfiguration;
        if (adminAlertingAlertConfiguration2 != null) {
            this.newAlertConfig = adminAlertingAlertConfiguration2;
        } else {
            jk.m6316("Required value for 'newAlertConfig' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        AdminAlertingChangedAlertConfigDetails adminAlertingChangedAlertConfigDetails;
        String str;
        String str2;
        AdminAlertingAlertConfiguration adminAlertingAlertConfiguration;
        AdminAlertingAlertConfiguration adminAlertingAlertConfiguration2;
        AdminAlertingAlertConfiguration adminAlertingAlertConfiguration3;
        AdminAlertingAlertConfiguration adminAlertingAlertConfiguration4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.alertName) == (str2 = (adminAlertingChangedAlertConfigDetails = (AdminAlertingChangedAlertConfigDetails) obj).alertName) || str.equals(str2)) && (((adminAlertingAlertConfiguration = this.previousAlertConfig) == (adminAlertingAlertConfiguration2 = adminAlertingChangedAlertConfigDetails.previousAlertConfig) || adminAlertingAlertConfiguration.equals(adminAlertingAlertConfiguration2)) && ((adminAlertingAlertConfiguration3 = this.newAlertConfig) == (adminAlertingAlertConfiguration4 = adminAlertingChangedAlertConfigDetails.newAlertConfig) || adminAlertingAlertConfiguration3.equals(adminAlertingAlertConfiguration4)));
        }
        return true;
    }

    public String getAlertName() {
        return this.alertName;
    }

    public AdminAlertingAlertConfiguration getNewAlertConfig() {
        return this.newAlertConfig;
    }

    public AdminAlertingAlertConfiguration getPreviousAlertConfig() {
        return this.previousAlertConfig;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.alertName, this.previousAlertConfig, this.newAlertConfig});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
