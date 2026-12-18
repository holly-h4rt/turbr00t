package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.ExportMetadata;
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
public class ExportResult {
    protected final ExportMetadata exportMetadata;
    protected final FileMetadata fileMetadata;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<ExportResult> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public ExportResult deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            ExportResult exportResult = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ExportMetadata exportMetadata = null;
                FileMetadata fileMetadata = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("export_metadata".equals(mo4081)) {
                        exportMetadata = ExportMetadata.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("file_metadata".equals(mo4081)) {
                        fileMetadata = FileMetadata.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (exportMetadata == null) {
                    m5288 = "Required field \"export_metadata\" missing.";
                } else {
                    if (fileMetadata != null) {
                        exportResult = new ExportResult(exportMetadata, fileMetadata);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(exportResult, exportResult.toStringMultiline());
                        return exportResult;
                    }
                    m5288 = "Required field \"file_metadata\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return exportResult;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(ExportResult exportResult, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("export_metadata");
            ExportMetadata.Serializer.INSTANCE.serialize((ExportMetadata.Serializer) exportResult.exportMetadata, w51Var);
            w51Var.mo5803("file_metadata");
            FileMetadata.Serializer.INSTANCE.serialize((FileMetadata.Serializer) exportResult.fileMetadata, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public ExportResult(ExportMetadata exportMetadata, FileMetadata fileMetadata) {
        if (exportMetadata == null) {
            jk.m6316("Required value for 'exportMetadata' is null");
            throw null;
        }
        this.exportMetadata = exportMetadata;
        if (fileMetadata != null) {
            this.fileMetadata = fileMetadata;
        } else {
            jk.m6316("Required value for 'fileMetadata' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        ExportResult exportResult;
        ExportMetadata exportMetadata;
        ExportMetadata exportMetadata2;
        FileMetadata fileMetadata;
        FileMetadata fileMetadata2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((exportMetadata = this.exportMetadata) == (exportMetadata2 = (exportResult = (ExportResult) obj).exportMetadata) || exportMetadata.equals(exportMetadata2)) && ((fileMetadata = this.fileMetadata) == (fileMetadata2 = exportResult.fileMetadata) || fileMetadata.equals(fileMetadata2));
        }
        return true;
    }

    public ExportMetadata getExportMetadata() {
        return this.exportMetadata;
    }

    public FileMetadata getFileMetadata() {
        return this.fileMetadata;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.exportMetadata, this.fileMetadata});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
