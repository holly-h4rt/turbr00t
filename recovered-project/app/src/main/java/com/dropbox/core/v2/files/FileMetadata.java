package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.util.LangUtil;
import com.dropbox.core.v2.fileproperties.PropertyGroup;
import com.dropbox.core.v2.files.ExportInfo;
import com.dropbox.core.v2.files.FileLockMetadata;
import com.dropbox.core.v2.files.FileSharingInfo;
import com.dropbox.core.v2.files.MediaInfo;
import com.dropbox.core.v2.files.Metadata;
import com.dropbox.core.v2.files.SymlinkInfo;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FileMetadata extends Metadata {
    protected final Date clientModified;
    protected final String contentHash;
    protected final ExportInfo exportInfo;
    protected final FileLockMetadata fileLockInfo;
    protected final Boolean hasExplicitSharedMembers;
    protected final String id;
    protected final boolean isDownloadable;
    protected final MediaInfo mediaInfo;
    protected final List<PropertyGroup> propertyGroups;
    protected final String rev;
    protected final Date serverModified;
    protected final FileSharingInfo sharingInfo;
    protected final long size;
    protected final SymlinkInfo symlinkInfo;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends Metadata.Builder {
        protected final Date clientModified;
        protected String contentHash;
        protected ExportInfo exportInfo;
        protected FileLockMetadata fileLockInfo;
        protected Boolean hasExplicitSharedMembers;
        protected final String id;
        protected boolean isDownloadable;
        protected MediaInfo mediaInfo;
        protected List<PropertyGroup> propertyGroups;
        protected final String rev;
        protected final Date serverModified;
        protected FileSharingInfo sharingInfo;
        protected final long size;
        protected SymlinkInfo symlinkInfo;

        public Builder(String str, String str2, Date date, Date date2, String str3, long j) {
            super(str);
            if (str2 == null) {
                jk.m6316("Required value for 'id' is null");
                throw null;
            }
            if (str2.length() < 1) {
                jk.m6316("String 'id' is shorter than 1");
                throw null;
            }
            this.id = str2;
            if (date == null) {
                jk.m6316("Required value for 'clientModified' is null");
                throw null;
            }
            this.clientModified = LangUtil.truncateMillis(date);
            if (date2 == null) {
                jk.m6316("Required value for 'serverModified' is null");
                throw null;
            }
            this.serverModified = LangUtil.truncateMillis(date2);
            if (str3 == null) {
                jk.m6316("Required value for 'rev' is null");
                throw null;
            }
            if (str3.length() < 9) {
                jk.m6316("String 'rev' is shorter than 9");
                throw null;
            }
            if (!Pattern.matches("[0-9a-f]+", str3)) {
                jk.m6316("String 'rev' does not match pattern");
                throw null;
            }
            this.rev = str3;
            this.size = j;
            this.mediaInfo = null;
            this.symlinkInfo = null;
            this.sharingInfo = null;
            this.isDownloadable = true;
            this.exportInfo = null;
            this.propertyGroups = null;
            this.hasExplicitSharedMembers = null;
            this.contentHash = null;
            this.fileLockInfo = null;
        }

        @Override // com.dropbox.core.v2.files.Metadata.Builder
        public FileMetadata build() {
            return new FileMetadata(this.name, this.id, this.clientModified, this.serverModified, this.rev, this.size, this.pathLower, this.pathDisplay, this.parentSharedFolderId, this.previewUrl, this.mediaInfo, this.symlinkInfo, this.sharingInfo, this.isDownloadable, this.exportInfo, this.propertyGroups, this.hasExplicitSharedMembers, this.contentHash, this.fileLockInfo);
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

        public Builder withExportInfo(ExportInfo exportInfo) {
            this.exportInfo = exportInfo;
            return this;
        }

        public Builder withFileLockInfo(FileLockMetadata fileLockMetadata) {
            this.fileLockInfo = fileLockMetadata;
            return this;
        }

        public Builder withHasExplicitSharedMembers(Boolean bool) {
            this.hasExplicitSharedMembers = bool;
            return this;
        }

        public Builder withIsDownloadable(Boolean bool) {
            this.isDownloadable = bool != null ? bool.booleanValue() : true;
            return this;
        }

        public Builder withMediaInfo(MediaInfo mediaInfo) {
            this.mediaInfo = mediaInfo;
            return this;
        }

        @Override // com.dropbox.core.v2.files.Metadata.Builder
        public Builder withParentSharedFolderId(String str) {
            super.withParentSharedFolderId(str);
            return this;
        }

        @Override // com.dropbox.core.v2.files.Metadata.Builder
        public Builder withPathDisplay(String str) {
            super.withPathDisplay(str);
            return this;
        }

        @Override // com.dropbox.core.v2.files.Metadata.Builder
        public Builder withPathLower(String str) {
            super.withPathLower(str);
            return this;
        }

        @Override // com.dropbox.core.v2.files.Metadata.Builder
        public Builder withPreviewUrl(String str) {
            super.withPreviewUrl(str);
            return this;
        }

        public Builder withPropertyGroups(List<PropertyGroup> list) {
            if (list != null) {
                Iterator<PropertyGroup> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'propertyGroups' is null");
                        return null;
                    }
                }
            }
            this.propertyGroups = list;
            return this;
        }

        public Builder withSharingInfo(FileSharingInfo fileSharingInfo) {
            this.sharingInfo = fileSharingInfo;
            return this;
        }

        public Builder withSymlinkInfo(SymlinkInfo symlinkInfo) {
            this.symlinkInfo = symlinkInfo;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<FileMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
        
            if ("file".equals(r2) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public FileMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                Boolean bool = Boolean.TRUE;
                Long l = null;
                String str2 = null;
                String str3 = null;
                Date date = null;
                Date date2 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                MediaInfo mediaInfo = null;
                SymlinkInfo symlinkInfo = null;
                FileSharingInfo fileSharingInfo = null;
                ExportInfo exportInfo = null;
                List list = null;
                Boolean bool2 = null;
                String str9 = null;
                FileLockMetadata fileLockMetadata = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("client_modified".equals(mo4081)) {
                        date = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("server_modified".equals(mo4081)) {
                        date2 = StoneSerializers.timestamp().deserialize(f61Var);
                    } else if ("rev".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("size".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else if ("path_lower".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("path_display".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("parent_shared_folder_id".equals(mo4081)) {
                        str7 = (String) zw1.m10448(f61Var);
                    } else if ("preview_url".equals(mo4081)) {
                        str8 = (String) zw1.m10448(f61Var);
                    } else if ("media_info".equals(mo4081)) {
                        mediaInfo = (MediaInfo) StoneSerializers.nullable(MediaInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("symlink_info".equals(mo4081)) {
                        symlinkInfo = (SymlinkInfo) StoneSerializers.nullableStruct(SymlinkInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("sharing_info".equals(mo4081)) {
                        fileSharingInfo = (FileSharingInfo) StoneSerializers.nullableStruct(FileSharingInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("is_downloadable".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("export_info".equals(mo4081)) {
                        exportInfo = (ExportInfo) StoneSerializers.nullableStruct(ExportInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("property_groups".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(PropertyGroup.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("has_explicit_shared_members".equals(mo4081)) {
                        bool2 = (Boolean) zw1.m10456(f61Var);
                    } else if ("content_hash".equals(mo4081)) {
                        str9 = (String) zw1.m10448(f61Var);
                    } else if ("file_lock_info".equals(mo4081)) {
                        fileLockMetadata = (FileLockMetadata) StoneSerializers.nullableStruct(FileLockMetadata.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"id\" missing.";
                } else if (date == null) {
                    m5288 = "Required field \"client_modified\" missing.";
                } else if (date2 == null) {
                    m5288 = "Required field \"server_modified\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"rev\" missing.";
                } else {
                    if (l != null) {
                        FileMetadata fileMetadata = new FileMetadata(str2, str3, date, date2, str4, l.longValue(), str5, str6, str7, str8, mediaInfo, symlinkInfo, fileSharingInfo, bool.booleanValue(), exportInfo, list, bool2, str9, fileLockMetadata);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(fileMetadata, fileMetadata.toStringMultiline());
                        return fileMetadata;
                    }
                    m5288 = "Required field \"size\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FileMetadata fileMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("file", w51Var);
            w51Var.mo5803("name");
            zw1.m10459(StoneSerializers.string(), fileMetadata.name, w51Var, "id").serialize((StoneSerializer) fileMetadata.id, w51Var);
            w51Var.mo5803("client_modified");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) fileMetadata.clientModified, w51Var);
            w51Var.mo5803("server_modified");
            StoneSerializers.timestamp().serialize((StoneSerializer<Date>) fileMetadata.serverModified, w51Var);
            w51Var.mo5803("rev");
            StoneSerializers.string().serialize((StoneSerializer<String>) fileMetadata.rev, w51Var);
            w51Var.mo5803("size");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(fileMetadata.size), w51Var);
            if (fileMetadata.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) fileMetadata.pathLower, w51Var);
            }
            if (fileMetadata.pathDisplay != null) {
                zw1.m10447("path_display", w51Var).serialize((StoneSerializer) fileMetadata.pathDisplay, w51Var);
            }
            if (fileMetadata.parentSharedFolderId != null) {
                zw1.m10447("parent_shared_folder_id", w51Var).serialize((StoneSerializer) fileMetadata.parentSharedFolderId, w51Var);
            }
            if (fileMetadata.previewUrl != null) {
                zw1.m10447("preview_url", w51Var).serialize((StoneSerializer) fileMetadata.previewUrl, w51Var);
            }
            if (fileMetadata.mediaInfo != null) {
                w51Var.mo5803("media_info");
                StoneSerializers.nullable(MediaInfo.Serializer.INSTANCE).serialize((StoneSerializer) fileMetadata.mediaInfo, w51Var);
            }
            if (fileMetadata.symlinkInfo != null) {
                w51Var.mo5803("symlink_info");
                StoneSerializers.nullableStruct(SymlinkInfo.Serializer.INSTANCE).serialize((StructSerializer) fileMetadata.symlinkInfo, w51Var);
            }
            if (fileMetadata.sharingInfo != null) {
                w51Var.mo5803("sharing_info");
                StoneSerializers.nullableStruct(FileSharingInfo.Serializer.INSTANCE).serialize((StructSerializer) fileMetadata.sharingInfo, w51Var);
            }
            w51Var.mo5803("is_downloadable");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) Boolean.valueOf(fileMetadata.isDownloadable), w51Var);
            if (fileMetadata.exportInfo != null) {
                w51Var.mo5803("export_info");
                StoneSerializers.nullableStruct(ExportInfo.Serializer.INSTANCE).serialize((StructSerializer) fileMetadata.exportInfo, w51Var);
            }
            if (fileMetadata.propertyGroups != null) {
                w51Var.mo5803("property_groups");
                StoneSerializers.nullable(StoneSerializers.list(PropertyGroup.Serializer.INSTANCE)).serialize((StoneSerializer) fileMetadata.propertyGroups, w51Var);
            }
            if (fileMetadata.hasExplicitSharedMembers != null) {
                zw1.m10453("has_explicit_shared_members", w51Var).serialize((StoneSerializer) fileMetadata.hasExplicitSharedMembers, w51Var);
            }
            if (fileMetadata.contentHash != null) {
                zw1.m10447("content_hash", w51Var).serialize((StoneSerializer) fileMetadata.contentHash, w51Var);
            }
            if (fileMetadata.fileLockInfo != null) {
                w51Var.mo5803("file_lock_info");
                StoneSerializers.nullableStruct(FileLockMetadata.Serializer.INSTANCE).serialize((StructSerializer) fileMetadata.fileLockInfo, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FileMetadata(String str, String str2, Date date, Date date2, String str3, long j) {
        this(str, str2, date, date2, str3, j, null, null, null, null, null, null, null, true, null, null, null, null, null);
    }

    public FileMetadata(String str, String str2, Date date, Date date2, String str3, long j, String str4, String str5, String str6, String str7, MediaInfo mediaInfo, SymlinkInfo symlinkInfo, FileSharingInfo fileSharingInfo, boolean z, ExportInfo exportInfo, List<PropertyGroup> list, Boolean bool, String str8, FileLockMetadata fileLockMetadata) {
        super(str, str4, str5, str6, str7);
        if (str2 == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (str2.length() < 1) {
            jk.m6316("String 'id' is shorter than 1");
            throw null;
        }
        this.id = str2;
        if (date == null) {
            jk.m6316("Required value for 'clientModified' is null");
            throw null;
        }
        this.clientModified = LangUtil.truncateMillis(date);
        if (date2 == null) {
            jk.m6316("Required value for 'serverModified' is null");
            throw null;
        }
        this.serverModified = LangUtil.truncateMillis(date2);
        if (str3 == null) {
            jk.m6316("Required value for 'rev' is null");
            throw null;
        }
        if (str3.length() < 9) {
            jk.m6316("String 'rev' is shorter than 9");
            throw null;
        }
        if (!Pattern.matches("[0-9a-f]+", str3)) {
            jk.m6316("String 'rev' does not match pattern");
            throw null;
        }
        this.rev = str3;
        this.size = j;
        this.mediaInfo = mediaInfo;
        this.symlinkInfo = symlinkInfo;
        this.sharingInfo = fileSharingInfo;
        this.isDownloadable = z;
        this.exportInfo = exportInfo;
        if (list != null) {
            Iterator<PropertyGroup> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'propertyGroups' is null");
                    throw null;
                }
            }
        }
        this.propertyGroups = list;
        this.hasExplicitSharedMembers = bool;
        if (str8 != null) {
            if (str8.length() < 64) {
                jk.m6316("String 'contentHash' is shorter than 64");
                throw null;
            }
            if (str8.length() > 64) {
                jk.m6316("String 'contentHash' is longer than 64");
                throw null;
            }
        }
        this.contentHash = str8;
        this.fileLockInfo = fileLockMetadata;
    }

    public static Builder newBuilder(String str, String str2, Date date, Date date2, String str3, long j) {
        return new Builder(str, str2, date, date2, str3, j);
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public boolean equals(Object obj) {
        FileMetadata fileMetadata;
        String str;
        String str2;
        String str3;
        String str4;
        Date date;
        Date date2;
        Date date3;
        Date date4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        MediaInfo mediaInfo;
        MediaInfo mediaInfo2;
        SymlinkInfo symlinkInfo;
        SymlinkInfo symlinkInfo2;
        FileSharingInfo fileSharingInfo;
        FileSharingInfo fileSharingInfo2;
        ExportInfo exportInfo;
        ExportInfo exportInfo2;
        List<PropertyGroup> list;
        List<PropertyGroup> list2;
        Boolean bool;
        Boolean bool2;
        String str15;
        String str16;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.name) == (str2 = (fileMetadata = (FileMetadata) obj).name) || str.equals(str2)) && (((str3 = this.id) == (str4 = fileMetadata.id) || str3.equals(str4)) && (((date = this.clientModified) == (date2 = fileMetadata.clientModified) || date.equals(date2)) && (((date3 = this.serverModified) == (date4 = fileMetadata.serverModified) || date3.equals(date4)) && (((str5 = this.rev) == (str6 = fileMetadata.rev) || str5.equals(str6)) && this.size == fileMetadata.size && (((str7 = this.pathLower) == (str8 = fileMetadata.pathLower) || (str7 != null && str7.equals(str8))) && (((str9 = this.pathDisplay) == (str10 = fileMetadata.pathDisplay) || (str9 != null && str9.equals(str10))) && (((str11 = this.parentSharedFolderId) == (str12 = fileMetadata.parentSharedFolderId) || (str11 != null && str11.equals(str12))) && (((str13 = this.previewUrl) == (str14 = fileMetadata.previewUrl) || (str13 != null && str13.equals(str14))) && (((mediaInfo = this.mediaInfo) == (mediaInfo2 = fileMetadata.mediaInfo) || (mediaInfo != null && mediaInfo.equals(mediaInfo2))) && (((symlinkInfo = this.symlinkInfo) == (symlinkInfo2 = fileMetadata.symlinkInfo) || (symlinkInfo != null && symlinkInfo.equals(symlinkInfo2))) && (((fileSharingInfo = this.sharingInfo) == (fileSharingInfo2 = fileMetadata.sharingInfo) || (fileSharingInfo != null && fileSharingInfo.equals(fileSharingInfo2))) && this.isDownloadable == fileMetadata.isDownloadable && (((exportInfo = this.exportInfo) == (exportInfo2 = fileMetadata.exportInfo) || (exportInfo != null && exportInfo.equals(exportInfo2))) && (((list = this.propertyGroups) == (list2 = fileMetadata.propertyGroups) || (list != null && list.equals(list2))) && (((bool = this.hasExplicitSharedMembers) == (bool2 = fileMetadata.hasExplicitSharedMembers) || (bool != null && bool.equals(bool2))) && ((str15 = this.contentHash) == (str16 = fileMetadata.contentHash) || (str15 != null && str15.equals(str16))))))))))))))))))) {
            FileLockMetadata fileLockMetadata = this.fileLockInfo;
            FileLockMetadata fileLockMetadata2 = fileMetadata.fileLockInfo;
            if (fileLockMetadata == fileLockMetadata2) {
                return true;
            }
            if (fileLockMetadata != null && fileLockMetadata.equals(fileLockMetadata2)) {
                return true;
            }
        }
        return false;
    }

    public Date getClientModified() {
        return this.clientModified;
    }

    public String getContentHash() {
        return this.contentHash;
    }

    public ExportInfo getExportInfo() {
        return this.exportInfo;
    }

    public FileLockMetadata getFileLockInfo() {
        return this.fileLockInfo;
    }

    public Boolean getHasExplicitSharedMembers() {
        return this.hasExplicitSharedMembers;
    }

    public String getId() {
        return this.id;
    }

    public boolean getIsDownloadable() {
        return this.isDownloadable;
    }

    public MediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public String getName() {
        return this.name;
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public String getParentSharedFolderId() {
        return this.parentSharedFolderId;
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public String getPathDisplay() {
        return this.pathDisplay;
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public String getPathLower() {
        return this.pathLower;
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public List<PropertyGroup> getPropertyGroups() {
        return this.propertyGroups;
    }

    public String getRev() {
        return this.rev;
    }

    public Date getServerModified() {
        return this.serverModified;
    }

    public FileSharingInfo getSharingInfo() {
        return this.sharingInfo;
    }

    public long getSize() {
        return this.size;
    }

    public SymlinkInfo getSymlinkInfo() {
        return this.symlinkInfo;
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.id, this.clientModified, this.serverModified, this.rev, Long.valueOf(this.size), this.mediaInfo, this.symlinkInfo, this.sharingInfo, Boolean.valueOf(this.isDownloadable), this.exportInfo, this.propertyGroups, this.hasExplicitSharedMembers, this.contentHash, this.fileLockInfo});
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
