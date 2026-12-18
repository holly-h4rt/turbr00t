package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DeviceType;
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
public class DeviceLinkFailDetails {
    protected final DeviceType deviceType;
    protected final String ipAddress;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DeviceLinkFailDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeviceLinkFailDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DeviceLinkFailDetails deviceLinkFailDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                DeviceType deviceType = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("device_type".equals(mo4081)) {
                        deviceType = DeviceType.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("ip_address".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (deviceType != null) {
                    deviceLinkFailDetails = new DeviceLinkFailDetails(deviceType, str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(deviceLinkFailDetails, deviceLinkFailDetails.toStringMultiline());
                    return deviceLinkFailDetails;
                }
                m5288 = "Required field \"device_type\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return deviceLinkFailDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeviceLinkFailDetails deviceLinkFailDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("device_type");
            DeviceType.Serializer.INSTANCE.serialize(deviceLinkFailDetails.deviceType, w51Var);
            if (deviceLinkFailDetails.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) deviceLinkFailDetails.ipAddress, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeviceLinkFailDetails(DeviceType deviceType) {
        this(deviceType, null);
    }

    public DeviceLinkFailDetails(DeviceType deviceType, String str) {
        this.ipAddress = str;
        if (deviceType != null) {
            this.deviceType = deviceType;
        } else {
            jk.m6316("Required value for 'deviceType' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        DeviceLinkFailDetails deviceLinkFailDetails;
        DeviceType deviceType;
        DeviceType deviceType2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((deviceType = this.deviceType) == (deviceType2 = (deviceLinkFailDetails = (DeviceLinkFailDetails) obj).deviceType) || deviceType.equals(deviceType2))) {
            String str = this.ipAddress;
            String str2 = deviceLinkFailDetails.ipAddress;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public DeviceType getDeviceType() {
        return this.deviceType;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.ipAddress, this.deviceType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
