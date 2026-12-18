package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.MinimalFileLinkMetadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PreviewResult {
    protected final FileMetadata fileMetadata;
    protected final MinimalFileLinkMetadata linkMetadata;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected FileMetadata fileMetadata = null;
        protected MinimalFileLinkMetadata linkMetadata = null;

        public PreviewResult build() {
            return new PreviewResult(this.fileMetadata, this.linkMetadata);
        }

        public Builder withFileMetadata(FileMetadata fileMetadata) {
            this.fileMetadata = fileMetadata;
            return this;
        }

        public Builder withLinkMetadata(MinimalFileLinkMetadata minimalFileLinkMetadata) {
            this.linkMetadata = minimalFileLinkMetadata;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PreviewResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PreviewResult deserialize(f61 f61Var, boolean z) {
            String str;
            FileMetadata fileMetadata = null;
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
            MinimalFileLinkMetadata minimalFileLinkMetadata = null;
            while (((cu1) f61Var).f3865 == o61.f10578) {
                String mo4081 = f61Var.mo4081();
                f61Var.mo5318();
                if ("file_metadata".equals(mo4081)) {
                    fileMetadata = (FileMetadata) StoneSerializers.nullableStruct(FileMetadata.Serializer.INSTANCE).deserialize(f61Var);
                } else if ("link_metadata".equals(mo4081)) {
                    minimalFileLinkMetadata = (MinimalFileLinkMetadata) StoneSerializers.nullableStruct(MinimalFileLinkMetadata.Serializer.INSTANCE).deserialize(f61Var);
                } else {
                    StoneSerializer.skipValue(f61Var);
                }
            }
            PreviewResult previewResult = new PreviewResult(fileMetadata, minimalFileLinkMetadata);
            if (!z) {
                StoneSerializer.expectEndObject(f61Var);
            }
            StoneDeserializerLogger.log(previewResult, previewResult.toStringMultiline());
            return previewResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PreviewResult previewResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            if (previewResult.fileMetadata != null) {
                w51Var.mo5803("file_metadata");
                StoneSerializers.nullableStruct(FileMetadata.Serializer.INSTANCE).serialize((StructSerializer) previewResult.fileMetadata, w51Var);
            }
            if (previewResult.linkMetadata != null) {
                w51Var.mo5803("link_metadata");
                StoneSerializers.nullableStruct(MinimalFileLinkMetadata.Serializer.INSTANCE).serialize((StructSerializer) previewResult.linkMetadata, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PreviewResult() {
        this(null, null);
    }

    public PreviewResult(FileMetadata fileMetadata, MinimalFileLinkMetadata minimalFileLinkMetadata) {
        this.fileMetadata = fileMetadata;
        this.linkMetadata = minimalFileLinkMetadata;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        PreviewResult previewResult;
        FileMetadata fileMetadata;
        FileMetadata fileMetadata2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((fileMetadata = this.fileMetadata) == (fileMetadata2 = (previewResult = (PreviewResult) obj).fileMetadata) || (fileMetadata != null && fileMetadata.equals(fileMetadata2)))) {
            MinimalFileLinkMetadata minimalFileLinkMetadata = this.linkMetadata;
            MinimalFileLinkMetadata minimalFileLinkMetadata2 = previewResult.linkMetadata;
            if (minimalFileLinkMetadata == minimalFileLinkMetadata2) {
                return true;
            }
            if (minimalFileLinkMetadata != null && minimalFileLinkMetadata.equals(minimalFileLinkMetadata2)) {
                return true;
            }
        }
        return false;
    }

    public FileMetadata getFileMetadata() {
        return this.fileMetadata;
    }

    public MinimalFileLinkMetadata getLinkMetadata() {
        return this.linkMetadata;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.fileMetadata, this.linkMetadata});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
