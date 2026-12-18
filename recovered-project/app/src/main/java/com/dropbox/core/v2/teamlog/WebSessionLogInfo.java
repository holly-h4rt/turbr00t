package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class WebSessionLogInfo extends SessionLogInfo {

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<WebSessionLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("web".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public WebSessionLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String str2 = null;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            while (((cu1) f61Var).f3865 == o61.f10578) {
                if (zw1.m10458("session_id", f61Var)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            WebSessionLogInfo webSessionLogInfo = new WebSessionLogInfo(str2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(webSessionLogInfo, webSessionLogInfo.toStringMultiline());
            return webSessionLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(WebSessionLogInfo webSessionLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("web", w51Var);
            if (webSessionLogInfo.sessionId != null) {
                zw1.m10447("session_id", w51Var).serialize((StoneSerializer) webSessionLogInfo.sessionId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public WebSessionLogInfo() {
        this(null);
    }

    public WebSessionLogInfo(String str) {
        super(str);
    }

    @Override // com.dropbox.core.v2.teamlog.SessionLogInfo
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            String str = this.sessionId;
            String str2 = ((WebSessionLogInfo) obj).sessionId;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.teamlog.SessionLogInfo
    public String getSessionId() {
        return this.sessionId;
    }

    @Override // com.dropbox.core.v2.teamlog.SessionLogInfo
    public int hashCode() {
        return getClass().toString().hashCode();
    }

    @Override // com.dropbox.core.v2.teamlog.SessionLogInfo
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.teamlog.SessionLogInfo
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
