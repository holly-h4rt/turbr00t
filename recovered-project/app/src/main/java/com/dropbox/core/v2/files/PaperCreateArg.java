package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.files.ImportFormat;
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
public class PaperCreateArg {
    protected final ImportFormat importFormat;
    protected final String path;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperCreateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperCreateArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperCreateArg paperCreateArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                ImportFormat importFormat = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("import_format".equals(mo4081)) {
                        importFormat = ImportFormat.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"path\" missing.";
                } else {
                    if (importFormat != null) {
                        paperCreateArg = new PaperCreateArg(str2, importFormat);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(paperCreateArg, paperCreateArg.toStringMultiline());
                        return paperCreateArg;
                    }
                    m5288 = "Required field \"import_format\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperCreateArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperCreateArg paperCreateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) paperCreateArg.path, w51Var);
            w51Var.mo5803("import_format");
            ImportFormat.Serializer.INSTANCE.serialize(paperCreateArg.importFormat, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperCreateArg(String str, ImportFormat importFormat) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("/(.|[\\r\\n])*", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (importFormat != null) {
            this.importFormat = importFormat;
        } else {
            jk.m6316("Required value for 'importFormat' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperCreateArg paperCreateArg;
        String str;
        String str2;
        ImportFormat importFormat;
        ImportFormat importFormat2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (paperCreateArg = (PaperCreateArg) obj).path) || str.equals(str2)) && ((importFormat = this.importFormat) == (importFormat2 = paperCreateArg.importFormat) || importFormat.equals(importFormat2));
        }
        return true;
    }

    public ImportFormat getImportFormat() {
        return this.importFormat;
    }

    public String getPath() {
        return this.path;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.importFormat});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
