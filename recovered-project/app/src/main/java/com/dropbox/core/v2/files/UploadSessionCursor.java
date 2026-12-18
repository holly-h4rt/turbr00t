package com.dropbox.core.v2.files;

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
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadSessionCursor {
    protected final long offset;
    protected final String sessionId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UploadSessionCursor> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UploadSessionCursor deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UploadSessionCursor uploadSessionCursor = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("session_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("offset".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"session_id\" missing.";
                } else {
                    if (l != null) {
                        uploadSessionCursor = new UploadSessionCursor(str2, l.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(uploadSessionCursor, uploadSessionCursor.toStringMultiline());
                        return uploadSessionCursor;
                    }
                    m5288 = "Required field \"offset\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return uploadSessionCursor;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UploadSessionCursor uploadSessionCursor, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("session_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) uploadSessionCursor.sessionId, w51Var);
            w51Var.mo5803("offset");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(uploadSessionCursor.offset), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UploadSessionCursor(String str, long j) {
        if (str == null) {
            jk.m6316("Required value for 'sessionId' is null");
            throw null;
        }
        this.sessionId = str;
        this.offset = j;
    }

    public boolean equals(Object obj) {
        UploadSessionCursor uploadSessionCursor;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.sessionId) == (str2 = (uploadSessionCursor = (UploadSessionCursor) obj).sessionId) || str.equals(str2)) && this.offset == uploadSessionCursor.offset;
        }
        return true;
    }

    public long getOffset() {
        return this.offset;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sessionId, Long.valueOf(this.offset)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
