package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.Metadata;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class DeletedMetadata extends Metadata {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends Metadata.Builder {
        public Builder(String str) {
            super(str);
        }

        @Override // com.dropbox.core.v2.files.Metadata.Builder
        public DeletedMetadata build() {
            return new DeletedMetadata(this.name, this.pathLower, this.pathDisplay, this.parentSharedFolderId, this.previewUrl);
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
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<DeletedMetadata> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x0010, code lost:
        
            if ("deleted".equals(r0) != false) goto L6;
         */
        @Override // com.dropbox.core.stone.StructSerializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public DeletedMetadata deserialize(f61 f61Var, boolean z) {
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
                    DeletedMetadata deletedMetadata = new DeletedMetadata(str2, str3, str4, str5, str6);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(deletedMetadata, deletedMetadata.toStringMultiline());
                    return deletedMetadata;
                }
                m5288 = "Required field \"name\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DeletedMetadata deletedMetadata, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            writeTag("deleted", w51Var);
            w51Var.mo5803("name");
            StoneSerializers.string().serialize((StoneSerializer<String>) deletedMetadata.name, w51Var);
            if (deletedMetadata.pathLower != null) {
                zw1.m10447("path_lower", w51Var).serialize((StoneSerializer) deletedMetadata.pathLower, w51Var);
            }
            if (deletedMetadata.pathDisplay != null) {
                zw1.m10447("path_display", w51Var).serialize((StoneSerializer) deletedMetadata.pathDisplay, w51Var);
            }
            if (deletedMetadata.parentSharedFolderId != null) {
                zw1.m10447("parent_shared_folder_id", w51Var).serialize((StoneSerializer) deletedMetadata.parentSharedFolderId, w51Var);
            }
            if (deletedMetadata.previewUrl != null) {
                zw1.m10447("preview_url", w51Var).serialize((StoneSerializer) deletedMetadata.previewUrl, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DeletedMetadata(String str) {
        this(str, null, null, null, null);
    }

    public DeletedMetadata(String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3, str4, str5);
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.dropbox.core.v2.files.Metadata
    public boolean equals(Object obj) {
        DeletedMetadata deletedMetadata;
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
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.name) == (str2 = (deletedMetadata = (DeletedMetadata) obj).name) || str.equals(str2)) && (((str3 = this.pathLower) == (str4 = deletedMetadata.pathLower) || (str3 != null && str3.equals(str4))) && (((str5 = this.pathDisplay) == (str6 = deletedMetadata.pathDisplay) || (str5 != null && str5.equals(str6))) && ((str7 = this.parentSharedFolderId) == (str8 = deletedMetadata.parentSharedFolderId) || (str7 != null && str7.equals(str8))))))) {
            String str9 = this.previewUrl;
            String str10 = deletedMetadata.previewUrl;
            if (str9 == str10) {
                return true;
            }
            if (str9 != null && str9.equals(str10)) {
                return true;
            }
        }
        return false;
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

    @Override // com.dropbox.core.v2.files.Metadata
    public int hashCode() {
        return getClass().toString().hashCode();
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
