package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GeoLocationLogInfo {
    protected final String city;
    protected final String country;
    protected final String ipAddress;
    protected final String region;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String city;
        protected String country;
        protected final String ipAddress;
        protected String region;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'ipAddress' is null");
                throw null;
            }
            this.ipAddress = str;
            this.city = null;
            this.region = null;
            this.country = null;
        }

        public GeoLocationLogInfo build() {
            return new GeoLocationLogInfo(this.ipAddress, this.city, this.region, this.country);
        }

        public Builder withCity(String str) {
            this.city = str;
            return this;
        }

        public Builder withCountry(String str) {
            this.country = str;
            return this;
        }

        public Builder withRegion(String str) {
            this.region = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<GeoLocationLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GeoLocationLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GeoLocationLogInfo geoLocationLogInfo = null;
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
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("ip_address".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("city".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("region".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("country".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    geoLocationLogInfo = new GeoLocationLogInfo(str2, str3, str4, str5);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(geoLocationLogInfo, geoLocationLogInfo.toStringMultiline());
                    return geoLocationLogInfo;
                }
                m5288 = "Required field \"ip_address\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return geoLocationLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GeoLocationLogInfo geoLocationLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("ip_address");
            StoneSerializers.string().serialize((StoneSerializer<String>) geoLocationLogInfo.ipAddress, w51Var);
            if (geoLocationLogInfo.city != null) {
                zw1.m10447("city", w51Var).serialize((StoneSerializer) geoLocationLogInfo.city, w51Var);
            }
            if (geoLocationLogInfo.region != null) {
                zw1.m10447("region", w51Var).serialize((StoneSerializer) geoLocationLogInfo.region, w51Var);
            }
            if (geoLocationLogInfo.country != null) {
                zw1.m10447("country", w51Var).serialize((StoneSerializer) geoLocationLogInfo.country, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GeoLocationLogInfo(String str) {
        this(str, null, null, null);
    }

    public GeoLocationLogInfo(String str, String str2, String str3, String str4) {
        this.city = str2;
        this.region = str3;
        this.country = str4;
        if (str != null) {
            this.ipAddress = str;
        } else {
            jk.m6316("Required value for 'ipAddress' is null");
            throw null;
        }
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        GeoLocationLogInfo geoLocationLogInfo;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.ipAddress) == (str2 = (geoLocationLogInfo = (GeoLocationLogInfo) obj).ipAddress) || str.equals(str2)) && (((str3 = this.city) == (str4 = geoLocationLogInfo.city) || (str3 != null && str3.equals(str4))) && ((str5 = this.region) == (str6 = geoLocationLogInfo.region) || (str5 != null && str5.equals(str6)))))) {
            String str7 = this.country;
            String str8 = geoLocationLogInfo.country;
            if (str7 == str8) {
                return true;
            }
            if (str7 != null && str7.equals(str8)) {
                return true;
            }
        }
        return false;
    }

    public String getCity() {
        return this.city;
    }

    public String getCountry() {
        return this.country;
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public String getRegion() {
        return this.region;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.city, this.region, this.country, this.ipAddress});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
