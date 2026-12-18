package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.team.RevokeDeviceSessionError;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class RevokeDeviceSessionStatus {
    protected final RevokeDeviceSessionError errorType;
    protected final boolean success;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<RevokeDeviceSessionStatus> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public RevokeDeviceSessionStatus deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            RevokeDeviceSessionStatus revokeDeviceSessionStatus = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = null;
                RevokeDeviceSessionError revokeDeviceSessionError = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("success".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("error_type".equals(mo4081)) {
                        revokeDeviceSessionError = (RevokeDeviceSessionError) StoneSerializers.nullable(RevokeDeviceSessionError.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (bool != null) {
                    revokeDeviceSessionStatus = new RevokeDeviceSessionStatus(bool.booleanValue(), revokeDeviceSessionError);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(revokeDeviceSessionStatus, revokeDeviceSessionStatus.toStringMultiline());
                    return revokeDeviceSessionStatus;
                }
                m5288 = "Required field \"success\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return revokeDeviceSessionStatus;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(RevokeDeviceSessionStatus revokeDeviceSessionStatus, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("success");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(revokeDeviceSessionStatus.success), w51Var);
            if (revokeDeviceSessionStatus.errorType != null) {
                w51Var.mo5803("error_type");
                StoneSerializers.nullable(RevokeDeviceSessionError.Serializer.INSTANCE).serialize((StoneSerializer) revokeDeviceSessionStatus.errorType, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public RevokeDeviceSessionStatus(boolean z) {
        this(z, null);
    }

    public RevokeDeviceSessionStatus(boolean z, RevokeDeviceSessionError revokeDeviceSessionError) {
        this.success = z;
        this.errorType = revokeDeviceSessionError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            RevokeDeviceSessionStatus revokeDeviceSessionStatus = (RevokeDeviceSessionStatus) obj;
            if (this.success == revokeDeviceSessionStatus.success) {
                RevokeDeviceSessionError revokeDeviceSessionError = this.errorType;
                RevokeDeviceSessionError revokeDeviceSessionError2 = revokeDeviceSessionStatus.errorType;
                if (revokeDeviceSessionError == revokeDeviceSessionError2) {
                    return true;
                }
                if (revokeDeviceSessionError != null && revokeDeviceSessionError.equals(revokeDeviceSessionError2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public RevokeDeviceSessionError getErrorType() {
        return this.errorType;
    }

    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.success), this.errorType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
