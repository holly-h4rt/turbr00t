package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.ImportFormat;
import com.dropbox.core.v2.files.PaperDocUpdatePolicy;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperUpdateArg {
    protected final PaperDocUpdatePolicy docUpdatePolicy;
    protected final ImportFormat importFormat;
    protected final Long paperRevision;
    protected final String path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperUpdateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperUpdateArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperUpdateArg paperUpdateArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                ImportFormat importFormat = null;
                PaperDocUpdatePolicy paperDocUpdatePolicy = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("import_format".equals(mo4081)) {
                        importFormat = ImportFormat.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("doc_update_policy".equals(mo4081)) {
                        paperDocUpdatePolicy = PaperDocUpdatePolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("paper_revision".equals(mo4081)) {
                        l = (Long) StoneSerializers.nullable(StoneSerializers.int64()).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"path\" missing.";
                } else if (importFormat == null) {
                    m5288 = "Required field \"import_format\" missing.";
                } else {
                    if (paperDocUpdatePolicy != null) {
                        paperUpdateArg = new PaperUpdateArg(str2, importFormat, paperDocUpdatePolicy, l);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperUpdateArg, paperUpdateArg.toStringMultiline());
                        return paperUpdateArg;
                    }
                    m5288 = "Required field \"doc_update_policy\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperUpdateArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperUpdateArg paperUpdateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperUpdateArg.path, w51Var);
            w51Var.mo5803("import_format");
            ImportFormat.Serializer.INSTANCE.serialize(paperUpdateArg.importFormat, w51Var);
            w51Var.mo5803("doc_update_policy");
            PaperDocUpdatePolicy.Serializer.INSTANCE.serialize(paperUpdateArg.docUpdatePolicy, w51Var);
            if (paperUpdateArg.paperRevision != null) {
                w51Var.mo5803("paper_revision");
                StoneSerializers.nullable(StoneSerializers.int64()).serialize((StoneSerializer) paperUpdateArg.paperRevision, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperUpdateArg(String str, ImportFormat importFormat, PaperDocUpdatePolicy paperDocUpdatePolicy) {
        this(str, importFormat, paperDocUpdatePolicy, null);
    }

    public PaperUpdateArg(String str, ImportFormat importFormat, PaperDocUpdatePolicy paperDocUpdatePolicy, Long l) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (importFormat == null) {
            jk.m6316("Required value for 'importFormat' is null");
            throw null;
        }
        this.importFormat = importFormat;
        if (paperDocUpdatePolicy == null) {
            jk.m6316("Required value for 'docUpdatePolicy' is null");
            throw null;
        }
        this.docUpdatePolicy = paperDocUpdatePolicy;
        this.paperRevision = l;
    }

    public boolean equals(Object obj) {
        PaperUpdateArg paperUpdateArg;
        String str;
        String str2;
        ImportFormat importFormat;
        ImportFormat importFormat2;
        PaperDocUpdatePolicy paperDocUpdatePolicy;
        PaperDocUpdatePolicy paperDocUpdatePolicy2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.path) == (str2 = (paperUpdateArg = (PaperUpdateArg) obj).path) || str.equals(str2)) && (((importFormat = this.importFormat) == (importFormat2 = paperUpdateArg.importFormat) || importFormat.equals(importFormat2)) && ((paperDocUpdatePolicy = this.docUpdatePolicy) == (paperDocUpdatePolicy2 = paperUpdateArg.docUpdatePolicy) || paperDocUpdatePolicy.equals(paperDocUpdatePolicy2))))) {
            Long l = this.paperRevision;
            Long l2 = paperUpdateArg.paperRevision;
            if (l == l2) {
                return true;
            }
            if (l != null && l.equals(l2)) {
                return true;
            }
        }
        return false;
    }

    public PaperDocUpdatePolicy getDocUpdatePolicy() {
        return this.docUpdatePolicy;
    }

    public ImportFormat getImportFormat() {
        return this.importFormat;
    }

    public Long getPaperRevision() {
        return this.paperRevision;
    }

    public String getPath() {
        return this.path;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.importFormat, this.docUpdatePolicy, this.paperRevision});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
