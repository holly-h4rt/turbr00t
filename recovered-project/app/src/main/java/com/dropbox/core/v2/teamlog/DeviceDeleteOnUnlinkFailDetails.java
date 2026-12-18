package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.SessionLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DeviceDeleteOnUnlinkFailDetails {
    protected final String displayName;
    protected final long numFailures;
    protected final SessionLogInfo sessionInfo;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected final long numFailures;
        protected SessionLogInfo sessionInfo = null;
        protected String displayName = null;

        public Builder(long j) {
            this.numFailures = j;
        }

        public DeviceDeleteOnUnlinkFailDetails build() {
            return new DeviceDeleteOnUnlinkFailDetails(this.numFailures, this.sessionInfo, this.displayName);
        }

        public Builder withDisplayName(String str) {
            this.displayName = str;
            return this;
        }

        public Builder withSessionInfo(SessionLogInfo sessionLogInfo) {
            this.sessionInfo = sessionLogInfo;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DeviceDeleteOnUnlinkFailDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeviceDeleteOnUnlinkFailDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DeviceDeleteOnUnlinkFailDetails deviceDeleteOnUnlinkFailDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                SessionLogInfo sessionLogInfo = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("num_failures".equals(mo4081)) {
                        l = StoneSerializers.int64().deserialize(f61Var);
                    } else if ("session_info".equals(mo4081)) {
                        sessionLogInfo = (SessionLogInfo) StoneSerializers.nullableStruct(SessionLogInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("display_name".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l != null) {
                    deviceDeleteOnUnlinkFailDetails = new DeviceDeleteOnUnlinkFailDetails(l.longValue(), sessionLogInfo, str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(deviceDeleteOnUnlinkFailDetails, deviceDeleteOnUnlinkFailDetails.toStringMultiline());
                    return deviceDeleteOnUnlinkFailDetails;
                }
                m5288 = "Required field \"num_failures\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return deviceDeleteOnUnlinkFailDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeviceDeleteOnUnlinkFailDetails deviceDeleteOnUnlinkFailDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("num_failures");
            StoneSerializers.int64().serialize((StoneSerializer<Long>) Long.valueOf(deviceDeleteOnUnlinkFailDetails.numFailures), w51Var);
            if (deviceDeleteOnUnlinkFailDetails.sessionInfo != null) {
                w51Var.mo5803("session_info");
                StoneSerializers.nullableStruct(SessionLogInfo.Serializer.INSTANCE).serialize((StructSerializer) deviceDeleteOnUnlinkFailDetails.sessionInfo, w51Var);
            }
            if (deviceDeleteOnUnlinkFailDetails.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) deviceDeleteOnUnlinkFailDetails.displayName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeviceDeleteOnUnlinkFailDetails(long j) {
        this(j, null, null);
    }

    public DeviceDeleteOnUnlinkFailDetails(long j, SessionLogInfo sessionLogInfo, String str) {
        this.sessionInfo = sessionLogInfo;
        this.displayName = str;
        this.numFailures = j;
    }

    public static Builder newBuilder(long j) {
        return new Builder(j);
    }

    public boolean equals(Object obj) {
        SessionLogInfo sessionLogInfo;
        SessionLogInfo sessionLogInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            DeviceDeleteOnUnlinkFailDetails deviceDeleteOnUnlinkFailDetails = (DeviceDeleteOnUnlinkFailDetails) obj;
            if (this.numFailures == deviceDeleteOnUnlinkFailDetails.numFailures && ((sessionLogInfo = this.sessionInfo) == (sessionLogInfo2 = deviceDeleteOnUnlinkFailDetails.sessionInfo) || (sessionLogInfo != null && sessionLogInfo.equals(sessionLogInfo2)))) {
                String str = this.displayName;
                String str2 = deviceDeleteOnUnlinkFailDetails.displayName;
                if (str == str2) {
                    return true;
                }
                if (str != null && str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public long getNumFailures() {
        return this.numFailures;
    }

    public SessionLogInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sessionInfo, this.displayName, Long.valueOf(this.numFailures)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
