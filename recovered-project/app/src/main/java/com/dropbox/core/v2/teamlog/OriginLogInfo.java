package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AccessMethodLogInfo;
import com.dropbox.core.v2.teamlog.GeoLocationLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class OriginLogInfo {
    protected final AccessMethodLogInfo accessMethod;
    protected final GeoLocationLogInfo geoLocation;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<OriginLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public OriginLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            OriginLogInfo originLogInfo = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccessMethodLogInfo accessMethodLogInfo = null;
                GeoLocationLogInfo geoLocationLogInfo = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("access_method".equals(mo4081)) {
                        accessMethodLogInfo = AccessMethodLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("geo_location".equals(mo4081)) {
                        geoLocationLogInfo = (GeoLocationLogInfo) StoneSerializers.nullableStruct(GeoLocationLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accessMethodLogInfo != null) {
                    originLogInfo = new OriginLogInfo(accessMethodLogInfo, geoLocationLogInfo);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(originLogInfo, originLogInfo.toStringMultiline());
                    return originLogInfo;
                }
                m5288 = "Required field \"access_method\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return originLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(OriginLogInfo originLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("access_method");
            AccessMethodLogInfo.Serializer.INSTANCE.serialize(originLogInfo.accessMethod, w51Var);
            if (originLogInfo.geoLocation != null) {
                w51Var.mo5803("geo_location");
                StoneSerializers.nullableStruct(GeoLocationLogInfo.Serializer.INSTANCE).serialize((StructSerializer) originLogInfo.geoLocation, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public OriginLogInfo(AccessMethodLogInfo accessMethodLogInfo) {
        this(accessMethodLogInfo, null);
    }

    public OriginLogInfo(AccessMethodLogInfo accessMethodLogInfo, GeoLocationLogInfo geoLocationLogInfo) {
        this.geoLocation = geoLocationLogInfo;
        if (accessMethodLogInfo != null) {
            this.accessMethod = accessMethodLogInfo;
        } else {
            jk.m6316("Required value for 'accessMethod' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        OriginLogInfo originLogInfo;
        AccessMethodLogInfo accessMethodLogInfo;
        AccessMethodLogInfo accessMethodLogInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((accessMethodLogInfo = this.accessMethod) == (accessMethodLogInfo2 = (originLogInfo = (OriginLogInfo) obj).accessMethod) || accessMethodLogInfo.equals(accessMethodLogInfo2))) {
            GeoLocationLogInfo geoLocationLogInfo = this.geoLocation;
            GeoLocationLogInfo geoLocationLogInfo2 = originLogInfo.geoLocation;
            if (geoLocationLogInfo == geoLocationLogInfo2) {
                return true;
            }
            if (geoLocationLogInfo != null && geoLocationLogInfo.equals(geoLocationLogInfo2)) {
                return true;
            }
        }
        return false;
    }

    public AccessMethodLogInfo getAccessMethod() {
        return this.accessMethod;
    }

    public GeoLocationLogInfo getGeoLocation() {
        return this.geoLocation;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.geoLocation, this.accessMethod});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
