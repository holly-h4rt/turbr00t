package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DeviceSessionLogInfo;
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
public class DeviceChangeIpMobileDetails {
    protected final DeviceSessionLogInfo deviceSessionInfo;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DeviceChangeIpMobileDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeviceChangeIpMobileDetails deserialize(f61 f61Var, boolean z) {
            String str;
            DeviceSessionLogInfo deviceSessionLogInfo = null;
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
            while (((cu1) f61Var).f3865 == o61.f10578) {
                if (zw1.m10458("device_session_info", f61Var)) {
                    deviceSessionLogInfo = (DeviceSessionLogInfo) StoneSerializers.nullableStruct(DeviceSessionLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            DeviceChangeIpMobileDetails deviceChangeIpMobileDetails = new DeviceChangeIpMobileDetails(deviceSessionLogInfo);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(deviceChangeIpMobileDetails, deviceChangeIpMobileDetails.toStringMultiline());
            return deviceChangeIpMobileDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeviceChangeIpMobileDetails deviceChangeIpMobileDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (deviceChangeIpMobileDetails.deviceSessionInfo != null) {
                w51Var.mo5803("device_session_info");
                StoneSerializers.nullableStruct(DeviceSessionLogInfo.Serializer.INSTANCE).serialize((StructSerializer) deviceChangeIpMobileDetails.deviceSessionInfo, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeviceChangeIpMobileDetails() {
        this(null);
    }

    public DeviceChangeIpMobileDetails(DeviceSessionLogInfo deviceSessionLogInfo) {
        this.deviceSessionInfo = deviceSessionLogInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            DeviceSessionLogInfo deviceSessionLogInfo = this.deviceSessionInfo;
            DeviceSessionLogInfo deviceSessionLogInfo2 = ((DeviceChangeIpMobileDetails) obj).deviceSessionInfo;
            if (deviceSessionLogInfo == deviceSessionLogInfo2) {
                return true;
            }
            if (deviceSessionLogInfo != null && deviceSessionLogInfo.equals(deviceSessionLogInfo2)) {
                return true;
            }
        }
        return false;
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
