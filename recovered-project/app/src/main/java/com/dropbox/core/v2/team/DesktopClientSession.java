package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.DesktopPlatform;
import com.dropbox.core.v2.team.DeviceSession;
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
public class DesktopClientSession extends DeviceSession {
    protected final DesktopPlatform clientType;
    protected final String clientVersion;
    protected final String hostName;
    protected final boolean isDeleteOnUnlinkSupported;
    protected final String platform;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends DeviceSession.Builder {
        protected final DesktopPlatform clientType;
        protected final String clientVersion;
        protected final String hostName;
        protected final boolean isDeleteOnUnlinkSupported;
        protected final String platform;

        public Builder(String str, String str2, DesktopPlatform desktopPlatform, String str3, String str4, boolean z) {
            super(str);
            if (str2 == null) {
                jk.m6316("Required value for 'hostName' is null");
                throw null;
            }
            this.hostName = str2;
            if (desktopPlatform == null) {
                jk.m6316("Required value for 'clientType' is null");
                throw null;
            }
            this.clientType = desktopPlatform;
            if (str3 == null) {
                jk.m6316("Required value for 'clientVersion' is null");
                throw null;
            }
            this.clientVersion = str3;
            if (str4 == null) {
                jk.m6316("Required value for 'platform' is null");
                throw null;
            }
            this.platform = str4;
            this.isDeleteOnUnlinkSupported = z;
        }

        @Override // com.dropbox.core.v2.team.DeviceSession.Builder
        public DesktopClientSession build() {
            return new DesktopClientSession(this.sessionId, this.hostName, this.clientType, this.clientVersion, this.platform, this.isDeleteOnUnlinkSupported, this.ipAddress, this.country, this.created, this.updated);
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

        @Override // com.dropbox.core.v2.team.DeviceSession.Builder
        public Builder withUpdated(Date date) {
            super.withUpdated(date);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<DesktopClientSession> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DesktopClientSession deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                String str2 = null;
                String str3 = null;
                DesktopPlatform desktopPlatform = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                Date date = null;
                Date date2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("session_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("host_name".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("client_type".equals(mo4081)) {
                        desktopPlatform = DesktopPlatform.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("client_version".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("platform".equals(mo4081)) {
                        str5 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("is_delete_on_unlink_supported".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("ip_address".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("country".equals(mo4081)) {
                        str7 = (String) zw1.m10448(f61Var);
                    } else if ("created".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("updated".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"session_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"host_name\" missing.";
                } else if (desktopPlatform == null) {
                    m5288 = "Required field \"client_type\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"client_version\" missing.";
                } else if (str5 == null) {
                    m5288 = "Required field \"platform\" missing.";
                } else {
                    if (bool != null) {
                        DesktopClientSession desktopClientSession = new DesktopClientSession(str2, str3, desktopPlatform, str4, str5, bool.booleanValue(), str6, str7, date, date2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(desktopClientSession, desktopClientSession.toStringMultiline());
                        return desktopClientSession;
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
        public void serialize(DesktopClientSession desktopClientSession, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("session_id");
            zw1.m10459(StoneSerializers.string(), desktopClientSession.sessionId, w51Var, "host_name").serialize((StoneSerializer) desktopClientSession.hostName, w51Var);
            w51Var.mo5803("client_type");
            DesktopPlatform.Serializer.INSTANCE.serialize(desktopClientSession.clientType, w51Var);
            w51Var.mo5803("client_version");
            zw1.m10443(zw1.m10459(StoneSerializers.string(), desktopClientSession.clientVersion, w51Var, "platform"), desktopClientSession.platform, w51Var, "is_delete_on_unlink_supported").serialize((StoneSerializer) Boolean.valueOf(desktopClientSession.isDeleteOnUnlinkSupported), w51Var);
            if (desktopClientSession.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) desktopClientSession.ipAddress, w51Var);
            }
            if (desktopClientSession.country != null) {
                zw1.m10447("country", w51Var).serialize((StoneSerializer) desktopClientSession.country, w51Var);
            }
            if (desktopClientSession.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) desktopClientSession.created, w51Var);
            }
            if (desktopClientSession.updated != null) {
                vs1.m9740("updated", w51Var).serialize((StoneSerializer) desktopClientSession.updated, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DesktopClientSession(String str, String str2, DesktopPlatform desktopPlatform, String str3, String str4, boolean z) {
        this(str, str2, desktopPlatform, str3, str4, z, null, null, null, null);
    }

    public DesktopClientSession(String str, String str2, DesktopPlatform desktopPlatform, String str3, String str4, boolean z, String str5, String str6, Date date, Date date2) {
        super(str, str5, str6, date, date2);
        if (str2 == null) {
            jk.m6316("Required value for 'hostName' is null");
            throw null;
        }
        this.hostName = str2;
        if (desktopPlatform == null) {
            jk.m6316("Required value for 'clientType' is null");
            throw null;
        }
        this.clientType = desktopPlatform;
        if (str3 == null) {
            jk.m6316("Required value for 'clientVersion' is null");
            throw null;
        }
        this.clientVersion = str3;
        if (str4 == null) {
            jk.m6316("Required value for 'platform' is null");
            throw null;
        }
        this.platform = str4;
        this.isDeleteOnUnlinkSupported = z;
    }

    public static Builder newBuilder(String str, String str2, DesktopPlatform desktopPlatform, String str3, String str4, boolean z) {
        return new Builder(str, str2, desktopPlatform, str3, str4, z);
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public boolean equals(Object obj) {
        DesktopClientSession desktopClientSession;
        String str;
        String str2;
        String str3;
        String str4;
        DesktopPlatform desktopPlatform;
        DesktopPlatform desktopPlatform2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.sessionId) == (str2 = (desktopClientSession = (DesktopClientSession) obj).sessionId) || str.equals(str2)) && (((str3 = this.hostName) == (str4 = desktopClientSession.hostName) || str3.equals(str4)) && (((desktopPlatform = this.clientType) == (desktopPlatform2 = desktopClientSession.clientType) || desktopPlatform.equals(desktopPlatform2)) && (((str5 = this.clientVersion) == (str6 = desktopClientSession.clientVersion) || str5.equals(str6)) && (((str7 = this.platform) == (str8 = desktopClientSession.platform) || str7.equals(str8)) && this.isDeleteOnUnlinkSupported == desktopClientSession.isDeleteOnUnlinkSupported && (((str9 = this.ipAddress) == (str10 = desktopClientSession.ipAddress) || (str9 != null && str9.equals(str10))) && (((str11 = this.country) == (str12 = desktopClientSession.country) || (str11 != null && str11.equals(str12))) && ((date = this.created) == (date2 = desktopClientSession.created) || (date != null && date.equals(date2))))))))))) {
            Date date3 = this.updated;
            Date date4 = desktopClientSession.updated;
            if (date3 == date4) {
                return true;
            }
            if (date3 != null && date3.equals(date4)) {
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

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String getCountry() {
        return this.country;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public Date getCreated() {
        return this.created;
    }

    public String getHostName() {
        return this.hostName;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String getIpAddress() {
        return this.ipAddress;
    }

    public boolean getIsDeleteOnUnlinkSupported() {
        return this.isDeleteOnUnlinkSupported;
    }

    public String getPlatform() {
        return this.platform;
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.hostName, this.clientType, this.clientVersion, this.platform, Boolean.valueOf(this.isDeleteOnUnlinkSupported)});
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
