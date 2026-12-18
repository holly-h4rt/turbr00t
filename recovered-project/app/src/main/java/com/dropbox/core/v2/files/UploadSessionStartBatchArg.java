package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.UploadSessionType;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadSessionStartBatchArg {
    protected final long numSessions;
    protected final UploadSessionType sessionType;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UploadSessionStartBatchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UploadSessionStartBatchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UploadSessionStartBatchArg uploadSessionStartBatchArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                UploadSessionType uploadSessionType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("num_sessions".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("session_type".equals(mo4081)) {
                        uploadSessionType = (UploadSessionType) StoneSerializers.nullable(UploadSessionType.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (l != null) {
                    uploadSessionStartBatchArg = new UploadSessionStartBatchArg(l.longValue(), uploadSessionType);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(uploadSessionStartBatchArg, uploadSessionStartBatchArg.toStringMultiline());
                    return uploadSessionStartBatchArg;
                }
                m5288 = "Required field \"num_sessions\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return uploadSessionStartBatchArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UploadSessionStartBatchArg uploadSessionStartBatchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("num_sessions");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(uploadSessionStartBatchArg.numSessions), w51Var);
            if (uploadSessionStartBatchArg.sessionType != null) {
                w51Var.mo5803("session_type");
                StoneSerializers.nullable(UploadSessionType.Serializer.INSTANCE).serialize((StoneSerializer) uploadSessionStartBatchArg.sessionType, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UploadSessionStartBatchArg(long j) {
        this(j, null);
    }

    public UploadSessionStartBatchArg(long j, UploadSessionType uploadSessionType) {
        this.sessionType = uploadSessionType;
        if (j < 1) {
            jk.m6316("Number 'numSessions' is smaller than 1L");
            throw null;
        }
        if (j <= 1000) {
            this.numSessions = j;
        } else {
            jk.m6316("Number 'numSessions' is larger than 1000L");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            UploadSessionStartBatchArg uploadSessionStartBatchArg = (UploadSessionStartBatchArg) obj;
            if (this.numSessions == uploadSessionStartBatchArg.numSessions) {
                UploadSessionType uploadSessionType = this.sessionType;
                UploadSessionType uploadSessionType2 = uploadSessionStartBatchArg.sessionType;
                if (uploadSessionType == uploadSessionType2) {
                    return true;
                }
                if (uploadSessionType != null && uploadSessionType.equals(uploadSessionType2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public long getNumSessions() {
        return this.numSessions;
    }

    public UploadSessionType getSessionType() {
        return this.sessionType;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.sessionType, Long.valueOf(this.numSessions)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
