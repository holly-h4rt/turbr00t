package com.dropbox.core.v2.files;

import acr.browser.lightning.view.BookmarksWriter;
import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.PropertyGroup;
import com.dropbox.core.v2.files.FolderSharingInfo;
import com.dropbox.core.v2.files.Metadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class FolderMetadata extends Metadata {
    protected final String id;
    protected final List<PropertyGroup> propertyGroups;
    protected final String sharedFolderId;
    protected final FolderSharingInfo sharingInfo;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends Metadata.Builder {
        protected final String id;
        protected List<PropertyGroup> propertyGroups;
        protected String sharedFolderId;
        protected FolderSharingInfo sharingInfo;

        public Builder(String str, String str2) {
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
            this.sharedFolderId = null;
            this.sharingInfo = null;
            this.propertyGroups = null;
        }

        @Override // com.dropbox.core.v2.files.Metadata.Builder
        public FolderMetadata build() {
            return new FolderMetadata(this.name, this.id, this.pathLower, this.pathDisplay, this.parentSharedFolderId, this.previewUrl, this.sharedFolderId, this.sharingInfo, this.propertyGroups);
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

        public Builder withSharedFolderId(String str) {
            if (str == null || Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                this.sharedFolderId = str;
                return this;
            }
            jk.m6316("String 'sharedFolderId' does not match pattern");
            return null;
        }

        public Builder withSharingInfo(FolderSharingInfo folderSharingInfo) {
            this.sharingInfo = folderSharingInfo;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<FolderMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if (acr.browser.lightning.view.BookmarksWriter.FOLDER.equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public FolderMetadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (!z) {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            str = null;
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                FolderSharingInfo folderSharingInfo = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("id".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("path_lower".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("path_display".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("parent_shared_folder_id".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else if ("preview_url".equals(mo4081)) {
                        str7 = (String) zw1.m10448(f61Var);
                    } else if ("shared_folder_id".equals(mo4081)) {
                        str8 = (String) zw1.m10448(f61Var);
                    } else if ("sharing_info".equals(mo4081)) {
                        folderSharingInfo = (FolderSharingInfo) StoneSerializers.nullableStruct(FolderSharingInfo.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("property_groups".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(PropertyGroup.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else {
                    if (str3 != null) {
                        FolderMetadata folderMetadata = new FolderMetadata(str2, str3, str4, str5, str6, str7, str8, folderSharingInfo, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(folderMetadata, folderMetadata.toStringMultiline());
                        return folderMetadata;
                    }
                    m5288 = "Required field \"id\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(FolderMetadata folderMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag(BookmarksWriter.FOLDER, w51Var);
            w51Var.mo5803("name");
            zw1.m10459(StoneSerializers.string(), folderMetadata.name, w51Var, "id").serialize((StoneSerializer) folderMetadata.id, w51Var);
            if (folderMetadata.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) folderMetadata.pathLower, w51Var);
            }
            if (folderMetadata.pathDisplay != null) {
                zw1.m10447("path_display", w51Var).serialize((StoneSerializer) folderMetadata.pathDisplay, w51Var);
            }
            if (folderMetadata.parentSharedFolderId != null) {
                zw1.m10447("parent_shared_folder_id", w51Var).serialize((StoneSerializer) folderMetadata.parentSharedFolderId, w51Var);
            }
            if (folderMetadata.previewUrl != null) {
                zw1.m10447("preview_url", w51Var).serialize((StoneSerializer) folderMetadata.previewUrl, w51Var);
            }
            if (folderMetadata.sharedFolderId != null) {
                zw1.m10447("shared_folder_id", w51Var).serialize((StoneSerializer) folderMetadata.sharedFolderId, w51Var);
            }
            if (folderMetadata.sharingInfo != null) {
                w51Var.mo5803("sharing_info");
                StoneSerializers.nullableStruct(FolderSharingInfo.Serializer.INSTANCE).serialize((StructSerializer) folderMetadata.sharingInfo, w51Var);
            }
            if (folderMetadata.propertyGroups != null) {
                w51Var.mo5803("property_groups");
                StoneSerializers.nullable(StoneSerializers.list(PropertyGroup.Serializer.INSTANCE)).serialize((StoneSerializer) folderMetadata.propertyGroups, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public FolderMetadata(String str, String str2) {
        this(str, str2, null, null, null, null, null, null, null);
    }

    public FolderMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, FolderSharingInfo folderSharingInfo, List<PropertyGroup> list) {
        super(str, str3, str4, str5, str6);
        if (str2 == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (str2.length() < 1) {
            jk.m6316("String 'id' is shorter than 1");
            throw null;
        }
        this.id = str2;
        if (str7 != null && !Pattern.matches("[-_0-9a-zA-Z:]+", str7)) {
            jk.m6316("String 'sharedFolderId' does not match pattern");
            throw null;
        }
        this.sharedFolderId = str7;
        this.sharingInfo = folderSharingInfo;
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
    }

    public static Builder newBuilder(String str, String str2) {
        return new Builder(str, str2);
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public boolean equals(Object obj) {
        FolderMetadata folderMetadata;
        String str;
        String str2;
        String str3;
        String str4;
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
        FolderSharingInfo folderSharingInfo;
        FolderSharingInfo folderSharingInfo2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.name) == (str2 = (folderMetadata = (FolderMetadata) obj).name) || str.equals(str2)) && (((str3 = this.id) == (str4 = folderMetadata.id) || str3.equals(str4)) && (((str5 = this.pathLower) == (str6 = folderMetadata.pathLower) || (str5 != null && str5.equals(str6))) && (((str7 = this.pathDisplay) == (str8 = folderMetadata.pathDisplay) || (str7 != null && str7.equals(str8))) && (((str9 = this.parentSharedFolderId) == (str10 = folderMetadata.parentSharedFolderId) || (str9 != null && str9.equals(str10))) && (((str11 = this.previewUrl) == (str12 = folderMetadata.previewUrl) || (str11 != null && str11.equals(str12))) && (((str13 = this.sharedFolderId) == (str14 = folderMetadata.sharedFolderId) || (str13 != null && str13.equals(str14))) && ((folderSharingInfo = this.sharingInfo) == (folderSharingInfo2 = folderMetadata.sharingInfo) || (folderSharingInfo != null && folderSharingInfo.equals(folderSharingInfo2))))))))))) {
            List<PropertyGroup> list = this.propertyGroups;
            List<PropertyGroup> list2 = folderMetadata.propertyGroups;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public String getId() {
        return this.id;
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

    public String getSharedFolderId() {
        return this.sharedFolderId;
    }

    public FolderSharingInfo getSharingInfo() {
        return this.sharingInfo;
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.id, this.sharedFolderId, this.sharingInfo, this.propertyGroups});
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
