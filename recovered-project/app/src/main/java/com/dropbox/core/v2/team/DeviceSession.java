package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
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
public class DeviceSession {
    protected final String country;
    protected final Date created;
    protected final String ipAddress;
    protected final String sessionId;
    protected final Date updated;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected String country;
        protected Date created;
        protected String ipAddress;
        protected final String sessionId;
        protected Date updated;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'sessionId' is null");
                throw null;
            }
            this.sessionId = str;
            this.ipAddress = null;
            this.country = null;
            this.created = null;
            this.updated = null;
        }

        public DeviceSession build() {
            return new DeviceSession(this.sessionId, this.ipAddress, this.country, this.created, this.updated);
        }

        public Builder withCountry(String str) {
            this.country = str;
            return this;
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
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<DeviceSession> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeviceSession deserialize(f61 f61Var, boolean z) {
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
                String str4 = null;
                Date date = null;
                Date date2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("session_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("ip_address".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("country".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("created".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("updated".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    DeviceSession deviceSession = new DeviceSession(str2, str3, str4, date, date2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(deviceSession, deviceSession.toStringMultiline());
                    return deviceSession;
                }
                m5288 = "Required field \"session_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeviceSession deviceSession, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("session_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) deviceSession.sessionId, w51Var);
            if (deviceSession.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) deviceSession.ipAddress, w51Var);
            }
            if (deviceSession.country != null) {
                zw1.m10447("country", w51Var).serialize((StoneSerializer) deviceSession.country, w51Var);
            }
            if (deviceSession.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) deviceSession.created, w51Var);
            }
            if (deviceSession.updated != null) {
                vs1.m9740("updated", w51Var).serialize((StoneSerializer) deviceSession.updated, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeviceSession(String str) {
        this(str, null, null, null, null);
    }

    public DeviceSession(String str, String str2, String str3, Date date, Date date2) {
        if (str == null) {
            jk.m6316("Required value for 'sessionId' is null");
            throw null;
        }
        this.sessionId = str;
        this.ipAddress = str2;
        this.country = str3;
        this.created = LangUtil.truncateMillis(date);
        this.updated = LangUtil.truncateMillis(date2);
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        DeviceSession deviceSession;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Date date;
        Date date2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.sessionId) == (str2 = (deviceSession = (DeviceSession) obj).sessionId) || str.equals(str2)) && (((str3 = this.ipAddress) == (str4 = deviceSession.ipAddress) || (str3 != null && str3.equals(str4))) && (((str5 = this.country) == (str6 = deviceSession.country) || (str5 != null && str5.equals(str6))) && ((date = this.created) == (date2 = deviceSession.created) || (date != null && date.equals(date2))))))) {
            Date date3 = this.updated;
            Date date4 = deviceSession.updated;
            if (date3 == date4) {
                return true;
            }
            if (date3 != null && date3.equals(date4)) {
                return true;
            }
        }
        return false;
    }

    public String getCountry() {
        return this.country;
    }

    public Date getCreated() {
        return this.created;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public Date getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sessionId, this.ipAddress, this.country, this.created, this.updated});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
