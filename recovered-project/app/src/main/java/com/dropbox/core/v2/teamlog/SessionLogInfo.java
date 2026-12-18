package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.DesktopSessionLogInfo;
import com.dropbox.core.v2.teamlog.MobileSessionLogInfo;
import com.dropbox.core.v2.teamlog.WebSessionLogInfo;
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
public class SessionLogInfo {
    protected final String sessionId;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SessionLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("".equals(r1) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public SessionLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            SessionLogInfo deserialize;
            String str2 = null;
            SessionLogInfo sessionLogInfo = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("session_id", f61Var)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                deserialize = new SessionLogInfo(str2);
            } else if ("".equals(str)) {
                deserialize = INSTANCE.deserialize(f61Var, true);
            } else if ("web".equals(str)) {
                deserialize = WebSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
            } else if ("desktop".equals(str)) {
                deserialize = DesktopSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
            } else {
                if (!"mobile".equals(str)) {
                    hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                    return sessionLogInfo;
                }
                deserialize = MobileSessionLogInfo.Serializer.INSTANCE.deserialize(f61Var, true);
            }
            sessionLogInfo = deserialize;
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(sessionLogInfo, sessionLogInfo.toStringMultiline());
            return sessionLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SessionLogInfo sessionLogInfo, w51 w51Var, boolean z) {
            if (sessionLogInfo instanceof WebSessionLogInfo) {
                WebSessionLogInfo.Serializer.INSTANCE.serialize((WebSessionLogInfo) sessionLogInfo, w51Var, z);
                return;
            }
            if (sessionLogInfo instanceof DesktopSessionLogInfo) {
                DesktopSessionLogInfo.Serializer.INSTANCE.serialize((DesktopSessionLogInfo) sessionLogInfo, w51Var, z);
                return;
            }
            if (sessionLogInfo instanceof MobileSessionLogInfo) {
                MobileSessionLogInfo.Serializer.INSTANCE.serialize((MobileSessionLogInfo) sessionLogInfo, w51Var, z);
                return;
            }
            if (!z) {
                w51Var.mo5816();
            }
            if (sessionLogInfo.sessionId != null) {
                zw1.m10447("session_id", w51Var).serialize((StoneSerializer) sessionLogInfo.sessionId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SessionLogInfo() {
        this(null);
    }

    public SessionLogInfo(String str) {
        this.sessionId = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            String str = this.sessionId;
            String str2 = ((SessionLogInfo) obj).sessionId;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sessionId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
