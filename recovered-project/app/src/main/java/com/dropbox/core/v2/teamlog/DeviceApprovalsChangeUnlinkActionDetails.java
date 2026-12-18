package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DeviceUnlinkPolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DeviceApprovalsChangeUnlinkActionDetails {
    protected final DeviceUnlinkPolicy newValue;
    protected final DeviceUnlinkPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected DeviceUnlinkPolicy newValue = null;
        protected DeviceUnlinkPolicy previousValue = null;

        public DeviceApprovalsChangeUnlinkActionDetails build() {
            return new DeviceApprovalsChangeUnlinkActionDetails(this.newValue, this.previousValue);
        }

        public Builder withNewValue(DeviceUnlinkPolicy deviceUnlinkPolicy) {
            this.newValue = deviceUnlinkPolicy;
            return this;
        }

        public Builder withPreviousValue(DeviceUnlinkPolicy deviceUnlinkPolicy) {
            this.previousValue = deviceUnlinkPolicy;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DeviceApprovalsChangeUnlinkActionDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeviceApprovalsChangeUnlinkActionDetails deserialize(f61 f61Var, boolean z) {
            String str;
            DeviceUnlinkPolicy deviceUnlinkPolicy = null;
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
            DeviceUnlinkPolicy deviceUnlinkPolicy2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("new_value".equals(mo4081)) {
                    deviceUnlinkPolicy = (DeviceUnlinkPolicy) StoneSerializers.nullable(DeviceUnlinkPolicy.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("previous_value".equals(mo4081)) {
                    deviceUnlinkPolicy2 = (DeviceUnlinkPolicy) StoneSerializers.nullable(DeviceUnlinkPolicy.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            DeviceApprovalsChangeUnlinkActionDetails deviceApprovalsChangeUnlinkActionDetails = new DeviceApprovalsChangeUnlinkActionDetails(deviceUnlinkPolicy, deviceUnlinkPolicy2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(deviceApprovalsChangeUnlinkActionDetails, deviceApprovalsChangeUnlinkActionDetails.toStringMultiline());
            return deviceApprovalsChangeUnlinkActionDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeviceApprovalsChangeUnlinkActionDetails deviceApprovalsChangeUnlinkActionDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (deviceApprovalsChangeUnlinkActionDetails.newValue != null) {
                w51Var.mo5803("new_value");
                StoneSerializers.nullable(DeviceUnlinkPolicy.Serializer.INSTANCE).serialize((StoneSerializer) deviceApprovalsChangeUnlinkActionDetails.newValue, w51Var);
            }
            if (deviceApprovalsChangeUnlinkActionDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(DeviceUnlinkPolicy.Serializer.INSTANCE).serialize((StoneSerializer) deviceApprovalsChangeUnlinkActionDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeviceApprovalsChangeUnlinkActionDetails() {
        this(null, null);
    }

    public DeviceApprovalsChangeUnlinkActionDetails(DeviceUnlinkPolicy deviceUnlinkPolicy, DeviceUnlinkPolicy deviceUnlinkPolicy2) {
        this.newValue = deviceUnlinkPolicy;
        this.previousValue = deviceUnlinkPolicy2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        DeviceApprovalsChangeUnlinkActionDetails deviceApprovalsChangeUnlinkActionDetails;
        DeviceUnlinkPolicy deviceUnlinkPolicy;
        DeviceUnlinkPolicy deviceUnlinkPolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((deviceUnlinkPolicy = this.newValue) == (deviceUnlinkPolicy2 = (deviceApprovalsChangeUnlinkActionDetails = (DeviceApprovalsChangeUnlinkActionDetails) obj).newValue) || (deviceUnlinkPolicy != null && deviceUnlinkPolicy.equals(deviceUnlinkPolicy2)))) {
            DeviceUnlinkPolicy deviceUnlinkPolicy3 = this.previousValue;
            DeviceUnlinkPolicy deviceUnlinkPolicy4 = deviceApprovalsChangeUnlinkActionDetails.previousValue;
            if (deviceUnlinkPolicy3 == deviceUnlinkPolicy4) {
                return true;
            }
            if (deviceUnlinkPolicy3 != null && deviceUnlinkPolicy3.equals(deviceUnlinkPolicy4)) {
                return true;
            }
        }
        return false;
    }

    public DeviceUnlinkPolicy getNewValue() {
        return this.newValue;
    }

    public DeviceUnlinkPolicy getPreviousValue() {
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
