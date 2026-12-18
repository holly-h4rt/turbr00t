package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.ImportFormat;
import com.dropbox.core.v2.paper.PaperDocUpdatePolicy;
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
public class PaperDocUpdateArgs extends RefPaperDoc {
    protected final PaperDocUpdatePolicy docUpdatePolicy;
    protected final ImportFormat importFormat;
    protected final long revision;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperDocUpdateArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocUpdateArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Long l = null;
                String str2 = null;
                PaperDocUpdatePolicy paperDocUpdatePolicy = null;
                ImportFormat importFormat = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("doc_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("doc_update_policy".equals(mo4081)) {
                        paperDocUpdatePolicy = PaperDocUpdatePolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("revision".equals(mo4081)) {
                        l = StoneSerializers.int64().deserialize(f61Var);
                    } else if ("import_format".equals(mo4081)) {
                        importFormat = ImportFormat.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"doc_id\" missing.";
                } else if (paperDocUpdatePolicy == null) {
                    m5288 = "Required field \"doc_update_policy\" missing.";
                } else if (l == null) {
                    m5288 = "Required field \"revision\" missing.";
                } else {
                    if (importFormat != null) {
                        PaperDocUpdateArgs paperDocUpdateArgs = new PaperDocUpdateArgs(str2, paperDocUpdatePolicy, l.longValue(), importFormat);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperDocUpdateArgs, paperDocUpdateArgs.toStringMultiline());
                        return paperDocUpdateArgs;
                    }
                    m5288 = "Required field \"import_format\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocUpdateArgs paperDocUpdateArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("doc_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperDocUpdateArgs.docId, w51Var);
            w51Var.mo5803("doc_update_policy");
            PaperDocUpdatePolicy.Serializer.INSTANCE.serialize(paperDocUpdateArgs.docUpdatePolicy, w51Var);
            w51Var.mo5803("revision");
            StoneSerializers.int64().serialize((StoneSerializer<Long>) Long.valueOf(paperDocUpdateArgs.revision), w51Var);
            w51Var.mo5803("import_format");
            ImportFormat.Serializer.INSTANCE.serialize(paperDocUpdateArgs.importFormat, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocUpdateArgs(String str, PaperDocUpdatePolicy paperDocUpdatePolicy, long j, ImportFormat importFormat) {
        super(str);
        if (paperDocUpdatePolicy == null) {
            jk.m6316("Required value for 'docUpdatePolicy' is null");
            throw null;
        }
        this.docUpdatePolicy = paperDocUpdatePolicy;
        this.revision = j;
        if (importFormat != null) {
            this.importFormat = importFormat;
        } else {
            jk.m6316("Required value for 'importFormat' is null");
            throw null;
        }
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public boolean equals(Object obj) {
        PaperDocUpdateArgs paperDocUpdateArgs;
        String str;
        String str2;
        PaperDocUpdatePolicy paperDocUpdatePolicy;
        PaperDocUpdatePolicy paperDocUpdatePolicy2;
        ImportFormat importFormat;
        ImportFormat importFormat2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.docId) == (str2 = (paperDocUpdateArgs = (PaperDocUpdateArgs) obj).docId) || str.equals(str2)) && (((paperDocUpdatePolicy = this.docUpdatePolicy) == (paperDocUpdatePolicy2 = paperDocUpdateArgs.docUpdatePolicy) || paperDocUpdatePolicy.equals(paperDocUpdatePolicy2)) && this.revision == paperDocUpdateArgs.revision && ((importFormat = this.importFormat) == (importFormat2 = paperDocUpdateArgs.importFormat) || importFormat.equals(importFormat2)));
        }
        return true;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public String getDocId() {
        return this.docId;
    }

    public PaperDocUpdatePolicy getDocUpdatePolicy() {
        return this.docUpdatePolicy;
    }

    public ImportFormat getImportFormat() {
        return this.importFormat;
    }

    public long getRevision() {
        return this.revision;
    }

    @Override // com.dropbox.core.v2.paper.RefPaperDoc
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.docUpdatePolicy, Long.valueOf(this.revision), this.importFormat});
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
