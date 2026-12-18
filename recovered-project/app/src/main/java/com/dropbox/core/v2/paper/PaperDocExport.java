package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.ExportFormat;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperDocExport extends RefPaperDoc {
    protected final ExportFormat exportFormat;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperDocExport> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocExport deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDocExport paperDocExport = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                ExportFormat exportFormat = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("doc_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("export_format".equals(mo4081)) {
                        exportFormat = ExportFormat.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"doc_id\" missing.";
                } else {
                    if (exportFormat != null) {
                        paperDocExport = new PaperDocExport(str2, exportFormat);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperDocExport, paperDocExport.toStringMultiline());
                        return paperDocExport;
                    }
                    m5288 = "Required field \"export_format\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDocExport;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocExport paperDocExport, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("doc_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocExport.docId, w51Var);
            w51Var.mo5803("export_format");
            ExportFormat.Serializer.INSTANCE.serialize(paperDocExport.exportFormat, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocExport(String str, ExportFormat exportFormat) {
        super(str);
        if (exportFormat != null) {
            this.exportFormat = exportFormat;
        } else {
            jk.m6316("Required value for 'exportFormat' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public boolean equals(Object obj) {
        PaperDocExport paperDocExport;
        String str;
        String str2;
        ExportFormat exportFormat;
        ExportFormat exportFormat2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.docId) == (str2 = (paperDocExport = (PaperDocExport) obj).docId) || str.equals(str2)) && ((exportFormat = this.exportFormat) == (exportFormat2 = paperDocExport.exportFormat) || exportFormat.equals(exportFormat2));
        }
        return true;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String getDocId() {
        return this.docId;
    }

    public ExportFormat getExportFormat() {
        return this.exportFormat;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.exportFormat});
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
