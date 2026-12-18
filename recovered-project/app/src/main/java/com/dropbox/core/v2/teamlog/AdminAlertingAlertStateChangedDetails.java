package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AdminAlertCategoryEnum;
import com.dropbox.core.v2.teamlog.AdminAlertGeneralStateEnum;
import com.dropbox.core.v2.teamlog.AdminAlertSeverityEnum;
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
public class AdminAlertingAlertStateChangedDetails {
    protected final AdminAlertCategoryEnum alertCategory;
    protected final String alertInstanceId;
    protected final String alertName;
    protected final AdminAlertSeverityEnum alertSeverity;
    protected final AdminAlertGeneralStateEnum newValue;
    protected final AdminAlertGeneralStateEnum previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<AdminAlertingAlertStateChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AdminAlertingAlertStateChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                AdminAlertSeverityEnum adminAlertSeverityEnum = null;
                AdminAlertCategoryEnum adminAlertCategoryEnum = null;
                String str3 = null;
                AdminAlertGeneralStateEnum adminAlertGeneralStateEnum = null;
                AdminAlertGeneralStateEnum adminAlertGeneralStateEnum2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("alert_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("alert_severity".equals(mo4081)) {
                        adminAlertSeverityEnum = AdminAlertSeverityEnum.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("alert_category".equals(mo4081)) {
                        adminAlertCategoryEnum = AdminAlertCategoryEnum.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("alert_instance_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        adminAlertGeneralStateEnum = AdminAlertGeneralStateEnum.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        adminAlertGeneralStateEnum2 = AdminAlertGeneralStateEnum.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"alert_name\" missing.";
                } else if (adminAlertSeverityEnum == null) {
                    m5288 = "Required field \"alert_severity\" missing.";
                } else if (adminAlertCategoryEnum == null) {
                    m5288 = "Required field \"alert_category\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"alert_instance_id\" missing.";
                } else if (adminAlertGeneralStateEnum == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (adminAlertGeneralStateEnum2 != null) {
                        AdminAlertingAlertStateChangedDetails adminAlertingAlertStateChangedDetails = new AdminAlertingAlertStateChangedDetails(str2, adminAlertSeverityEnum, adminAlertCategoryEnum, str3, adminAlertGeneralStateEnum, adminAlertGeneralStateEnum2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(adminAlertingAlertStateChangedDetails, adminAlertingAlertStateChangedDetails.toStringMultiline());
                        return adminAlertingAlertStateChangedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AdminAlertingAlertStateChangedDetails adminAlertingAlertStateChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("alert_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) adminAlertingAlertStateChangedDetails.alertName, w51Var);
            w51Var.mo5803("alert_severity");
            AdminAlertSeverityEnum.Serializer.INSTANCE.serialize(adminAlertingAlertStateChangedDetails.alertSeverity, w51Var);
            w51Var.mo5803("alert_category");
            AdminAlertCategoryEnum.Serializer.INSTANCE.serialize(adminAlertingAlertStateChangedDetails.alertCategory, w51Var);
            w51Var.mo5803("alert_instance_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) adminAlertingAlertStateChangedDetails.alertInstanceId, w51Var);
            w51Var.mo5803("previous_value");
            AdminAlertGeneralStateEnum.Serializer serializer = AdminAlertGeneralStateEnum.Serializer.INSTANCE;
            serializer.serialize(adminAlertingAlertStateChangedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(adminAlertingAlertStateChangedDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AdminAlertingAlertStateChangedDetails(String str, AdminAlertSeverityEnum adminAlertSeverityEnum, AdminAlertCategoryEnum adminAlertCategoryEnum, String str2, AdminAlertGeneralStateEnum adminAlertGeneralStateEnum, AdminAlertGeneralStateEnum adminAlertGeneralStateEnum2) {
        if (str == null) {
            jk.m6316("Required value for 'alertName' is null");
            throw null;
        }
        this.alertName = str;
        if (adminAlertSeverityEnum == null) {
            jk.m6316("Required value for 'alertSeverity' is null");
            throw null;
        }
        this.alertSeverity = adminAlertSeverityEnum;
        if (adminAlertCategoryEnum == null) {
            jk.m6316("Required value for 'alertCategory' is null");
            throw null;
        }
        this.alertCategory = adminAlertCategoryEnum;
        if (str2 == null) {
            jk.m6316("Required value for 'alertInstanceId' is null");
            throw null;
        }
        this.alertInstanceId = str2;
        if (adminAlertGeneralStateEnum == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = adminAlertGeneralStateEnum;
        if (adminAlertGeneralStateEnum2 != null) {
            this.newValue = adminAlertGeneralStateEnum2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        AdminAlertingAlertStateChangedDetails adminAlertingAlertStateChangedDetails;
        String str;
        String str2;
        AdminAlertSeverityEnum adminAlertSeverityEnum;
        AdminAlertSeverityEnum adminAlertSeverityEnum2;
        AdminAlertCategoryEnum adminAlertCategoryEnum;
        AdminAlertCategoryEnum adminAlertCategoryEnum2;
        String str3;
        String str4;
        AdminAlertGeneralStateEnum adminAlertGeneralStateEnum;
        AdminAlertGeneralStateEnum adminAlertGeneralStateEnum2;
        AdminAlertGeneralStateEnum adminAlertGeneralStateEnum3;
        AdminAlertGeneralStateEnum adminAlertGeneralStateEnum4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.alertName) == (str2 = (adminAlertingAlertStateChangedDetails = (AdminAlertingAlertStateChangedDetails) obj).alertName) || str.equals(str2)) && (((adminAlertSeverityEnum = this.alertSeverity) == (adminAlertSeverityEnum2 = adminAlertingAlertStateChangedDetails.alertSeverity) || adminAlertSeverityEnum.equals(adminAlertSeverityEnum2)) && (((adminAlertCategoryEnum = this.alertCategory) == (adminAlertCategoryEnum2 = adminAlertingAlertStateChangedDetails.alertCategory) || adminAlertCategoryEnum.equals(adminAlertCategoryEnum2)) && (((str3 = this.alertInstanceId) == (str4 = adminAlertingAlertStateChangedDetails.alertInstanceId) || str3.equals(str4)) && (((adminAlertGeneralStateEnum = this.previousValue) == (adminAlertGeneralStateEnum2 = adminAlertingAlertStateChangedDetails.previousValue) || adminAlertGeneralStateEnum.equals(adminAlertGeneralStateEnum2)) && ((adminAlertGeneralStateEnum3 = this.newValue) == (adminAlertGeneralStateEnum4 = adminAlertingAlertStateChangedDetails.newValue) || adminAlertGeneralStateEnum3.equals(adminAlertGeneralStateEnum4))))));
        }
        return true;
    }

    public AdminAlertCategoryEnum getAlertCategory() {
        return this.alertCategory;
    }

    public String getAlertInstanceId() {
        return this.alertInstanceId;
    }

    public String getAlertName() {
        return this.alertName;
    }

    public AdminAlertSeverityEnum getAlertSeverity() {
        return this.alertSeverity;
    }

    public AdminAlertGeneralStateEnum getNewValue() {
        return this.newValue;
    }

    public AdminAlertGeneralStateEnum getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.alertName, this.alertSeverity, this.alertCategory, this.alertInstanceId, this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
