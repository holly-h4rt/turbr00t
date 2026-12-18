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
import i.zw1;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class UploadSessionStartArg {
    protected final boolean close;
    protected final String contentHash;
    protected final UploadSessionType sessionType;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected boolean close = false;
        protected UploadSessionType sessionType = null;
        protected String contentHash = null;

        public UploadSessionStartArg build() {
            return new UploadSessionStartArg(this.close, this.sessionType, this.contentHash);
        }

        public Builder withClose(Boolean bool) {
            this.close = bool != null ? bool.booleanValue() : false;
            return this;
        }

        public Builder withContentHash(String str) {
            String str2;
            if (str != null) {
                if (str.length() >= 64) {
                    str2 = str.length() > 64 ? "String 'contentHash' is longer than 64" : "String 'contentHash' is shorter than 64";
                }
                jk.m6316(str2);
                return null;
            }
            this.contentHash = str;
            return this;
        }

        public Builder withSessionType(UploadSessionType uploadSessionType) {
            this.sessionType = uploadSessionType;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UploadSessionStartArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UploadSessionStartArg deserialize(f61 f61Var, boolean z) {
            String str;
            UploadSessionType uploadSessionType = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str != null) {
                hb1.m5791(f30.m5288("No subtype found that matches tag: \"", str, "\""), f61Var);
                return null;
            }
            Boolean bool = Boolean.FALSE;
            String str2 = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("close".equals(mo4081)) {
                    bool = StoneSerializers.boolean_().deserialize(f61Var);
                } else if ("session_type".equals(mo4081)) {
                    uploadSessionType = (UploadSessionType) StoneSerializers.nullable(UploadSessionType.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("content_hash".equals(mo4081)) {
                    str2 = (String) zw1.m10448(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            UploadSessionStartArg uploadSessionStartArg = new UploadSessionStartArg(bool.booleanValue(), uploadSessionType, str2);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(uploadSessionStartArg, uploadSessionStartArg.toStringMultiline());
            return uploadSessionStartArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UploadSessionStartArg uploadSessionStartArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("close");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(uploadSessionStartArg.close), w51Var);
            if (uploadSessionStartArg.sessionType != null) {
                w51Var.mo5803("session_type");
                StoneSerializers.nullable(UploadSessionType.Serializer.INSTANCE).serialize((StoneSerializer) uploadSessionStartArg.sessionType, w51Var);
            }
            if (uploadSessionStartArg.contentHash != null) {
                zw1.m10447("content_hash", w51Var).serialize((StoneSerializer) uploadSessionStartArg.contentHash, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UploadSessionStartArg() {
        this(false, null, null);
    }

    public UploadSessionStartArg(boolean z, UploadSessionType uploadSessionType, String str) {
        this.close = z;
        this.sessionType = uploadSessionType;
        if (str != null) {
            if (str.length() < 64) {
                jk.m6316("String 'contentHash' is shorter than 64");
                throw null;
            }
            if (str.length() > 64) {
                jk.m6316("String 'contentHash' is longer than 64");
                throw null;
            }
        }
        this.contentHash = str;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        UploadSessionType uploadSessionType;
        UploadSessionType uploadSessionType2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass())) {
            UploadSessionStartArg uploadSessionStartArg = (UploadSessionStartArg) obj;
            if (this.close == uploadSessionStartArg.close && ((uploadSessionType = this.sessionType) == (uploadSessionType2 = uploadSessionStartArg.sessionType) || (uploadSessionType != null && uploadSessionType.equals(uploadSessionType2)))) {
                String str = this.contentHash;
                String str2 = uploadSessionStartArg.contentHash;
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

    public boolean getClose() {
        return this.close;
    }

    public String getContentHash() {
        return this.contentHash;
    }

    public UploadSessionType getSessionType() {
        return this.sessionType;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.close), this.sessionType, this.contentHash});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
