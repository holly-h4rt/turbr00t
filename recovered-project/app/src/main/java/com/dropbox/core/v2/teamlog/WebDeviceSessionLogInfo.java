package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DeviceSessionLogInfo;
import com.dropbox.core.v2.teamlog.WebSessionLogInfo;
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
public class WebDeviceSessionLogInfo extends DeviceSessionLogInfo {
    protected final String browser;
    protected final String os;
    protected final WebSessionLogInfo sessionInfo;
    protected final String userAgent;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends DeviceSessionLogInfo.Builder {
        protected final String browser;
        protected final String os;
        protected WebSessionLogInfo sessionInfo;
        protected final String userAgent;

        public Builder(String str, String str2, String str3) {
            if (str == null) {
                jk.m6316("Required value for 'userAgent' is null");
                throw null;
            }
            this.userAgent = str;
            if (str2 == null) {
                jk.m6316("Required value for 'os' is null");
                throw null;
            }
            this.os = str2;
            if (str3 == null) {
                jk.m6316("Required value for 'browser' is null");
                throw null;
            }
            this.browser = str3;
            this.sessionInfo = null;
        }

        @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo.Builder
        public WebDeviceSessionLogInfo build() {
            return new WebDeviceSessionLogInfo(this.userAgent, this.os, this.browser, this.ipAddress, this.created, this.updated, this.sessionInfo);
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

        public Builder withSessionInfo(WebSessionLogInfo webSessionLogInfo) {
            this.sessionInfo = webSessionLogInfo;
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
    public static class Serializer extends StructSerializer<WebDeviceSessionLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("web_device_session".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public WebDeviceSessionLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                Date date = null;
                Date date2 = null;
                WebSessionLogInfo webSessionLogInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("user_agent".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("os".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("browser".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("ip_address".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("created".equals(mo4081)) {
                        date = (Date) vs1.m9743(f61Var);
                    } else if ("updated".equals(mo4081)) {
                        date2 = (Date) vs1.m9743(f61Var);
                    } else if ("session_info".equals(mo4081)) {
                        webSessionLogInfo = (WebSessionLogInfo) StoneSerializers.nullableStruct(WebSessionLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"user_agent\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"os\" missing.";
                } else {
                    if (str4 != null) {
                        WebDeviceSessionLogInfo webDeviceSessionLogInfo = new WebDeviceSessionLogInfo(str2, str3, str4, str5, date, date2, webSessionLogInfo);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(webDeviceSessionLogInfo, webDeviceSessionLogInfo.toStringMultiline());
                        return webDeviceSessionLogInfo;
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
        public void serialize(WebDeviceSessionLogInfo webDeviceSessionLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("web_device_session", w51Var);
            w51Var.mo5803("user_agent");
            zw1.m10459(zw1.m10459(StoneSerializers.string(), webDeviceSessionLogInfo.userAgent, w51Var, "os"), webDeviceSessionLogInfo.os, w51Var, "browser").serialize((StoneSerializer) webDeviceSessionLogInfo.browser, w51Var);
            if (webDeviceSessionLogInfo.ipAddress != null) {
                zw1.m10447("ip_address", w51Var).serialize((StoneSerializer) webDeviceSessionLogInfo.ipAddress, w51Var);
            }
            if (webDeviceSessionLogInfo.created != null) {
                vs1.m9740("created", w51Var).serialize((StoneSerializer) webDeviceSessionLogInfo.created, w51Var);
            }
            if (webDeviceSessionLogInfo.updated != null) {
                vs1.m9740("updated", w51Var).serialize((StoneSerializer) webDeviceSessionLogInfo.updated, w51Var);
            }
            if (webDeviceSessionLogInfo.sessionInfo != null) {
                w51Var.mo5803("session_info");
                StoneSerializers.nullableStruct(WebSessionLogInfo.Serializer.INSTANCE).serialize((StructSerializer) webDeviceSessionLogInfo.sessionInfo, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public WebDeviceSessionLogInfo(String str, String str2, String str3) {
        this(str, str2, str3, null, null, null, null);
    }

    public WebDeviceSessionLogInfo(String str, String str2, String str3, String str4, Date date, Date date2, WebSessionLogInfo webSessionLogInfo) {
        super(str4, date, date2);
        this.sessionInfo = webSessionLogInfo;
        if (str == null) {
            jk.m6316("Required value for 'userAgent' is null");
            throw null;
        }
        this.userAgent = str;
        if (str2 == null) {
            jk.m6316("Required value for 'os' is null");
            throw null;
        }
        this.os = str2;
        if (str3 != null) {
            this.browser = str3;
        } else {
            jk.m6316("Required value for 'browser' is null");
            throw null;
        }
    }

    public static Builder newBuilder(String str, String str2, String str3) {
        return new Builder(str, str2, str3);
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public boolean equals(Object obj) {
        WebDeviceSessionLogInfo webDeviceSessionLogInfo;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.userAgent) == (str2 = (webDeviceSessionLogInfo = (WebDeviceSessionLogInfo) obj).userAgent) || str.equals(str2)) && (((str3 = this.os) == (str4 = webDeviceSessionLogInfo.os) || str3.equals(str4)) && (((str5 = this.browser) == (str6 = webDeviceSessionLogInfo.browser) || str5.equals(str6)) && (((str7 = this.ipAddress) == (str8 = webDeviceSessionLogInfo.ipAddress) || (str7 != null && str7.equals(str8))) && (((date = this.created) == (date2 = webDeviceSessionLogInfo.created) || (date != null && date.equals(date2))) && ((date3 = this.updated) == (date4 = webDeviceSessionLogInfo.updated) || (date3 != null && date3.equals(date4))))))))) {
            WebSessionLogInfo webSessionLogInfo = this.sessionInfo;
            WebSessionLogInfo webSessionLogInfo2 = webDeviceSessionLogInfo.sessionInfo;
            if (webSessionLogInfo == webSessionLogInfo2) {
                return true;
            }
            if (webSessionLogInfo != null && webSessionLogInfo.equals(webSessionLogInfo2)) {
                return true;
            }
        }
        return false;
    }

    public String getBrowser() {
        return this.browser;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public Date getCreated() {
        return this.created;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public String getIpAddress() {
        return this.ipAddress;
    }

    public String getOs() {
        return this.os;
    }

    public WebSessionLogInfo getSessionInfo() {
        return this.sessionInfo;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public Date getUpdated() {
        return this.updated;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    @Override // com.dropbox.core.v2.teamlog.DeviceSessionLogInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.sessionInfo, this.userAgent, this.os, this.browser});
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
