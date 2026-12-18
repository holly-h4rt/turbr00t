package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.ThumbnailFormat;
import com.dropbox.core.v2.files.ThumbnailMode;
import com.dropbox.core.v2.files.ThumbnailSize;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ThumbnailArg {
    protected final ThumbnailFormat format;
    protected final ThumbnailMode mode;
    protected final String path;
    protected final ThumbnailSize size;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected ThumbnailFormat format;
        protected ThumbnailMode mode;
        protected final String path;
        protected ThumbnailSize size;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'path' is null");
                throw null;
            }
            if (!Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", str)) {
                jk.m6316("String 'path' does not match pattern");
                throw null;
            }
            this.path = str;
            this.format = ThumbnailFormat.JPEG;
            this.size = ThumbnailSize.W64H64;
            this.mode = ThumbnailMode.STRICT;
        }

        public ThumbnailArg build() {
            return new ThumbnailArg(this.path, this.format, this.size, this.mode);
        }

        public Builder withFormat(ThumbnailFormat thumbnailFormat) {
            if (thumbnailFormat == null) {
                thumbnailFormat = ThumbnailFormat.JPEG;
            }
            this.format = thumbnailFormat;
            return this;
        }

        public Builder withMode(ThumbnailMode thumbnailMode) {
            if (thumbnailMode == null) {
                thumbnailMode = ThumbnailMode.STRICT;
            }
            this.mode = thumbnailMode;
            return this;
        }

        public Builder withSize(ThumbnailSize thumbnailSize) {
            if (thumbnailSize == null) {
                thumbnailSize = ThumbnailSize.W64H64;
            }
            this.size = thumbnailSize;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ThumbnailArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ThumbnailArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ThumbnailArg thumbnailArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ThumbnailFormat thumbnailFormat = ThumbnailFormat.JPEG;
                ThumbnailSize thumbnailSize = ThumbnailSize.W64H64;
                ThumbnailMode thumbnailMode = ThumbnailMode.STRICT;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("format".equals(mo4081)) {
                        thumbnailFormat = ThumbnailFormat.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("size".equals(mo4081)) {
                        thumbnailSize = ThumbnailSize.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("mode".equals(mo4081)) {
                        thumbnailMode = ThumbnailMode.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    thumbnailArg = new ThumbnailArg(str2, thumbnailFormat, thumbnailSize, thumbnailMode);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(thumbnailArg, thumbnailArg.toStringMultiline());
                    return thumbnailArg;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return thumbnailArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ThumbnailArg thumbnailArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) thumbnailArg.path, w51Var);
            w51Var.mo5803("format");
            ThumbnailFormat.Serializer.INSTANCE.serialize(thumbnailArg.format, w51Var);
            w51Var.mo5803("size");
            ThumbnailSize.Serializer.INSTANCE.serialize(thumbnailArg.size, w51Var);
            w51Var.mo5803("mode");
            ThumbnailMode.Serializer.INSTANCE.serialize(thumbnailArg.mode, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ThumbnailArg(String str) {
        this(str, ThumbnailFormat.JPEG, ThumbnailSize.W64H64, ThumbnailMode.STRICT);
    }

    public ThumbnailArg(String str, ThumbnailFormat thumbnailFormat, ThumbnailSize thumbnailSize, ThumbnailMode thumbnailMode) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*|id:.*)|(rev:[0-9a-f]{9,})|(ns:[0-9]+(/.*)?)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (thumbnailFormat == null) {
            jk.m6316("Required value for 'format' is null");
            throw null;
        }
        this.format = thumbnailFormat;
        if (thumbnailSize == null) {
            jk.m6316("Required value for 'size' is null");
            throw null;
        }
        this.size = thumbnailSize;
        if (thumbnailMode != null) {
            this.mode = thumbnailMode;
        } else {
            jk.m6316("Required value for 'mode' is null");
            throw null;
        }
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        ThumbnailArg thumbnailArg;
        String str;
        String str2;
        ThumbnailFormat thumbnailFormat;
        ThumbnailFormat thumbnailFormat2;
        ThumbnailSize thumbnailSize;
        ThumbnailSize thumbnailSize2;
        ThumbnailMode thumbnailMode;
        ThumbnailMode thumbnailMode2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (thumbnailArg = (ThumbnailArg) obj).path) || str.equals(str2)) && (((thumbnailFormat = this.format) == (thumbnailFormat2 = thumbnailArg.format) || thumbnailFormat.equals(thumbnailFormat2)) && (((thumbnailSize = this.size) == (thumbnailSize2 = thumbnailArg.size) || thumbnailSize.equals(thumbnailSize2)) && ((thumbnailMode = this.mode) == (thumbnailMode2 = thumbnailArg.mode) || thumbnailMode.equals(thumbnailMode2))));
        }
        return true;
    }

    public ThumbnailFormat getFormat() {
        return this.format;
    }

    public ThumbnailMode getMode() {
        return this.mode;
    }

    public String getPath() {
        return this.path;
    }

    public ThumbnailSize getSize() {
        return this.size;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.format, this.size, this.mode});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
