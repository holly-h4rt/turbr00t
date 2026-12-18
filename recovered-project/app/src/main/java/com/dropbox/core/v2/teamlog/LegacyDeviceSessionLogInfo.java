package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.SessionLogInfo;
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
public class LegacyDeviceSessionLogInfo extends DeviceSessionLogInfo {
    protected final String clientVersion;
    protected final String deviceType;
    protected final String displayName;
    protected final Boolean isEmmManaged;
    protected final String legacyUniqId;
    protected final String macAddress;
    protected final String osVersion;
    protected final String platform;
    protected final SessionLogInfo sessionInfo;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends DeviceSessionLogInfo.Builder {
        protected SessionLogInfo sessionInfo = null;
        protected String displayName = null;
        protected Boolean isEmmManaged = null;
        protected String platform = null;
        protected String macAddress = null;
        protected String osVersion = null;
        protected String deviceType = null;
        protected String clientVersion = null;
        protected String legacyUniqId = null;

        @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo.Builder
        public LegacyDeviceSessionLogInfo build() {
            return new LegacyDeviceSessionLogInfo(this.ipAddress, this.created, this.updated, this.sessionInfo, this.displayName, this.isEmmManaged, this.platform, this.macAddress, this.osVersion, this.deviceType, this.clientVersion, this.legacyUniqId);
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

        public Builder withDeviceType(String str) {
            this.deviceType = str;
            return this;
        }

        public Builder withDisplayName(String str) {
            this.displayName = str;
            return this;
        }

        @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo.Builder
        public Builder withIpAddress(String str) {
            super.withIpAddress(str);
            return this;
        }

        public Builder withIsEmmManaged(Boolean bool) {
            this.isEmmManaged = bool;
            return this;
        }

        public Builder withLegacyUniqId(String str) {
            this.legacyUniqId = str;
            return this;
        }

        public Builder withMacAddress(String str) {
            this.macAddress = str;
            return this;
        }

        public Builder withOsVersion(String str) {
            this.osVersion = str;
            return this;
        }

        public Builder withPlatform(String str) {
            this.platform = str;
            return this;
        }

        public Builder withSessionInfo(SessionLogInfo sessionLogInfo) {
            this.sessionInfo = sessionLogInfo;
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
    public static class Serializer extends StructSerializer<LegacyDeviceSessionLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("legacy_device_session".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public LegacyDeviceSessionLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            String str2 = null;
            Date date = null;
            Date date2 = null;
            SessionLogInfo sessionLogInfo = null;
            String str3 = null;
            Boolean bool = null;
            String str4 = null;
            String str5 = null;
            String str6 = null;
            String str7 = null;
            String str8 = null;
            String str9 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("ip_address".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else if ("created".equals(mo4081)) {
                    date = (Date) vs1.m9743(f61Var);
                } else if ("updated".equals(mo4081)) {
                    date2 = (Date) vs1.m9743(f61Var);
                } else if ("session_info".equals(mo4081)) {
                    sessionLogInfo = (SessionLogInfo) StoneSerializers.nullableStruct(SessionLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("display_name".equals(mo4081)) {
                    str3 = (String) zw1.m10448(f61Var);
                } else if ("is_emm_managed".equals(mo4081)) {
                    bool = (Boolean) zw1.m10456(f61Var);
                } else if ("platform".equals(mo4081)) {
                    str4 = (String) zw1.m10448(f61Var);
                } else if ("mac_address".equals(mo4081)) {
                    str5 = (String) zw1.m10448(f61Var);
                } else if ("os_version".equals(mo4081)) {
                    str6 = (String) zw1.m10448(f61Var);
                } else if ("device_type".equals(mo4081)) {
                    str7 = (String) zw1.m10448(f61Var);
                } else if ("client_version".equals(mo4081)) {
                    str8 = (String) zw1.m10448(f61Var);
                } else if ("legacy_uniq_id".equals(mo4081)) {
                    str9 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            LegacyDeviceSessionLogInfo legacyDeviceSessionLogInfo = new LegacyDeviceSessionLogInfo(str2, date, date2, sessionLogInfo, str3, bool, str4, str5, str6, str7, str8, str9);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(legacyDeviceSessionLogInfo, legacyDeviceSessionLogInfo.toStringMultiline());
            return legacyDeviceSessionLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(LegacyDeviceSessionLogInfo legacyDeviceSessionLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("legacy_device_session", w51Var);
            if (legacyDeviceSessionLogInfo.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.ipAddress, w51Var);
            }
            if (legacyDeviceSessionLogInfo.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.created, w51Var);
            }
            if (legacyDeviceSessionLogInfo.updated != null) {
                vs1.m9740("updated", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.updated, w51Var);
            }
            if (legacyDeviceSessionLogInfo.sessionInfo != null) {
                w51Var.mo5803("session_info");
                StoneSerializers.nullableStruct(SessionLogInfo.Serializer.INSTANCE).serialize((StructSerializer) legacyDeviceSessionLogInfo.sessionInfo, w51Var);
            }
            if (legacyDeviceSessionLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.displayName, w51Var);
            }
            if (legacyDeviceSessionLogInfo.isEmmManaged != null) {
                zw1.m10453("is_emm_managed", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.isEmmManaged, w51Var);
            }
            if (legacyDeviceSessionLogInfo.platform != null) {
                zw1.m10447("platform", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.platform, w51Var);
            }
            if (legacyDeviceSessionLogInfo.macAddress != null) {
                zw1.m10447("mac_address", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.macAddress, w51Var);
            }
            if (legacyDeviceSessionLogInfo.osVersion != null) {
                zw1.m10447("os_version", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.osVersion, w51Var);
            }
            if (legacyDeviceSessionLogInfo.deviceType != null) {
                zw1.m10447("device_type", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.deviceType, w51Var);
            }
            if (legacyDeviceSessionLogInfo.clientVersion != null) {
                zw1.m10447("client_version", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.clientVersion, w51Var);
            }
            if (legacyDeviceSessionLogInfo.legacyUniqId != null) {
                zw1.m10447("legacy_uniq_id", w51Var).serialize((StoneSerializer) legacyDeviceSessionLogInfo.legacyUniqId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public LegacyDeviceSessionLogInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public LegacyDeviceSessionLogInfo(String str, Date date, Date date2, SessionLogInfo sessionLogInfo, String str2, Boolean bool, String str3, String str4, String str5, String str6, String str7, String str8) {
        super(str, date, date2);
        this.sessionInfo = sessionLogInfo;
        this.displayName = str2;
        this.isEmmManaged = bool;
        this.platform = str3;
        this.macAddress = str4;
        this.osVersion = str5;
        this.deviceType = str6;
        this.clientVersion = str7;
        this.legacyUniqId = str8;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public boolean equals(Object obj) {
        LegacyDeviceSessionLogInfo legacyDeviceSessionLogInfo;
        String str;
        String str2;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        SessionLogInfo sessionLogInfo;
        SessionLogInfo sessionLogInfo2;
        String str3;
        String str4;
        Boolean bool;
        Boolean bool2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.ipAddress) == (str2 = (legacyDeviceSessionLogInfo = (LegacyDeviceSessionLogInfo) obj).ipAddress) || (str != null && str.equals(str2))) && (((date = this.created) == (date2 = legacyDeviceSessionLogInfo.created) || (date != null && date.equals(date2))) && (((date3 = this.updated) == (date4 = legacyDeviceSessionLogInfo.updated) || (date3 != null && date3.equals(date4))) && (((sessionLogInfo = this.sessionInfo) == (sessionLogInfo2 = legacyDeviceSessionLogInfo.sessionInfo) || (sessionLogInfo != null && sessionLogInfo.equals(sessionLogInfo2))) && (((str3 = this.displayName) == (str4 = legacyDeviceSessionLogInfo.displayName) || (str3 != null && str3.equals(str4))) && (((bool = this.isEmmManaged) == (bool2 = legacyDeviceSessionLogInfo.isEmmManaged) || (bool != null && bool.equals(bool2))) && (((str5 = this.platform) == (str6 = legacyDeviceSessionLogInfo.platform) || (str5 != null && str5.equals(str6))) && (((str7 = this.macAddress) == (str8 = legacyDeviceSessionLogInfo.macAddress) || (str7 != null && str7.equals(str8))) && (((str9 = this.osVersion) == (str10 = legacyDeviceSessionLogInfo.osVersion) || (str9 != null && str9.equals(str10))) && (((str11 = this.deviceType) == (str12 = legacyDeviceSessionLogInfo.deviceType) || (str11 != null && str11.equals(str12))) && ((str13 = this.clientVersion) == (str14 = legacyDeviceSessionLogInfo.clientVersion) || (str13 != null && str13.equals(str14)))))))))))))) {
            String str15 = this.legacyUniqId;
            String str16 = legacyDeviceSessionLogInfo.legacyUniqId;
            if (str15 == str16) {
                return true;
            }
            if (str15 != null && str15.equals(str16)) {
                return true;
            }
        }
        return false;
    }

    public String getClientVersion() {
        return this.clientVersion;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public Date getCreated() {
        return this.created;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public String getIpAddress() {
        return this.ipAddress;
    }

    public Boolean getIsEmmManaged() {
        return this.isEmmManaged;
    }

    public String getLegacyUniqId() {
        return this.legacyUniqId;
    }

    public String getMacAddress() {
        return this.macAddress;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    public String getPlatform() {
        return this.platform;
    }

    public SessionLogInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public Date getUpdated() {
        return this.updated;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.sessionInfo, this.displayName, this.isEmmManaged, this.platform, this.macAddress, this.osVersion, this.deviceType, this.clientVersion, this.legacyUniqId});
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
