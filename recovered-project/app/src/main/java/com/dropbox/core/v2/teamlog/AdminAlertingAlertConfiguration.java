package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AdminAlertingAlertSensitivity;
import com.dropbox.core.v2.teamlog.AdminAlertingAlertStatePolicy;
import com.dropbox.core.v2.teamlog.RecipientsConfiguration;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AdminAlertingAlertConfiguration {
    protected final AdminAlertingAlertStatePolicy alertState;
    protected final String excludedFileExtensions;
    protected final RecipientsConfiguration recipientsSettings;
    protected final AdminAlertingAlertSensitivity sensitivityLevel;
    protected final String text;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected AdminAlertingAlertStatePolicy alertState = null;
        protected AdminAlertingAlertSensitivity sensitivityLevel = null;
        protected RecipientsConfiguration recipientsSettings = null;
        protected String text = null;
        protected String excludedFileExtensions = null;

        public AdminAlertingAlertConfiguration build() {
            return new AdminAlertingAlertConfiguration(this.alertState, this.sensitivityLevel, this.recipientsSettings, this.text, this.excludedFileExtensions);
        }

        public Builder withAlertState(AdminAlertingAlertStatePolicy adminAlertingAlertStatePolicy) {
            this.alertState = adminAlertingAlertStatePolicy;
            return this;
        }

        public Builder withExcludedFileExtensions(String str) {
            this.excludedFileExtensions = str;
            return this;
        }

        public Builder withRecipientsSettings(RecipientsConfiguration recipientsConfiguration) {
            this.recipientsSettings = recipientsConfiguration;
            return this;
        }

        public Builder withSensitivityLevel(AdminAlertingAlertSensitivity adminAlertingAlertSensitivity) {
            this.sensitivityLevel = adminAlertingAlertSensitivity;
            return this;
        }

        public Builder withText(String str) {
            this.text = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<AdminAlertingAlertConfiguration> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AdminAlertingAlertConfiguration deserialize(f61 f61Var, boolean z) {
            String str;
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
            AdminAlertingAlertStatePolicy adminAlertingAlertStatePolicy = null;
            AdminAlertingAlertSensitivity adminAlertingAlertSensitivity = null;
            RecipientsConfiguration recipientsConfiguration = null;
            String str2 = null;
            String str3 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("alert_state".equals(mo4081)) {
                    adminAlertingAlertStatePolicy = (AdminAlertingAlertStatePolicy) StoneSerializers.nullable(AdminAlertingAlertStatePolicy.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("sensitivity_level".equals(mo4081)) {
                    adminAlertingAlertSensitivity = (AdminAlertingAlertSensitivity) StoneSerializers.nullable(AdminAlertingAlertSensitivity.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("recipients_settings".equals(mo4081)) {
                    recipientsConfiguration = (RecipientsConfiguration) StoneSerializers.nullableStruct(RecipientsConfiguration.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("text".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("excluded_file_extensions".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            AdminAlertingAlertConfiguration adminAlertingAlertConfiguration = new AdminAlertingAlertConfiguration(adminAlertingAlertStatePolicy, adminAlertingAlertSensitivity, recipientsConfiguration, str2, str3);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(adminAlertingAlertConfiguration, adminAlertingAlertConfiguration.toStringMultiline());
            return adminAlertingAlertConfiguration;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AdminAlertingAlertConfiguration adminAlertingAlertConfiguration, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (adminAlertingAlertConfiguration.alertState != null) {
                w51Var.mo5803("alert_state");
                StoneSerializers.nullable(AdminAlertingAlertStatePolicy.Serializer.INSTANCE).serialize((StoneSerializer) adminAlertingAlertConfiguration.alertState, w51Var);
            }
            if (adminAlertingAlertConfiguration.sensitivityLevel != null) {
                w51Var.mo5803("sensitivity_level");
                StoneSerializers.nullable(AdminAlertingAlertSensitivity.Serializer.INSTANCE).serialize((StoneSerializer) adminAlertingAlertConfiguration.sensitivityLevel, w51Var);
            }
            if (adminAlertingAlertConfiguration.recipientsSettings != null) {
                w51Var.mo5803("recipients_settings");
                StoneSerializers.nullableStruct(RecipientsConfiguration.Serializer.INSTANCE).serialize((StructSerializer) adminAlertingAlertConfiguration.recipientsSettings, w51Var);
            }
            if (adminAlertingAlertConfiguration.text != null) {
                zw1.m10447("text", w51Var).serialize((StoneSerializer) adminAlertingAlertConfiguration.text, w51Var);
            }
            if (adminAlertingAlertConfiguration.excludedFileExtensions != null) {
                zw1.m10447("excluded_file_extensions", w51Var).serialize((StoneSerializer) adminAlertingAlertConfiguration.excludedFileExtensions, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AdminAlertingAlertConfiguration() {
        this(null, null, null, null, null);
    }

    public AdminAlertingAlertConfiguration(AdminAlertingAlertStatePolicy adminAlertingAlertStatePolicy, AdminAlertingAlertSensitivity adminAlertingAlertSensitivity, RecipientsConfiguration recipientsConfiguration, String str, String str2) {
        this.alertState = adminAlertingAlertStatePolicy;
        this.sensitivityLevel = adminAlertingAlertSensitivity;
        this.recipientsSettings = recipientsConfiguration;
        this.text = str;
        this.excludedFileExtensions = str2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        AdminAlertingAlertConfiguration adminAlertingAlertConfiguration;
        AdminAlertingAlertStatePolicy adminAlertingAlertStatePolicy;
        AdminAlertingAlertStatePolicy adminAlertingAlertStatePolicy2;
        AdminAlertingAlertSensitivity adminAlertingAlertSensitivity;
        AdminAlertingAlertSensitivity adminAlertingAlertSensitivity2;
        RecipientsConfiguration recipientsConfiguration;
        RecipientsConfiguration recipientsConfiguration2;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((adminAlertingAlertStatePolicy = this.alertState) == (adminAlertingAlertStatePolicy2 = (adminAlertingAlertConfiguration = (AdminAlertingAlertConfiguration) obj).alertState) || (adminAlertingAlertStatePolicy != null && adminAlertingAlertStatePolicy.equals(adminAlertingAlertStatePolicy2))) && (((adminAlertingAlertSensitivity = this.sensitivityLevel) == (adminAlertingAlertSensitivity2 = adminAlertingAlertConfiguration.sensitivityLevel) || (adminAlertingAlertSensitivity != null && adminAlertingAlertSensitivity.equals(adminAlertingAlertSensitivity2))) && (((recipientsConfiguration = this.recipientsSettings) == (recipientsConfiguration2 = adminAlertingAlertConfiguration.recipientsSettings) || (recipientsConfiguration != null && recipientsConfiguration.equals(recipientsConfiguration2))) && ((str = this.text) == (str2 = adminAlertingAlertConfiguration.text) || (str != null && str.equals(str2))))))) {
            String str3 = this.excludedFileExtensions;
            String str4 = adminAlertingAlertConfiguration.excludedFileExtensions;
            if (str3 == str4) {
                return true;
            }
            if (str3 != null && str3.equals(str4)) {
                return true;
            }
        }
        return false;
    }

    public AdminAlertingAlertStatePolicy getAlertState() {
        return this.alertState;
    }

    public String getExcludedFileExtensions() {
        return this.excludedFileExtensions;
    }

    public RecipientsConfiguration getRecipientsSettings() {
        return this.recipientsSettings;
    }

    public AdminAlertingAlertSensitivity getSensitivityLevel() {
        return this.sensitivityLevel;
    }

    public String getText() {
        return this.text;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.alertState, this.sensitivityLevel, this.recipientsSettings, this.text, this.excludedFileExtensions});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
