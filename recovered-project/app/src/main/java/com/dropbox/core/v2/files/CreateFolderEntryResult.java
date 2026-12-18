package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class CreateFolderEntryResult {
    protected final FolderMetadata metadata;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<CreateFolderEntryResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public CreateFolderEntryResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            CreateFolderEntryResult createFolderEntryResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                FolderMetadata folderMetadata = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("metadata", f61Var)) {
                        folderMetadata = FolderMetadata.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (folderMetadata != null) {
                    createFolderEntryResult = new CreateFolderEntryResult(folderMetadata);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(createFolderEntryResult, createFolderEntryResult.toStringMultiline());
                    return createFolderEntryResult;
                }
                m5288 = "Required field \"metadata\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return createFolderEntryResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(CreateFolderEntryResult createFolderEntryResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("metadata");
            FolderMetadata.Serializer.INSTANCE.serialize((FolderMetadata.Serializer) createFolderEntryResult.metadata, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public CreateFolderEntryResult(FolderMetadata folderMetadata) {
        if (folderMetadata != null) {
            this.metadata = folderMetadata;
        } else {
            jk.m6316("Required value for 'metadata' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        FolderMetadata folderMetadata;
        FolderMetadata folderMetadata2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((folderMetadata = this.metadata) == (folderMetadata2 = ((CreateFolderEntryResult) obj).metadata) || folderMetadata.equals(folderMetadata2));
        }
        return true;
    }

    public FolderMetadata getMetadata() {
        return this.metadata;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.metadata});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
