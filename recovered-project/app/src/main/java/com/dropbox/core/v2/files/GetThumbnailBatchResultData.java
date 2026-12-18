package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.FileMetadata;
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
public class GetThumbnailBatchResultData {
    protected final FileMetadata metadata;
    protected final String thumbnail;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<GetThumbnailBatchResultData> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public GetThumbnailBatchResultData deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            GetThumbnailBatchResultData getThumbnailBatchResultData = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FileMetadata fileMetadata = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("metadata".equals(mo4081)) {
                        fileMetadata = FileMetadata.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("thumbnail".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (fileMetadata == null) {
                    m5288 = "Required field \"metadata\" missing.";
                } else {
                    if (str2 != null) {
                        getThumbnailBatchResultData = new GetThumbnailBatchResultData(fileMetadata, str2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(getThumbnailBatchResultData, getThumbnailBatchResultData.toStringMultiline());
                        return getThumbnailBatchResultData;
                    }
                    m5288 = "Required field \"thumbnail\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return getThumbnailBatchResultData;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(GetThumbnailBatchResultData getThumbnailBatchResultData, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("metadata");
            FileMetadata.Serializer.INSTANCE.serialize((FileMetadata.Serializer) getThumbnailBatchResultData.metadata, w51Var);
            w51Var.mo5803("thumbnail");
            StoneSerializers.string().serialize((StoneSerializer<String>) getThumbnailBatchResultData.thumbnail, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public GetThumbnailBatchResultData(FileMetadata fileMetadata, String str) {
        if (fileMetadata == null) {
            jk.m6316("Required value for 'metadata' is null");
            throw null;
        }
        this.metadata = fileMetadata;
        if (str != null) {
            this.thumbnail = str;
        } else {
            jk.m6316("Required value for 'thumbnail' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        GetThumbnailBatchResultData getThumbnailBatchResultData;
        FileMetadata fileMetadata;
        FileMetadata fileMetadata2;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((fileMetadata = this.metadata) == (fileMetadata2 = (getThumbnailBatchResultData = (GetThumbnailBatchResultData) obj).metadata) || fileMetadata.equals(fileMetadata2)) && ((str = this.thumbnail) == (str2 = getThumbnailBatchResultData.thumbnail) || str.equals(str2));
        }
        return true;
    }

    public FileMetadata getMetadata() {
        return this.metadata;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.metadata, this.thumbnail});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
