package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AlertRecipientsSettingType;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class RecipientsConfiguration {
    protected final List<String> emails;
    protected final List<String> groups;
    protected final AlertRecipientsSettingType recipientSettingType;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected AlertRecipientsSettingType recipientSettingType = null;
        protected List<String> emails = null;
        protected List<String> groups = null;

        public RecipientsConfiguration build() {
            return new RecipientsConfiguration(this.recipientSettingType, this.emails, this.groups);
        }

        public Builder withEmails(List<String> list) {
            String str;
            if (list != null) {
                for (String str2 : list) {
                    if (str2 == null) {
                        str = "An item in list 'emails' is null";
                    } else if (str2.length() > 255) {
                        str = "Stringan item in list 'emails' is longer than 255";
                    }
                    jk.m6316(str);
                    return null;
                }
            }
            this.emails = list;
            return this;
        }

        public Builder withGroups(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'groups' is null");
                        return null;
                    }
                }
            }
            this.groups = list;
            return this;
        }

        public Builder withRecipientSettingType(AlertRecipientsSettingType alertRecipientsSettingType) {
            this.recipientSettingType = alertRecipientsSettingType;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<RecipientsConfiguration> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RecipientsConfiguration deserialize(f61 f61Var, boolean z) {
            String str;
            AlertRecipientsSettingType alertRecipientsSettingType = null;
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
            List list = null;
            List list2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("recipient_setting_type".equals(mo4081)) {
                    alertRecipientsSettingType = (AlertRecipientsSettingType) StoneSerializers.nullable(AlertRecipientsSettingType.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("emails".equals(mo4081)) {
                    list = (List) zw1.m10452(f61Var);
                } else if ("groups".equals(mo4081)) {
                    list2 = (List) zw1.m10452(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            RecipientsConfiguration recipientsConfiguration = new RecipientsConfiguration(alertRecipientsSettingType, list, list2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(recipientsConfiguration, recipientsConfiguration.toStringMultiline());
            return recipientsConfiguration;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RecipientsConfiguration recipientsConfiguration, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (recipientsConfiguration.recipientSettingType != null) {
                w51Var.mo5803("recipient_setting_type");
                StoneSerializers.nullable(AlertRecipientsSettingType.Serializer.INSTANCE).serialize((StoneSerializer) recipientsConfiguration.recipientSettingType, w51Var);
            }
            if (recipientsConfiguration.emails != null) {
                zw1.m10454("emails", w51Var).serialize((StoneSerializer) recipientsConfiguration.emails, w51Var);
            }
            if (recipientsConfiguration.groups != null) {
                zw1.m10454("groups", w51Var).serialize((StoneSerializer) recipientsConfiguration.groups, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RecipientsConfiguration() {
        this(null, null, null);
    }

    public RecipientsConfiguration(AlertRecipientsSettingType alertRecipientsSettingType, List<String> list, List<String> list2) {
        this.recipientSettingType = alertRecipientsSettingType;
        if (list != null) {
            for (String str : list) {
                if (str == null) {
                    jk.m6316("An item in list 'emails' is null");
                    throw null;
                }
                if (str.length() > 255) {
                    jk.m6316("Stringan item in list 'emails' is longer than 255");
                    throw null;
                }
            }
        }
        this.emails = list;
        if (list2 != null) {
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'groups' is null");
                    throw null;
                }
            }
        }
        this.groups = list2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        RecipientsConfiguration recipientsConfiguration;
        AlertRecipientsSettingType alertRecipientsSettingType;
        AlertRecipientsSettingType alertRecipientsSettingType2;
        List<String> list;
        List<String> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((alertRecipientsSettingType = this.recipientSettingType) == (alertRecipientsSettingType2 = (recipientsConfiguration = (RecipientsConfiguration) obj).recipientSettingType) || (alertRecipientsSettingType != null && alertRecipientsSettingType.equals(alertRecipientsSettingType2))) && ((list = this.emails) == (list2 = recipientsConfiguration.emails) || (list != null && list.equals(list2))))) {
            List<String> list3 = this.groups;
            List<String> list4 = recipientsConfiguration.groups;
            if (list3 == list4) {
                return true;
            }
            if (list3 != null && list3.equals(list4)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getEmails() {
        return this.emails;
    }

    public List<String> getGroups() {
        return this.groups;
    }

    public AlertRecipientsSettingType getRecipientSettingType() {
        return this.recipientSettingType;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.recipientSettingType, this.emails, this.groups});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
