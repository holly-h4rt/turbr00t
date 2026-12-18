package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.PathOrLink;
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
import idm.internet.download.manager.userscript.UserScript;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ThumbnailV2Arg {
    protected final ThumbnailFormat format;
    protected final ThumbnailMode mode;
    protected final PathOrLink resource;
    protected final ThumbnailSize size;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected ThumbnailFormat format;
        protected ThumbnailMode mode;
        protected final PathOrLink resource;
        protected ThumbnailSize size;

        public Builder(PathOrLink pathOrLink) {
            if (pathOrLink == null) {
                jk.m6316("Required value for 'resource' is null");
                throw null;
            }
            this.resource = pathOrLink;
            this.format = ThumbnailFormat.JPEG;
            this.size = ThumbnailSize.W64H64;
            this.mode = ThumbnailMode.STRICT;
        }

        public ThumbnailV2Arg build() {
            return new ThumbnailV2Arg(this.resource, this.format, this.size, this.mode);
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
    public static class Serializer extends StructSerializer<ThumbnailV2Arg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ThumbnailV2Arg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ThumbnailV2Arg thumbnailV2Arg = null;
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
                PathOrLink pathOrLink = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if (UserScript.RESOURCE_TYPE_RESOURCE.equals(mo4081)) {
                        pathOrLink = PathOrLink.Serializer.INSTANCE.deserialize(f61Var);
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
                if (pathOrLink != null) {
                    thumbnailV2Arg = new ThumbnailV2Arg(pathOrLink, thumbnailFormat, thumbnailSize, thumbnailMode);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(thumbnailV2Arg, thumbnailV2Arg.toStringMultiline());
                    return thumbnailV2Arg;
                }
                m5288 = "Required field \"resource\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return thumbnailV2Arg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ThumbnailV2Arg thumbnailV2Arg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803(UserScript.RESOURCE_TYPE_RESOURCE);
            PathOrLink.Serializer.INSTANCE.serialize(thumbnailV2Arg.resource, w51Var);
            w51Var.mo5803("format");
            ThumbnailFormat.Serializer.INSTANCE.serialize(thumbnailV2Arg.format, w51Var);
            w51Var.mo5803("size");
            ThumbnailSize.Serializer.INSTANCE.serialize(thumbnailV2Arg.size, w51Var);
            w51Var.mo5803("mode");
            ThumbnailMode.Serializer.INSTANCE.serialize(thumbnailV2Arg.mode, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ThumbnailV2Arg(PathOrLink pathOrLink) {
        this(pathOrLink, ThumbnailFormat.JPEG, ThumbnailSize.W64H64, ThumbnailMode.STRICT);
    }

    public ThumbnailV2Arg(PathOrLink pathOrLink, ThumbnailFormat thumbnailFormat, ThumbnailSize thumbnailSize, ThumbnailMode thumbnailMode) {
        if (pathOrLink == null) {
            jk.m6316("Required value for 'resource' is null");
            throw null;
        }
        this.resource = pathOrLink;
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

    public static Builder newBuilder(PathOrLink pathOrLink) {
        return new Builder(pathOrLink);
    }

    public boolean equals(Object obj) {
        ThumbnailV2Arg thumbnailV2Arg;
        PathOrLink pathOrLink;
        PathOrLink pathOrLink2;
        ThumbnailFormat thumbnailFormat;
        ThumbnailFormat thumbnailFormat2;
        ThumbnailSize thumbnailSize;
        ThumbnailSize thumbnailSize2;
        ThumbnailMode thumbnailMode;
        ThumbnailMode thumbnailMode2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((pathOrLink = this.resource) == (pathOrLink2 = (thumbnailV2Arg = (ThumbnailV2Arg) obj).resource) || pathOrLink.equals(pathOrLink2)) && (((thumbnailFormat = this.format) == (thumbnailFormat2 = thumbnailV2Arg.format) || thumbnailFormat.equals(thumbnailFormat2)) && (((thumbnailSize = this.size) == (thumbnailSize2 = thumbnailV2Arg.size) || thumbnailSize.equals(thumbnailSize2)) && ((thumbnailMode = this.mode) == (thumbnailMode2 = thumbnailV2Arg.mode) || thumbnailMode.equals(thumbnailMode2))));
        }
        return true;
    }

    public ThumbnailFormat getFormat() {
        return this.format;
    }

    public ThumbnailMode getMode() {
        return this.mode;
    }

    public PathOrLink getResource() {
        return this.resource;
    }

    public ThumbnailSize getSize() {
        return this.size;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.resource, this.format, this.size, this.mode});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
