package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.DeviceSession;
import com.dropbox.core.v2.team.MobileClientPlatform;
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
/* loaded from: classes.dex */
public class MobileClientSession extends DeviceSession {
    protected final MobileClientPlatform clientType;
    protected final String clientVersion;
    protected final String deviceName;
    protected final String lastCarrier;
    protected final String osVersion;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends DeviceSession.Builder {
        protected final MobileClientPlatform clientType;
        protected String clientVersion;
        protected final String deviceName;
        protected String lastCarrier;
        protected String osVersion;

        public Builder(String str, String str2, MobileClientPlatform mobileClientPlatform) {
            super(str);
            if (str2 == null) {
                jk.m6316("Required value for 'deviceName' is null");
                throw null;
            }
            this.deviceName = str2;
            if (mobileClientPlatform == null) {
                jk.m6316("Required value for 'clientType' is null");
                throw null;
            }
            this.clientType = mobileClientPlatform;
            this.clientVersion = null;
            this.osVersion = null;
            this.lastCarrier = null;
        }

        @Override // com.dropbox.core.v2.team.DeviceSession.Builder
        public MobileClientSession build() {
            return new MobileClientSession(this.sessionId, this.deviceName, this.clientType, this.ipAddress, this.country, this.created, this.updated, this.clientVersion, this.osVersion, this.lastCarrier);
        }

        public Builder withClientVersion(String str) {
            this.clientVersion = str;
            return this;
        }

        @Override // com.dropbox.core.v2.team.DeviceSession.Builder
        public Builder withCountry(String str) {
            super.withCountry(str);
            return this;
        }

        @Override // com.dropbox.core.v2.team.DeviceSession.Builder
        public Builder withCreated(Date date) {
            super.withCreated(date);
            return this;
        }

        @Override // com.dropbox.core.v2.team.DeviceSession.Builder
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

        @Override // com.dropbox.core.v2.team.DeviceSession.Builder
        public Builder withUpdated(Date date) {
            super.withUpdated(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<MobileClientSession> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public MobileClientSession deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                MobileClientPlatform mobileClientPlatform = null;
                String str4 = null;
                String str5 = null;
                Date date = null;
                Date date2 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("session_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("device_name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("client_type".equals(mo4081)) {
                        mobileClientPlatform = MobileClientPlatform.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("ip_address".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("country".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("created".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("updated".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else if ("client_version".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("os_version".equals(mo4081)) {
                        str7 = (String) zw1.m10448(f61Var);
                    } else if ("last_carrier".equals(mo4081)) {
                        str8 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"session_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"device_name\" missing.";
                } else {
                    if (mobileClientPlatform != null) {
                        MobileClientSession mobileClientSession = new MobileClientSession(str2, str3, mobileClientPlatform, str4, str5, date, date2, str6, str7, str8);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(mobileClientSession, mobileClientSession.toStringMultiline());
                        return mobileClientSession;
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
        public void serialize(MobileClientSession mobileClientSession, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("session_id");
            zw1.m10459(StoneSerializers.string(), mobileClientSession.sessionId, w51Var, "device_name").serialize((StoneSerializer) mobileClientSession.deviceName, w51Var);
            w51Var.mo5803("client_type");
            MobileClientPlatform.Serializer.INSTANCE.serialize(mobileClientSession.clientType, w51Var);
            if (mobileClientSession.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) mobileClientSession.ipAddress, w51Var);
            }
            if (mobileClientSession.country != null) {
                zw1.m10447("country", w51Var).serialize((StoneSerializer) mobileClientSession.country, w51Var);
            }
            if (mobileClientSession.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) mobileClientSession.created, w51Var);
            }
            if (mobileClientSession.updated != null) {
                vs1.m9740("updated", w51Var).serialize((StoneSerializer) mobileClientSession.updated, w51Var);
            }
            if (mobileClientSession.clientVersion != null) {
                zw1.m10447("client_version", w51Var).serialize((StoneSerializer) mobileClientSession.clientVersion, w51Var);
            }
            if (mobileClientSession.osVersion != null) {
                zw1.m10447("os_version", w51Var).serialize((StoneSerializer) mobileClientSession.osVersion, w51Var);
            }
            if (mobileClientSession.lastCarrier != null) {
                zw1.m10447("last_carrier", w51Var).serialize((StoneSerializer) mobileClientSession.lastCarrier, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public MobileClientSession(String str, String str2, MobileClientPlatform mobileClientPlatform) {
        this(str, str2, mobileClientPlatform, null, null, null, null, null, null, null);
    }

    public MobileClientSession(String str, String str2, MobileClientPlatform mobileClientPlatform, String str3, String str4, Date date, Date date2, String str5, String str6, String str7) {
        super(str, str3, str4, date, date2);
        if (str2 == null) {
            jk.m6316("Required value for 'deviceName' is null");
            throw null;
        }
        this.deviceName = str2;
        if (mobileClientPlatform == null) {
            jk.m6316("Required value for 'clientType' is null");
            throw null;
        }
        this.clientType = mobileClientPlatform;
        this.clientVersion = str5;
        this.osVersion = str6;
        this.lastCarrier = str7;
    }

    public static Builder newBuilder(String str, String str2, MobileClientPlatform mobileClientPlatform) {
        return new Builder(str, str2, mobileClientPlatform);
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public boolean equals(Object obj) {
        MobileClientSession mobileClientSession;
        String str;
        String str2;
        String str3;
        String str4;
        MobileClientPlatform mobileClientPlatform;
        MobileClientPlatform mobileClientPlatform2;
        String str5;
        String str6;
        String str7;
        String str8;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        String str9;
        String str10;
        String str11;
        String str12;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.sessionId) == (str2 = (mobileClientSession = (MobileClientSession) obj).sessionId) || str.equals(str2)) && (((str3 = this.deviceName) == (str4 = mobileClientSession.deviceName) || str3.equals(str4)) && (((mobileClientPlatform = this.clientType) == (mobileClientPlatform2 = mobileClientSession.clientType) || mobileClientPlatform.equals(mobileClientPlatform2)) && (((str5 = this.ipAddress) == (str6 = mobileClientSession.ipAddress) || (str5 != null && str5.equals(str6))) && (((str7 = this.country) == (str8 = mobileClientSession.country) || (str7 != null && str7.equals(str8))) && (((date = this.created) == (date2 = mobileClientSession.created) || (date != null && date.equals(date2))) && (((date3 = this.updated) == (date4 = mobileClientSession.updated) || (date3 != null && date3.equals(date4))) && (((str9 = this.clientVersion) == (str10 = mobileClientSession.clientVersion) || (str9 != null && str9.equals(str10))) && ((str11 = this.osVersion) == (str12 = mobileClientSession.osVersion) || (str11 != null && str11.equals(str12)))))))))))) {
            String str13 = this.lastCarrier;
            String str14 = mobileClientSession.lastCarrier;
            if (str13 == str14) {
                return true;
            }
            if (str13 != null && str13.equals(str14)) {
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

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String getCountry() {
        return this.country;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public Date getCreated() {
        return this.created;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String getIpAddress() {
        return this.ipAddress;
    }

    public String getLastCarrier() {
        return this.lastCarrier;
    }

    public String getOsVersion() {
        return this.osVersion;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String getSessionId() {
        return this.sessionId;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public Date getUpdated() {
        return this.updated;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.deviceName, this.clientType, this.clientVersion, this.osVersion, this.lastCarrier});
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
