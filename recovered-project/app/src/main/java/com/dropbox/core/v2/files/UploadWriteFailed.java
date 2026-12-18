package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.WriteError;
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
public class UploadWriteFailed {
    protected final WriteError reason;
    protected final String uploadSessionId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UploadWriteFailed> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UploadWriteFailed deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UploadWriteFailed uploadWriteFailed = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                WriteError writeError = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("reason".equals(mo4081)) {
                        writeError = WriteError.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("upload_session_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (writeError == null) {
                    m5288 = "Required field \"reason\" missing.";
                } else {
                    if (str2 != null) {
                        uploadWriteFailed = new UploadWriteFailed(writeError, str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(uploadWriteFailed, uploadWriteFailed.toStringMultiline());
                        return uploadWriteFailed;
                    }
                    m5288 = "Required field \"upload_session_id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return uploadWriteFailed;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UploadWriteFailed uploadWriteFailed, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("reason");
            WriteError.Serializer.INSTANCE.serialize(uploadWriteFailed.reason, w51Var);
            w51Var.mo5803("upload_session_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) uploadWriteFailed.uploadSessionId, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UploadWriteFailed(WriteError writeError, String str) {
        if (writeError == null) {
            jk.m6316("Required value for 'reason' is null");
            throw null;
        }
        this.reason = writeError;
        if (str != null) {
            this.uploadSessionId = str;
        } else {
            jk.m6316("Required value for 'uploadSessionId' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        UploadWriteFailed uploadWriteFailed;
        WriteError writeError;
        WriteError writeError2;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((writeError = this.reason) == (writeError2 = (uploadWriteFailed = (UploadWriteFailed) obj).reason) || writeError.equals(writeError2)) && ((str = this.uploadSessionId) == (str2 = uploadWriteFailed.uploadSessionId) || str.equals(str2));
        }
        return true;
    }

    public WriteError getReason() {
        return this.reason;
    }

    public String getUploadSessionId() {
        return this.uploadSessionId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.reason, this.uploadSessionId});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
