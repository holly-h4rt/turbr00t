package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.FileOrFolderLogInfo;
import com.dropbox.core.v2.teamlog.PathLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FolderLogInfo extends FileOrFolderLogInfo {
    protected final Long fileCount;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder extends FileOrFolderLogInfo.Builder {
        protected Long fileCount;

        public Builder(PathLogInfo pathLogInfo) {
            super(pathLogInfo);
            this.fileCount = null;
        }

        @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo.Builder
        public FolderLogInfo build() {
            return new FolderLogInfo(this.path, this.displayName, this.fileId, this.fileSize, this.fileCount);
        }

        @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo.Builder
        public Builder withDisplayName(String str) {
            super.withDisplayName(str);
            return this;
        }

        public Builder withFileCount(Long l) {
            this.fileCount = l;
            return this;
        }

        @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo.Builder
        public Builder withFileId(String str) {
            super.withFileId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo.Builder
        public Builder withFileSize(Long l) {
            super.withFileSize(l);
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FolderLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FolderLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                PathLogInfo pathLogInfo = null;
                String str2 = null;
                String str3 = null;
                Long l = null;
                Long l2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        pathLogInfo = PathLogInfo.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("display_name".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else if ("file_id".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("file_size".equals(mo4081)) {
                        l = (Long) StoneSerializers.nullable(StoneSerializers.uInt64()).deserialize(f61Var);
                    } else if ("file_count".equals(mo4081)) {
                        l2 = (Long) StoneSerializers.nullable(StoneSerializers.uInt64()).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (pathLogInfo != null) {
                    FolderLogInfo folderLogInfo = new FolderLogInfo(pathLogInfo, str2, str3, l, l2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(folderLogInfo, folderLogInfo.toStringMultiline());
                    return folderLogInfo;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FolderLogInfo folderLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            PathLogInfo.Serializer.INSTANCE.serialize((PathLogInfo.Serializer) folderLogInfo.path, w51Var);
            if (folderLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) folderLogInfo.displayName, w51Var);
            }
            if (folderLogInfo.fileId != null) {
                zw1.m10447("file_id", w51Var).serialize((StoneSerializer) folderLogInfo.fileId, w51Var);
            }
            if (folderLogInfo.fileSize != null) {
                w51Var.mo5803("file_size");
                StoneSerializers.nullable(StoneSerializers.uInt64()).serialize((StoneSerializer) folderLogInfo.fileSize, w51Var);
            }
            if (folderLogInfo.fileCount != null) {
                w51Var.mo5803("file_count");
                StoneSerializers.nullable(StoneSerializers.uInt64()).serialize((StoneSerializer) folderLogInfo.fileCount, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FolderLogInfo(PathLogInfo pathLogInfo) {
        this(pathLogInfo, null, null, null, null);
    }

    public FolderLogInfo(PathLogInfo pathLogInfo, String str, String str2, Long l, Long l2) {
        super(pathLogInfo, str, str2, l);
        this.fileCount = l2;
    }

    public static Builder newBuilder(PathLogInfo pathLogInfo) {
        return new Builder(pathLogInfo);
    }

    @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo
    public boolean equals(Object obj) {
        FolderLogInfo folderLogInfo;
        PathLogInfo pathLogInfo;
        PathLogInfo pathLogInfo2;
        String str;
        String str2;
        String str3;
        String str4;
        Long l;
        Long l2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((pathLogInfo = this.path) == (pathLogInfo2 = (folderLogInfo = (FolderLogInfo) obj).path) || pathLogInfo.equals(pathLogInfo2)) && (((str = this.displayName) == (str2 = folderLogInfo.displayName) || (str != null && str.equals(str2))) && (((str3 = this.fileId) == (str4 = folderLogInfo.fileId) || (str3 != null && str3.equals(str4))) && ((l = this.fileSize) == (l2 = folderLogInfo.fileSize) || (l != null && l.equals(l2))))))) {
            Long l3 = this.fileCount;
            Long l4 = folderLogInfo.fileCount;
            if (l3 == l4) {
                return true;
            }
            if (l3 != null && l3.equals(l4)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo
    public String getDisplayName() {
        return this.displayName;
    }

    public Long getFileCount() {
        return this.fileCount;
    }

    @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo
    public String getFileId() {
        return this.fileId;
    }

    @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo
    public Long getFileSize() {
        return this.fileSize;
    }

    @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo
    public PathLogInfo getPath() {
        return this.path;
    }

    @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.fileCount});
    }

    @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.teamlog.FileOrFolderLogInfo
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
