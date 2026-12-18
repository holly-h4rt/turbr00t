package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.teamlog.DesktopDeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.LegacyDeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.MobileDeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.WebDeviceSessionLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DeviceSessionLogInfo {
    protected final Date created;
    protected final String ipAddress;
    protected final Date updated;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String ipAddress = null;
        protected Date created = null;
        protected Date updated = null;

        public DeviceSessionLogInfo build() {
            return new DeviceSessionLogInfo(this.ipAddress, this.created, this.updated);
        }

        public Builder withCreated(Date date) {
            this.created = LangUtil.truncateMillis(date);
            return this;
        }

        public Builder withIpAddress(String str) {
            this.ipAddress = str;
            return this;
        }

        public Builder withUpdated(Date date) {
            this.updated = LangUtil.truncateMillis(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DeviceSessionLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("".equals(r1) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public DeviceSessionLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            DeviceSessionLogInfo deserialize;
            DeviceSessionLogInfo deviceSessionLogInfo = null;
            String str2 = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                Date date = null;
                Date date2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("ip_address".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("created".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("updated".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                deviceSessionLogInfo = new DeviceSessionLogInfo(str2, date, date2);
            } else {
                if ("".equals(str)) {
                    deserialize = INSTANCE.deserialize(f61Var, true);
                } else if ("desktop_device_session".equals(str)) {
                    deserialize = DesktopDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                } else if ("mobile_device_session".equals(str)) {
                    deserialize = MobileDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                } else if ("web_device_session".equals(str)) {
                    deserialize = WebDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                } else {
                    if (!"legacy_device_session".equals(str)) {
                        hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                        return deviceSessionLogInfo;
                    }
                    deserialize = LegacyDeviceSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
                }
                deviceSessionLogInfo = deserialize;
            }
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(deviceSessionLogInfo, deviceSessionLogInfo.toStringMultiline());
            return deviceSessionLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeviceSessionLogInfo deviceSessionLogInfo, w51 w51Var, boolean z) {
            if (deviceSessionLogInfo instanceof DesktopDeviceSessionLogInfo) {
                DesktopDeviceSessionLogInfo.Serializer.INSTANCE.serialize((DesktopDeviceSessionLogInfo) deviceSessionLogInfo, w51Var, z);
                return;
            }
            if (deviceSessionLogInfo instanceof MobileDeviceSessionLogInfo) {
                MobileDeviceSessionLogInfo.Serializer.INSTANCE.serialize((MobileDeviceSessionLogInfo) deviceSessionLogInfo, w51Var, z);
                return;
            }
            if (deviceSessionLogInfo instanceof WebDeviceSessionLogInfo) {
                WebDeviceSessionLogInfo.Serializer.INSTANCE.serialize((WebDeviceSessionLogInfo) deviceSessionLogInfo, w51Var, z);
                return;
            }
            if (deviceSessionLogInfo instanceof LegacyDeviceSessionLogInfo) {
                LegacyDeviceSessionLogInfo.Serializer.INSTANCE.serialize((LegacyDeviceSessionLogInfo) deviceSessionLogInfo, w51Var, z);
                return;
            }
            if (!z) {
                w51Var.mo5816();
            }
            if (deviceSessionLogInfo.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) deviceSessionLogInfo.ipAddress, w51Var);
            }
            if (deviceSessionLogInfo.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) deviceSessionLogInfo.created, w51Var);
            }
            if (deviceSessionLogInfo.updated != null) {
                vs1.m9740("updated", w51Var).serialize((StoneSerializer) deviceSessionLogInfo.updated, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeviceSessionLogInfo() {
        this(null, null, null);
    }

    public DeviceSessionLogInfo(String str, Date date, Date date2) {
        this.ipAddress = str;
        this.created = LangUtil.truncateMillis(date);
        this.updated = LangUtil.truncateMillis(date2);
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        DeviceSessionLogInfo deviceSessionLogInfo;
        String str;
        String str2;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.ipAddress) == (str2 = (deviceSessionLogInfo = (DeviceSessionLogInfo) obj).ipAddress) || (str != null && str.equals(str2))) && ((date = this.created) == (date2 = deviceSessionLogInfo.created) || (date != null && date.equals(date2))))) {
            Date date3 = this.updated;
            Date date4 = deviceSessionLogInfo.updated;
            if (date3 == date4) {
                return true;
            }
            if (date3 != null && date3.equals(date4)) {
                return true;
            }
        }
        return false;
    }

    public Date getCreated() {
        return this.created;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public Date getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.ipAddress, this.created, this.updated});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
