package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.MobileClientPlatform;
import com.dropbox.core.v2.teamlog.DeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.MobileSessionLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MobileDeviceSessionLogInfo extends DeviceSessionLogInfo {
    protected final MobileClientPlatform clientType;
    protected final String clientVersion;
    protected final String deviceName;
    protected final String lastCarrier;
    protected final String osVersion;
    protected final MobileSessionLogInfo sessionInfo;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends DeviceSessionLogInfo.Builder {
        protected final MobileClientPlatform clientType;
        protected String clientVersion;
        protected final String deviceName;
        protected String lastCarrier;
        protected String osVersion;
        protected MobileSessionLogInfo sessionInfo;

        public Builder(String str, MobileClientPlatform mobileClientPlatform) {
            if (str == null) {
                jk.m6316("Required value for 'deviceName' is null");
                throw null;
            }
            this.deviceName = str;
            if (mobileClientPlatform == null) {
                jk.m6316("Required value for 'clientType' is null");
                throw null;
            }
            this.clientType = mobileClientPlatform;
            this.sessionInfo = null;
            this.clientVersion = null;
            this.osVersion = null;
            this.lastCarrier = null;
        }

        @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo.Builder
        public MobileDeviceSessionLogInfo build() {
            return new MobileDeviceSessionLogInfo(this.deviceName, this.clientType, this.ipAddress, this.created, this.updated, this.sessionInfo, this.clientVersion, this.osVersion, this.lastCarrier);
        }

        public Builder withClientVersion(String str) {
            this.clientVersion = str;
            return this;
        }

        @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo.Builder
        public Builder withCreated(Date date) {
            super.withCreated(date);
            return this;
        }

        @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo.Builder
        public Builder withIpAddress(String str) {
            super.withIpAddress(str);
            return this;
        }

        public Builder withLastCarrier(String str) {
            this.lastCarrier = str;
            return this;
        }

        public Builder withOsVersion(String str) {
            this.osVersion = str;
            return this;
        }

        public Builder withSessionInfo(MobileSessionLogInfo mobileSessionLogInfo) {
            this.sessionInfo = mobileSessionLogInfo;
            return this;
        }

        @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo.Builder
        public Builder withUpdated(Date date) {
            super.withUpdated(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<MobileDeviceSessionLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("mobile_device_session".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public MobileDeviceSessionLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                String str2 = null;
                MobileClientPlatform mobileClientPlatform = null;
                String str3 = null;
                Date date = null;
                Date date2 = null;
                MobileSessionLogInfo mobileSessionLogInfo = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("device_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("client_type".equals(mo4081)) {
                        mobileClientPlatform = MobileClientPlatform.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("ip_address".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("created".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("updated".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else if ("session_info".equals(mo4081)) {
                        mobileSessionLogInfo = (MobileSessionLogInfo) StoneSerializers.nullableStruct(MobileSessionLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("client_version".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("os_version".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("last_carrier".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"device_name\" missing.";
                } else {
                    if (mobileClientPlatform != null) {
                        MobileDeviceSessionLogInfo mobileDeviceSessionLogInfo = new MobileDeviceSessionLogInfo(str2, mobileClientPlatform, str3, date, date2, mobileSessionLogInfo, str4, str5, str6);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(mobileDeviceSessionLogInfo, mobileDeviceSessionLogInfo.toStringMultiline());
                        return mobileDeviceSessionLogInfo;
                    }
                    m5288 = "Required field \"client_type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(MobileDeviceSessionLogInfo mobileDeviceSessionLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("mobile_device_session", w51Var);
            w51Var.mo5803("device_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) mobileDeviceSessionLogInfo.deviceName, w51Var);
            w51Var.mo5803("client_type");
            MobileClientPlatform.Serializer.INSTANCE.serialize(mobileDeviceSessionLogInfo.clientType, w51Var);
            if (mobileDeviceSessionLogInfo.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) mobileDeviceSessionLogInfo.ipAddress, w51Var);
            }
            if (mobileDeviceSessionLogInfo.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) mobileDeviceSessionLogInfo.created, w51Var);
            }
            if (mobileDeviceSessionLogInfo.updated != null) {
                vs1.m9740("updated", w51Var).serialize((StoneSerializer) mobileDeviceSessionLogInfo.updated, w51Var);
            }
            if (mobileDeviceSessionLogInfo.sessionInfo != null) {
                w51Var.mo5803("session_info");
                StoneSerializers.nullableStruct(MobileSessionLogInfo.Serializer.INSTANCE).serialize((StructSerializer) mobileDeviceSessionLogInfo.sessionInfo, w51Var);
            }
            if (mobileDeviceSessionLogInfo.clientVersion != null) {
                zw1.m10447("client_version", w51Var).serialize((StoneSerializer) mobileDeviceSessionLogInfo.clientVersion, w51Var);
            }
            if (mobileDeviceSessionLogInfo.osVersion != null) {
                zw1.m10447("os_version", w51Var).serialize((StoneSerializer) mobileDeviceSessionLogInfo.osVersion, w51Var);
            }
            if (mobileDeviceSessionLogInfo.lastCarrier != null) {
                zw1.m10447("last_carrier", w51Var).serialize((StoneSerializer) mobileDeviceSessionLogInfo.lastCarrier, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MobileDeviceSessionLogInfo(String str, MobileClientPlatform mobileClientPlatform) {
        this(str, mobileClientPlatform, null, null, null, null, null, null, null);
    }

    public MobileDeviceSessionLogInfo(String str, MobileClientPlatform mobileClientPlatform, String str2, Date date, Date date2, MobileSessionLogInfo mobileSessionLogInfo, String str3, String str4, String str5) {
        super(str2, date, date2);
        this.sessionInfo = mobileSessionLogInfo;
        if (str == null) {
            jk.m6316("Required value for 'deviceName' is null");
            throw null;
        }
        this.deviceName = str;
        if (mobileClientPlatform == null) {
            jk.m6316("Required value for 'clientType' is null");
            throw null;
        }
        this.clientType = mobileClientPlatform;
        this.clientVersion = str3;
        this.osVersion = str4;
        this.lastCarrier = str5;
    }

    public static Builder newBuilder(String str, MobileClientPlatform mobileClientPlatform) {
        return new Builder(str, mobileClientPlatform);
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public boolean equals(Object obj) {
        MobileDeviceSessionLogInfo mobileDeviceSessionLogInfo;
        String str;
        String str2;
        MobileClientPlatform mobileClientPlatform;
        MobileClientPlatform mobileClientPlatform2;
        String str3;
        String str4;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        MobileSessionLogInfo mobileSessionLogInfo;
        MobileSessionLogInfo mobileSessionLogInfo2;
        String str5;
        String str6;
        String str7;
        String str8;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.deviceName) == (str2 = (mobileDeviceSessionLogInfo = (MobileDeviceSessionLogInfo) obj).deviceName) || str.equals(str2)) && (((mobileClientPlatform = this.clientType) == (mobileClientPlatform2 = mobileDeviceSessionLogInfo.clientType) || mobileClientPlatform.equals(mobileClientPlatform2)) && (((str3 = this.ipAddress) == (str4 = mobileDeviceSessionLogInfo.ipAddress) || (str3 != null && str3.equals(str4))) && (((date = this.created) == (date2 = mobileDeviceSessionLogInfo.created) || (date != null && date.equals(date2))) && (((date3 = this.updated) == (date4 = mobileDeviceSessionLogInfo.updated) || (date3 != null && date3.equals(date4))) && (((mobileSessionLogInfo = this.sessionInfo) == (mobileSessionLogInfo2 = mobileDeviceSessionLogInfo.sessionInfo) || (mobileSessionLogInfo != null && mobileSessionLogInfo.equals(mobileSessionLogInfo2))) && (((str5 = this.clientVersion) == (str6 = mobileDeviceSessionLogInfo.clientVersion) || (str5 != null && str5.equals(str6))) && ((str7 = this.osVersion) == (str8 = mobileDeviceSessionLogInfo.osVersion) || (str7 != null && str7.equals(str8))))))))))) {
            String str9 = this.lastCarrier;
            String str10 = mobileDeviceSessionLogInfo.lastCarrier;
            if (str9 == str10) {
                return true;
            }
            if (str9 != null && str9.equals(str10)) {
                return true;
            }
        }
        return false;
    }

    public MobileClientPlatform getClientType() {
        return this.clientType;
    }

    public String getClientVersion() {
        return this.clientVersion;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public Date getCreated() {
        return this.created;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public String getIpAddress() {
        return this.ipAddress;
    }

    public String getLastCarrier() {
        return this.lastCarrier;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public MobileSessionLogInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public Date getUpdated() {
        return this.updated;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.sessionInfo, this.deviceName, this.clientType, this.clientVersion, this.osVersion, this.lastCarrier});
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
