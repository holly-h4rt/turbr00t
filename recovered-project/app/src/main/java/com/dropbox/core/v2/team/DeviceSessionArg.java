package com.dropbox.core.v2.team;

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
/* loaded from: classes.dex */
public class DeviceSessionArg {
    protected final String sessionId;
    protected final String teamMemberId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<DeviceSessionArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DeviceSessionArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DeviceSessionArg deviceSessionArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("session_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("team_member_id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"session_id\" missing.";
                } else {
                    if (str3 != null) {
                        deviceSessionArg = new DeviceSessionArg(str2, str3);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(deviceSessionArg, deviceSessionArg.toStringMultiline());
                        return deviceSessionArg;
                    }
                    m5288 = "Required field \"team_member_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return deviceSessionArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeviceSessionArg deviceSessionArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("session_id");
            zw1.m10459(StoneSerializers.string(), deviceSessionArg.sessionId, w51Var, "team_member_id").serialize((StoneSerializer) deviceSessionArg.teamMemberId, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeviceSessionArg(String str, String str2) {
        if (str == null) {
            jk.m6316("Required value for 'sessionId' is null");
            throw null;
        }
        this.sessionId = str;
        if (str2 != null) {
            this.teamMemberId = str2;
        } else {
            jk.m6316("Required value for 'teamMemberId' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        DeviceSessionArg deviceSessionArg;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.sessionId) == (str2 = (deviceSessionArg = (DeviceSessionArg) obj).sessionId) || str.equals(str2)) && ((str3 = this.teamMemberId) == (str4 = deviceSessionArg.teamMemberId) || str3.equals(str4));
        }
        return true;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public String getTeamMemberId() {
        return this.teamMemberId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sessionId, this.teamMemberId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
