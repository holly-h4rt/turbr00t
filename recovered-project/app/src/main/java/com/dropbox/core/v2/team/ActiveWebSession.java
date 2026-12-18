package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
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
public class ActiveWebSession extends DeviceSession {
    protected final String browser;
    protected final Date expires;
    protected final String os;
    protected final String userAgent;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends DeviceSession.Builder {
        protected final String browser;
        protected Date expires;
        protected final String os;
        protected final String userAgent;

        public Builder(String str, String str2, String str3, String str4) {
            super(str);
            if (str2 == null) {
                jk.m6316("Required value for 'userAgent' is null");
                throw null;
            }
            this.userAgent = str2;
            if (str3 == null) {
                jk.m6316("Required value for 'os' is null");
                throw null;
            }
            this.os = str3;
            if (str4 == null) {
                jk.m6316("Required value for 'browser' is null");
                throw null;
            }
            this.browser = str4;
            this.expires = null;
        }

        @Override // com.dropbox.core.v2.team.DeviceSession.Builder
        public ActiveWebSession build() {
            return new ActiveWebSession(this.sessionId, this.userAgent, this.os, this.browser, this.ipAddress, this.country, this.created, this.updated, this.expires);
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

        public Builder withExpires(Date date) {
            this.expires = LangUtil.truncateMillis(date);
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
    public static class Serializer extends StructSerializer<ActiveWebSession> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ActiveWebSession deserialize(f61 f61Var, boolean z) {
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
                String str5 = null;
                String str6 = null;
                String str7 = null;
                Date date = null;
                Date date2 = null;
                Date date3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("session_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("user_agent".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("os".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("browser".equals(mo4081)) {
                        str5 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("ip_address".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("country".equals(mo4081)) {
                        str7 = (String) zw1.m10448(f61Var);
                    } else if ("created".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("updated".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else if ("expires".equals(mo4081)) {
                        date3 = (Date) vs1.m9743(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"session_id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"user_agent\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"os\" missing.";
                } else {
                    if (str5 != null) {
                        ActiveWebSession activeWebSession = new ActiveWebSession(str2, str3, str4, str5, str6, str7, date, date2, date3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(activeWebSession, activeWebSession.toStringMultiline());
                        return activeWebSession;
                    }
                    m5288 = "Required field \"browser\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ActiveWebSession activeWebSession, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("session_id");
            zw1.m10459(zw1.m10459(zw1.m10459(StoneSerializers.string(), activeWebSession.sessionId, w51Var, "user_agent"), activeWebSession.userAgent, w51Var, "os"), activeWebSession.os, w51Var, "browser").serialize((StoneSerializer) activeWebSession.browser, w51Var);
            if (activeWebSession.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) activeWebSession.ipAddress, w51Var);
            }
            if (activeWebSession.country != null) {
                zw1.m10447("country", w51Var).serialize((StoneSerializer) activeWebSession.country, w51Var);
            }
            if (activeWebSession.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) activeWebSession.created, w51Var);
            }
            if (activeWebSession.updated != null) {
                vs1.m9740("updated", w51Var).serialize((StoneSerializer) activeWebSession.updated, w51Var);
            }
            if (activeWebSession.expires != null) {
                vs1.m9740("expires", w51Var).serialize((StoneSerializer) activeWebSession.expires, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ActiveWebSession(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, null, null, null, null, null);
    }

    public ActiveWebSession(String str, String str2, String str3, String str4, String str5, String str6, Date date, Date date2, Date date3) {
        super(str, str5, str6, date, date2);
        if (str2 == null) {
            jk.m6316("Required value for 'userAgent' is null");
            throw null;
        }
        this.userAgent = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'os' is null");
            throw null;
        }
        this.os = str3;
        if (str4 == null) {
            jk.m6316("Required value for 'browser' is null");
            throw null;
        }
        this.browser = str4;
        this.expires = LangUtil.truncateMillis(date3);
    }

    public static Builder newBuilder(String str, String str2, String str3, String str4) {
        return new Builder(str, str2, str3, str4);
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public boolean equals(Object obj) {
        ActiveWebSession activeWebSession;
        String str;
        String str2;
        String str3;
        String str4;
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
        Date date3;
        Date date4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.sessionId) == (str2 = (activeWebSession = (ActiveWebSession) obj).sessionId) || str.equals(str2)) && (((str3 = this.userAgent) == (str4 = activeWebSession.userAgent) || str3.equals(str4)) && (((str5 = this.os) == (str6 = activeWebSession.os) || str5.equals(str6)) && (((str7 = this.browser) == (str8 = activeWebSession.browser) || str7.equals(str8)) && (((str9 = this.ipAddress) == (str10 = activeWebSession.ipAddress) || (str9 != null && str9.equals(str10))) && (((str11 = this.country) == (str12 = activeWebSession.country) || (str11 != null && str11.equals(str12))) && (((date = this.created) == (date2 = activeWebSession.created) || (date != null && date.equals(date2))) && ((date3 = this.updated) == (date4 = activeWebSession.updated) || (date3 != null && date3.equals(date4))))))))))) {
            Date date5 = this.expires;
            Date date6 = activeWebSession.expires;
            if (date5 == date6) {
                return true;
            }
            if (date5 != null && date5.equals(date6)) {
                return true;
            }
        }
        return false;
    }

    public String getBrowser() {
        return this.browser;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String getCountry() {
        return this.country;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public Date getCreated() {
        return this.created;
    }

    public Date getExpires() {
        return this.expires;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String getIpAddress() {
        return this.ipAddress;
    }

    public String getOs() {
        return this.os;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public String getSessionId() {
        return this.sessionId;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public Date getUpdated() {
        return this.updated;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    @Override // com.dropbox.core.v2.team.DeviceSession
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.userAgent, this.os, this.browser, this.expires});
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
