package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.TfaConfiguration;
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
public class TfaChangeStatusDetails {
    protected final TfaConfiguration newValue;
    protected final TfaConfiguration previousValue;
    protected final Boolean usedRescueCode;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final TfaConfiguration newValue;
        protected TfaConfiguration previousValue;
        protected Boolean usedRescueCode;

        public Builder(TfaConfiguration tfaConfiguration) {
            if (tfaConfiguration == null) {
                jk.m6316("Required value for 'newValue' is null");
                throw null;
            }
            this.newValue = tfaConfiguration;
            this.previousValue = null;
            this.usedRescueCode = null;
        }

        public TfaChangeStatusDetails build() {
            return new TfaChangeStatusDetails(this.newValue, this.previousValue, this.usedRescueCode);
        }

        public Builder withPreviousValue(TfaConfiguration tfaConfiguration) {
            this.previousValue = tfaConfiguration;
            return this;
        }

        public Builder withUsedRescueCode(Boolean bool) {
            this.usedRescueCode = bool;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<TfaChangeStatusDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public TfaChangeStatusDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            TfaChangeStatusDetails tfaChangeStatusDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TfaConfiguration tfaConfiguration = null;
                TfaConfiguration tfaConfiguration2 = null;
                Boolean bool = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        tfaConfiguration = TfaConfiguration.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        tfaConfiguration2 = (TfaConfiguration) StoneSerializers.nullable(TfaConfiguration.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("used_rescue_code".equals(mo4081)) {
                        bool = (Boolean) zw1.m10456(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (tfaConfiguration != null) {
                    tfaChangeStatusDetails = new TfaChangeStatusDetails(tfaConfiguration, tfaConfiguration2, bool);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(tfaChangeStatusDetails, tfaChangeStatusDetails.toStringMultiline());
                    return tfaChangeStatusDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return tfaChangeStatusDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(TfaChangeStatusDetails tfaChangeStatusDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            TfaConfiguration.Serializer serializer = TfaConfiguration.Serializer.INSTANCE;
            serializer.serialize(tfaChangeStatusDetails.newValue, w51Var);
            if (tfaChangeStatusDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) tfaChangeStatusDetails.previousValue, w51Var);
            }
            if (tfaChangeStatusDetails.usedRescueCode != null) {
                zw1.m10453("used_rescue_code", w51Var).serialize((StoneSerializer) tfaChangeStatusDetails.usedRescueCode, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public TfaChangeStatusDetails(TfaConfiguration tfaConfiguration) {
        this(tfaConfiguration, null, null);
    }

    public TfaChangeStatusDetails(TfaConfiguration tfaConfiguration, TfaConfiguration tfaConfiguration2, Boolean bool) {
        if (tfaConfiguration == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = tfaConfiguration;
        this.previousValue = tfaConfiguration2;
        this.usedRescueCode = bool;
    }

    public static Builder newBuilder(TfaConfiguration tfaConfiguration) {
        return new Builder(tfaConfiguration);
    }

    public boolean equals(Object obj) {
        TfaChangeStatusDetails tfaChangeStatusDetails;
        TfaConfiguration tfaConfiguration;
        TfaConfiguration tfaConfiguration2;
        TfaConfiguration tfaConfiguration3;
        TfaConfiguration tfaConfiguration4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((tfaConfiguration = this.newValue) == (tfaConfiguration2 = (tfaChangeStatusDetails = (TfaChangeStatusDetails) obj).newValue) || tfaConfiguration.equals(tfaConfiguration2)) && ((tfaConfiguration3 = this.previousValue) == (tfaConfiguration4 = tfaChangeStatusDetails.previousValue) || (tfaConfiguration3 != null && tfaConfiguration3.equals(tfaConfiguration4))))) {
            Boolean bool = this.usedRescueCode;
            Boolean bool2 = tfaChangeStatusDetails.usedRescueCode;
            if (bool == bool2) {
                return true;
            }
            if (bool != null && bool.equals(bool2)) {
                return true;
            }
        }
        return false;
    }

    public TfaConfiguration getNewValue() {
        return this.newValue;
    }

    public TfaConfiguration getPreviousValue() {
        return this.previousValue;
    }

    public Boolean getUsedRescueCode() {
        return this.usedRescueCode;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue, this.usedRescueCode});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
