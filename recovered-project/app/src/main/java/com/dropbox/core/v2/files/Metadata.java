package com.dropbox.core.v2.files;

import acr.browser.lightning.view.BookmarksWriter;
import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.DeletedMetadata;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.FolderMetadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class Metadata {
    protected final String name;
    protected final String parentSharedFolderId;
    protected final String pathDisplay;
    protected final String pathLower;
    protected final String previewUrl;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected final String name;
        protected String parentSharedFolderId;
        protected String pathDisplay;
        protected String pathLower;
        protected String previewUrl;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'name' is null");
                throw null;
            }
            this.name = str;
            this.pathLower = null;
            this.pathDisplay = null;
            this.parentSharedFolderId = null;
            this.previewUrl = null;
        }

        public Metadata build() {
            return new Metadata(this.name, this.pathLower, this.pathDisplay, this.parentSharedFolderId, this.previewUrl);
        }

        public Builder withParentSharedFolderId(String str) {
            if (str == null || Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
                this.parentSharedFolderId = str;
                return this;
            }
            jk.m6316("String 'parentSharedFolderId' does not match pattern");
            return null;
        }

        public Builder withPathDisplay(String str) {
            this.pathDisplay = str;
            return this;
        }

        public Builder withPathLower(String str) {
            this.pathLower = str;
            return this;
        }

        public Builder withPreviewUrl(String str) {
            this.previewUrl = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<Metadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("".equals(r1) != false) goto L6;
         */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00cb  */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Metadata deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            Metadata deserialize;
            Metadata metadata = null;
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
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("path_lower".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("path_display".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("parent_shared_folder_id".equals(mo4081)) {
                        str5 = (String) zw1.m10448(f61Var);
                    } else if ("preview_url".equals(mo4081)) {
                        str6 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    metadata = new Metadata(str2, str3, str4, str5, str6);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(metadata, metadata.toStringMultiline());
                } else {
                    m5288 = "Required field \"name\" missing.";
                    hb1.m5791(m5288, f61Var);
                }
            } else {
                if ("".equals(str)) {
                    deserialize = INSTANCE.deserialize(f61Var, true);
                } else if ("file".equals(str)) {
                    deserialize = FileMetadata.Serializer.INSTANCE.deserialize(f61Var, true);
                } else if (BookmarksWriter.FOLDER.equals(str)) {
                    deserialize = FolderMetadata.Serializer.INSTANCE.deserialize(f61Var, true);
                } else if ("deleted".equals(str)) {
                    deserialize = DeletedMetadata.Serializer.INSTANCE.deserialize(f61Var, true);
                } else {
                    m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
                    hb1.m5791(m5288, f61Var);
                }
                metadata = deserialize;
                if (!z) {
                }
                StoneDeserializerLogger.log(metadata, metadata.toStringMultiline());
            }
            return metadata;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(Metadata metadata, w51 w51Var, boolean z) {
            if (metadata instanceof FileMetadata) {
                FileMetadata.Serializer.INSTANCE.serialize((FileMetadata) metadata, w51Var, z);
                return;
            }
            if (metadata instanceof FolderMetadata) {
                FolderMetadata.Serializer.INSTANCE.serialize((FolderMetadata) metadata, w51Var, z);
                return;
            }
            if (metadata instanceof DeletedMetadata) {
                DeletedMetadata.Serializer.INSTANCE.serialize((DeletedMetadata) metadata, w51Var, z);
                return;
            }
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("name");
            StoneSerializers.string().serialize((StoneSerializer<String>) metadata.name, w51Var);
            if (metadata.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) metadata.pathLower, w51Var);
            }
            if (metadata.pathDisplay != null) {
                zw1.m10447("path_display", w51Var).serialize((StoneSerializer) metadata.pathDisplay, w51Var);
            }
            if (metadata.parentSharedFolderId != null) {
                zw1.m10447("parent_shared_folder_id", w51Var).serialize((StoneSerializer) metadata.parentSharedFolderId, w51Var);
            }
            if (metadata.previewUrl != null) {
                zw1.m10447("preview_url", w51Var).serialize((StoneSerializer) metadata.previewUrl, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public Metadata(String str) {
        this(str, null, null, null, null);
    }

    public Metadata(String str, String str2, String str3, String str4, String str5) {
        if (str == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str;
        this.pathLower = str2;
        this.pathDisplay = str3;
        if (str4 != null && !Pattern.matches("[-_0-9a-zA-Z:]+", str4)) {
            jk.m6316("String 'parentSharedFolderId' does not match pattern");
            throw null;
        }
        this.parentSharedFolderId = str4;
        this.previewUrl = str5;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        Metadata metadata;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.name) == (str2 = (metadata = (Metadata) obj).name) || str.equals(str2)) && (((str3 = this.pathLower) == (str4 = metadata.pathLower) || (str3 != null && str3.equals(str4))) && (((str5 = this.pathDisplay) == (str6 = metadata.pathDisplay) || (str5 != null && str5.equals(str6))) && ((str7 = this.parentSharedFolderId) == (str8 = metadata.parentSharedFolderId) || (str7 != null && str7.equals(str8))))))) {
            String str9 = this.previewUrl;
            String str10 = metadata.previewUrl;
            if (str9 == str10) {
                return true;
            }
            if (str9 != null && str9.equals(str10)) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return this.name;
    }

    public String getParentSharedFolderId() {
        return this.parentSharedFolderId;
    }

    public String getPathDisplay() {
        return this.pathDisplay;
    }

    public String getPathLower() {
        return this.pathLower;
    }

    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.pathLower, this.pathDisplay, this.parentSharedFolderId, this.previewUrl});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
