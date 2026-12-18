package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.PathLogInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class FileOrFolderLogInfo {
    protected final String displayName;
    protected final String fileId;
    protected final Long fileSize;
    protected final PathLogInfo path;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Builder {
        protected String displayName;
        protected String fileId;
        protected Long fileSize;
        protected final PathLogInfo path;

        public Builder(PathLogInfo pathLogInfo) {
            if (pathLogInfo == null) {
                jk.m6316("Required value for 'path' is null");
                throw null;
            }
            this.path = pathLogInfo;
            this.displayName = null;
            this.fileId = null;
            this.fileSize = null;
        }

        public FileOrFolderLogInfo build() {
            return new FileOrFolderLogInfo(this.path, this.displayName, this.fileId, this.fileSize);
        }

        public Builder withDisplayName(String str) {
            this.displayName = str;
            return this;
        }

        public Builder withFileId(String str) {
            this.fileId = str;
            return this;
        }

        public Builder withFileSize(Long l) {
            this.fileSize = l;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<FileOrFolderLogInfo> {
        public static final Serializer INSTANCE = new Serializer();

        private Serializer() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public FileOrFolderLogInfo deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            FileOrFolderLogInfo fileOrFolderLogInfo = null;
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
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (pathLogInfo != null) {
                    fileOrFolderLogInfo = new FileOrFolderLogInfo(pathLogInfo, str2, str3, l);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(fileOrFolderLogInfo, fileOrFolderLogInfo.toStringMultiline());
                    return fileOrFolderLogInfo;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return fileOrFolderLogInfo;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileOrFolderLogInfo fileOrFolderLogInfo, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            PathLogInfo.Serializer.INSTANCE.serialize((PathLogInfo.Serializer) fileOrFolderLogInfo.path, w51Var);
            if (fileOrFolderLogInfo.displayName != null) {
                zw1.m10447("display_name", w51Var).serialize((StoneSerializer) fileOrFolderLogInfo.displayName, w51Var);
            }
            if (fileOrFolderLogInfo.fileId != null) {
                zw1.m10447("file_id", w51Var).serialize((StoneSerializer) fileOrFolderLogInfo.fileId, w51Var);
            }
            if (fileOrFolderLogInfo.fileSize != null) {
                w51Var.mo5803("file_size");
                StoneSerializers.nullable(StoneSerializers.uInt64()).serialize((StoneSerializer) fileOrFolderLogInfo.fileSize, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileOrFolderLogInfo(PathLogInfo pathLogInfo) {
        this(pathLogInfo, null, null, null);
    }

    public FileOrFolderLogInfo(PathLogInfo pathLogInfo, String str, String str2, Long l) {
        if (pathLogInfo == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        this.path = pathLogInfo;
        this.displayName = str;
        this.fileId = str2;
        this.fileSize = l;
    }

    public static Builder newBuilder(PathLogInfo pathLogInfo) {
        return new Builder(pathLogInfo);
    }

    public boolean equals(Object obj) {
        FileOrFolderLogInfo fileOrFolderLogInfo;
        PathLogInfo pathLogInfo;
        PathLogInfo pathLogInfo2;
        String str;
        String str2;
        String str3;
        String str4;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((pathLogInfo = this.path) == (pathLogInfo2 = (fileOrFolderLogInfo = (FileOrFolderLogInfo) obj).path) || pathLogInfo.equals(pathLogInfo2)) && (((str = this.displayName) == (str2 = fileOrFolderLogInfo.displayName) || (str != null && str.equals(str2))) && ((str3 = this.fileId) == (str4 = fileOrFolderLogInfo.fileId) || (str3 != null && str3.equals(str4)))))) {
            Long l = this.fileSize;
            Long l2 = fileOrFolderLogInfo.fileSize;
            if (l == l2) {
                return true;
            }
            if (l != null && l.equals(l2)) {
                return true;
            }
        }
        return false;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getFileId() {
        return this.fileId;
    }

    public Long getFileSize() {
        return this.fileSize;
    }

    public PathLogInfo getPath() {
        return this.path;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.displayName, this.fileId, this.fileSize});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
