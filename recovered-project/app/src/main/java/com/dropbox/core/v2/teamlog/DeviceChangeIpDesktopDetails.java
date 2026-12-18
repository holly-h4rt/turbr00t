package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DeviceSessionLogInfo;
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
public class DeviceChangeIpDesktopDetails {
    protected final DeviceSessionLogInfo deviceSessionInfo;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DeviceChangeIpDesktopDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeviceChangeIpDesktopDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DeviceChangeIpDesktopDetails deviceChangeIpDesktopDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                DeviceSessionLogInfo deviceSessionLogInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("device_session_info", f61Var)) {
                        deviceSessionLogInfo = DeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (deviceSessionLogInfo != null) {
                    deviceChangeIpDesktopDetails = new DeviceChangeIpDesktopDetails(deviceSessionLogInfo);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(deviceChangeIpDesktopDetails, deviceChangeIpDesktopDetails.toStringMultiline());
                    return deviceChangeIpDesktopDetails;
                }
                m5288 = "Required field \"device_session_info\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return deviceChangeIpDesktopDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeviceChangeIpDesktopDetails deviceChangeIpDesktopDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("device_session_info");
            DeviceSessionLogInfo.Serializer.INSTANCE.serialize((DeviceSessionLogInfo.Serializer) deviceChangeIpDesktopDetails.deviceSessionInfo, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeviceChangeIpDesktopDetails(DeviceSessionLogInfo deviceSessionLogInfo) {
        if (deviceSessionLogInfo != null) {
            this.deviceSessionInfo = deviceSessionLogInfo;
        } else {
            jk.m6316("Required value for 'deviceSessionInfo' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        DeviceSessionLogInfo deviceSessionLogInfo;
        DeviceSessionLogInfo deviceSessionLogInfo2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((deviceSessionLogInfo = this.deviceSessionInfo) == (deviceSessionLogInfo2 = ((DeviceChangeIpDesktopDetails) obj).deviceSessionInfo) || deviceSessionLogInfo.equals(deviceSessionLogInfo2));
        }
        return true;
    }

    public DeviceSessionLogInfo getDeviceSessionInfo() {
        return this.deviceSessionInfo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.deviceSessionInfo});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
