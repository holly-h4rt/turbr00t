package com.dropbox.core.v2.teamlog;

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

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class EnterpriseSettingsLockingDetails {
    protected final String newSettingsPageLockingState;
    protected final String previousSettingsPageLockingState;
    protected final String settingsPageName;
    protected final String teamName;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<EnterpriseSettingsLockingDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public EnterpriseSettingsLockingDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            EnterpriseSettingsLockingDetails enterpriseSettingsLockingDetails = null;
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
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("team_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("settings_page_name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("previous_settings_page_locking_state".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("new_settings_page_locking_state".equals(mo4081)) {
                        str5 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"team_name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"settings_page_name\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"previous_settings_page_locking_state\" missing.";
                } else {
                    if (str5 != null) {
                        enterpriseSettingsLockingDetails = new EnterpriseSettingsLockingDetails(str2, str3, str4, str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(enterpriseSettingsLockingDetails, enterpriseSettingsLockingDetails.toStringMultiline());
                        return enterpriseSettingsLockingDetails;
                    }
                    m5288 = "Required field \"new_settings_page_locking_state\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return enterpriseSettingsLockingDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(EnterpriseSettingsLockingDetails enterpriseSettingsLockingDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("team_name");
            zw1.m10459(zw1.m10459(zw1.m10459(StoneSerializers.string(), enterpriseSettingsLockingDetails.teamName, w51Var, "settings_page_name"), enterpriseSettingsLockingDetails.settingsPageName, w51Var, "previous_settings_page_locking_state"), enterpriseSettingsLockingDetails.previousSettingsPageLockingState, w51Var, "new_settings_page_locking_state").serialize((StoneSerializer) enterpriseSettingsLockingDetails.newSettingsPageLockingState, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public EnterpriseSettingsLockingDetails(String str, String str2, String str3, String str4) {
        if (str == null) {
            jk.m6316("Required value for 'teamName' is null");
            throw null;
        }
        this.teamName = str;
        if (str2 == null) {
            jk.m6316("Required value for 'settingsPageName' is null");
            throw null;
        }
        this.settingsPageName = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'previousSettingsPageLockingState' is null");
            throw null;
        }
        this.previousSettingsPageLockingState = str3;
        if (str4 != null) {
            this.newSettingsPageLockingState = str4;
        } else {
            jk.m6316("Required value for 'newSettingsPageLockingState' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        EnterpriseSettingsLockingDetails enterpriseSettingsLockingDetails;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.teamName) == (str2 = (enterpriseSettingsLockingDetails = (EnterpriseSettingsLockingDetails) obj).teamName) || str.equals(str2)) && (((str3 = this.settingsPageName) == (str4 = enterpriseSettingsLockingDetails.settingsPageName) || str3.equals(str4)) && (((str5 = this.previousSettingsPageLockingState) == (str6 = enterpriseSettingsLockingDetails.previousSettingsPageLockingState) || str5.equals(str6)) && ((str7 = this.newSettingsPageLockingState) == (str8 = enterpriseSettingsLockingDetails.newSettingsPageLockingState) || str7.equals(str8))));
        }
        return true;
    }

    public String getNewSettingsPageLockingState() {
        return this.newSettingsPageLockingState;
    }

    public String getPreviousSettingsPageLockingState() {
        return this.previousSettingsPageLockingState;
    }

    public String getSettingsPageName() {
        return this.settingsPageName;
    }

    public String getTeamName() {
        return this.teamName;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.teamName, this.settingsPageName, this.previousSettingsPageLockingState, this.newSettingsPageLockingState});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
