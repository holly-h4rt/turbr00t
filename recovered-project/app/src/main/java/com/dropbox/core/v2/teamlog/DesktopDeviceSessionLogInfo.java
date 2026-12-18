package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.DesktopPlatform;
import com.dropbox.core.v2.teamlog.DesktopSessionLogInfo;
import com.dropbox.core.v2.teamlog.DeviceSessionLogInfo;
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
public class DesktopDeviceSessionLogInfo extends DeviceSessionLogInfo {
    protected final DesktopPlatform clientType;
    protected final String clientVersion;
    protected final String hostName;
    protected final boolean isDeleteOnUnlinkSupported;
    protected final String platform;
    protected final DesktopSessionLogInfo sessionInfo;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends DeviceSessionLogInfo.Builder {
        protected final DesktopPlatform clientType;
        protected String clientVersion;
        protected final String hostName;
        protected final boolean isDeleteOnUnlinkSupported;
        protected final String platform;
        protected DesktopSessionLogInfo sessionInfo;

        public Builder(String str, DesktopPlatform desktopPlatform, String str2, boolean z) {
            if (str == null) {
                jk.m6316("Required value for 'hostName' is null");
                throw null;
            }
            this.hostName = str;
            if (desktopPlatform == null) {
                jk.m6316("Required value for 'clientType' is null");
                throw null;
            }
            this.clientType = desktopPlatform;
            if (str2 == null) {
                jk.m6316("Required value for 'platform' is null");
                throw null;
            }
            this.platform = str2;
            this.isDeleteOnUnlinkSupported = z;
            this.sessionInfo = null;
            this.clientVersion = null;
        }

        @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo.Builder
        public DesktopDeviceSessionLogInfo build() {
            return new DesktopDeviceSessionLogInfo(this.hostName, this.clientType, this.platform, this.isDeleteOnUnlinkSupported, this.ipAddress, this.created, this.updated, this.sessionInfo, this.clientVersion);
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

        public Builder withSessionInfo(DesktopSessionLogInfo desktopSessionLogInfo) {
            this.sessionInfo = desktopSessionLogInfo;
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
    public static class Serializer extends StructSerializer<DesktopDeviceSessionLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("desktop_device_session".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public DesktopDeviceSessionLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                Boolean bool = null;
                String str2 = null;
                DesktopPlatform desktopPlatform = null;
                String str3 = null;
                String str4 = null;
                Date date = null;
                Date date2 = null;
                DesktopSessionLogInfo desktopSessionLogInfo = null;
                String str5 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("host_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("client_type".equals(mo4081)) {
                        desktopPlatform = DesktopPlatform.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("platform".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("is_delete_on_unlink_supported".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("ip_address".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("created".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("updated".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else if ("session_info".equals(mo4081)) {
                        desktopSessionLogInfo = (DesktopSessionLogInfo) StoneSerializers.nullableStruct(DesktopSessionLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("client_version".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"host_name\" missing.";
                } else if (desktopPlatform == null) {
                    m5288 = "Required field \"client_type\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"platform\" missing.";
                } else {
                    if (bool != null) {
                        DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo = new DesktopDeviceSessionLogInfo(str2, desktopPlatform, str3, bool.booleanValue(), str4, date, date2, desktopSessionLogInfo, str5);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(desktopDeviceSessionLogInfo, desktopDeviceSessionLogInfo.toStringMultiline());
                        return desktopDeviceSessionLogInfo;
                    }
                    m5288 = "Required field \"is_delete_on_unlink_supported\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("desktop_device_session", w51Var);
            w51Var.mo5803("host_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) desktopDeviceSessionLogInfo.hostName, w51Var);
            w51Var.mo5803("client_type");
            DesktopPlatform.Serializer.INSTANCE.serialize(desktopDeviceSessionLogInfo.clientType, w51Var);
            w51Var.mo5803("platform");
            zw1.m10443(StoneSerializers.string(), desktopDeviceSessionLogInfo.platform, w51Var, "is_delete_on_unlink_supported").serialize((StoneSerializer) Boolean.valueOf(desktopDeviceSessionLogInfo.isDeleteOnUnlinkSupported), w51Var);
            if (desktopDeviceSessionLogInfo.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) desktopDeviceSessionLogInfo.ipAddress, w51Var);
            }
            if (desktopDeviceSessionLogInfo.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) desktopDeviceSessionLogInfo.created, w51Var);
            }
            if (desktopDeviceSessionLogInfo.updated != null) {
                vs1.m9740("updated", w51Var).serialize((StoneSerializer) desktopDeviceSessionLogInfo.updated, w51Var);
            }
            if (desktopDeviceSessionLogInfo.sessionInfo != null) {
                w51Var.mo5803("session_info");
                StoneSerializers.nullableStruct(DesktopSessionLogInfo.Serializer.INSTANCE).serialize((StructSerializer) desktopDeviceSessionLogInfo.sessionInfo, w51Var);
            }
            if (desktopDeviceSessionLogInfo.clientVersion != null) {
                zw1.m10447("client_version", w51Var).serialize((StoneSerializer) desktopDeviceSessionLogInfo.clientVersion, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DesktopDeviceSessionLogInfo(String str, DesktopPlatform desktopPlatform, String str2, boolean z) {
        this(str, desktopPlatform, str2, z, null, null, null, null, null);
    }

    public DesktopDeviceSessionLogInfo(String str, DesktopPlatform desktopPlatform, String str2, boolean z, String str3, Date date, Date date2, DesktopSessionLogInfo desktopSessionLogInfo, String str4) {
        super(str3, date, date2);
        this.sessionInfo = desktopSessionLogInfo;
        if (str == null) {
            jk.m6316("Required value for 'hostName' is null");
            throw null;
        }
        this.hostName = str;
        if (desktopPlatform == null) {
            jk.m6316("Required value for 'clientType' is null");
            throw null;
        }
        this.clientType = desktopPlatform;
        this.clientVersion = str4;
        if (str2 == null) {
            jk.m6316("Required value for 'platform' is null");
            throw null;
        }
        this.platform = str2;
        this.isDeleteOnUnlinkSupported = z;
    }

    public static Builder newBuilder(String str, DesktopPlatform desktopPlatform, String str2, boolean z) {
        return new Builder(str, desktopPlatform, str2, z);
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public boolean equals(Object obj) {
        DesktopDeviceSessionLogInfo desktopDeviceSessionLogInfo;
        String str;
        String str2;
        DesktopPlatform desktopPlatform;
        DesktopPlatform desktopPlatform2;
        String str3;
        String str4;
        String str5;
        String str6;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        DesktopSessionLogInfo desktopSessionLogInfo;
        DesktopSessionLogInfo desktopSessionLogInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.hostName) == (str2 = (desktopDeviceSessionLogInfo = (DesktopDeviceSessionLogInfo) obj).hostName) || str.equals(str2)) && (((desktopPlatform = this.clientType) == (desktopPlatform2 = desktopDeviceSessionLogInfo.clientType) || desktopPlatform.equals(desktopPlatform2)) && (((str3 = this.platform) == (str4 = desktopDeviceSessionLogInfo.platform) || str3.equals(str4)) && this.isDeleteOnUnlinkSupported == desktopDeviceSessionLogInfo.isDeleteOnUnlinkSupported && (((str5 = this.ipAddress) == (str6 = desktopDeviceSessionLogInfo.ipAddress) || (str5 != null && str5.equals(str6))) && (((date = this.created) == (date2 = desktopDeviceSessionLogInfo.created) || (date != null && date.equals(date2))) && (((date3 = this.updated) == (date4 = desktopDeviceSessionLogInfo.updated) || (date3 != null && date3.equals(date4))) && ((desktopSessionLogInfo = this.sessionInfo) == (desktopSessionLogInfo2 = desktopDeviceSessionLogInfo.sessionInfo) || (desktopSessionLogInfo != null && desktopSessionLogInfo.equals(desktopSessionLogInfo2)))))))))) {
            String str7 = this.clientVersion;
            String str8 = desktopDeviceSessionLogInfo.clientVersion;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public DesktopPlatform getClientType() {
        return this.clientType;
    }

    public String getClientVersion() {
        return this.clientVersion;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public Date getCreated() {
        return this.created;
    }

    public String getHostName() {
        return this.hostName;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public String getIpAddress() {
        return this.ipAddress;
    }

    public boolean getIsDeleteOnUnlinkSupported() {
        return this.isDeleteOnUnlinkSupported;
    }

    public String getPlatform() {
        return this.platform;
    }

    public DesktopSessionLogInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public Date getUpdated() {
        return this.updated;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.sessionInfo, this.hostName, this.clientType, this.clientVersion, this.platform, Boolean.valueOf(this.isDeleteOnUnlinkSupported)});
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
