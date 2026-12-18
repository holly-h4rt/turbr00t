package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.UploadSessionCursor;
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
public class UploadSessionAppendArg {
    protected final boolean close;
    protected final String contentHash;
    protected final UploadSessionCursor cursor;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected boolean close;
        protected String contentHash;
        protected final UploadSessionCursor cursor;

        public Builder(UploadSessionCursor uploadSessionCursor) {
            if (uploadSessionCursor == null) {
                jk.m6316("Required value for 'cursor' is null");
                throw null;
            }
            this.cursor = uploadSessionCursor;
            this.close = false;
            this.contentHash = null;
        }

        public UploadSessionAppendArg build() {
            return new UploadSessionAppendArg(this.cursor, this.close, this.contentHash);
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
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UploadSessionAppendArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UploadSessionAppendArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UploadSessionAppendArg uploadSessionAppendArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                UploadSessionCursor uploadSessionCursor = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("cursor".equals(mo4081)) {
                        uploadSessionCursor = UploadSessionCursor.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("close".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("content_hash".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (uploadSessionCursor != null) {
                    uploadSessionAppendArg = new UploadSessionAppendArg(uploadSessionCursor, bool.booleanValue(), str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(uploadSessionAppendArg, uploadSessionAppendArg.toStringMultiline());
                    return uploadSessionAppendArg;
                }
                m5288 = "Required field \"cursor\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return uploadSessionAppendArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UploadSessionAppendArg uploadSessionAppendArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("cursor");
            UploadSessionCursor.Serializer.INSTANCE.serialize((UploadSessionCursor.Serializer) uploadSessionAppendArg.cursor, w51Var);
            w51Var.mo5803("close");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(uploadSessionAppendArg.close), w51Var);
            if (uploadSessionAppendArg.contentHash != null) {
                zw1.m10447("content_hash", w51Var).serialize((StoneSerializer) uploadSessionAppendArg.contentHash, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UploadSessionAppendArg(UploadSessionCursor uploadSessionCursor) {
        this(uploadSessionCursor, false, null);
    }

    public UploadSessionAppendArg(UploadSessionCursor uploadSessionCursor, boolean z, String str) {
        if (uploadSessionCursor == null) {
            jk.m6316("Required value for 'cursor' is null");
            throw null;
        }
        this.cursor = uploadSessionCursor;
        this.close = z;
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

    public static Builder newBuilder(UploadSessionCursor uploadSessionCursor) {
        return new Builder(uploadSessionCursor);
    }

    public boolean equals(Object obj) {
        UploadSessionAppendArg uploadSessionAppendArg;
        UploadSessionCursor uploadSessionCursor;
        UploadSessionCursor uploadSessionCursor2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((uploadSessionCursor = this.cursor) == (uploadSessionCursor2 = (uploadSessionAppendArg = (UploadSessionAppendArg) obj).cursor) || uploadSessionCursor.equals(uploadSessionCursor2)) && this.close == uploadSessionAppendArg.close)) {
            String str = this.contentHash;
            String str2 = uploadSessionAppendArg.contentHash;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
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

    public UploadSessionCursor getCursor() {
        return this.cursor;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.cursor, Boolean.valueOf(this.close), this.contentHash});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
