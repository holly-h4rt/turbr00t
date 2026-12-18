package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.paper.ImportFormat;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PaperDocCreateArgs {
    protected final ImportFormat importFormat;
    protected final String parentFolderId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PaperDocCreateArgs> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PaperDocCreateArgs deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PaperDocCreateArgs paperDocCreateArgs = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                ImportFormat importFormat = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("import_format".equals(mo4081)) {
                        importFormat = ImportFormat.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("parent_folder_id".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (importFormat != null) {
                    paperDocCreateArgs = new PaperDocCreateArgs(importFormat, str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(paperDocCreateArgs, paperDocCreateArgs.toStringMultiline());
                    return paperDocCreateArgs;
                }
                m5288 = "Required field \"import_format\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return paperDocCreateArgs;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PaperDocCreateArgs paperDocCreateArgs, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("import_format");
            ImportFormat.Serializer.INSTANCE.serialize(paperDocCreateArgs.importFormat, w51Var);
            if (paperDocCreateArgs.parentFolderId != null) {
                zw1.m10447("parent_folder_id", w51Var).serialize((StoneSerializer) paperDocCreateArgs.parentFolderId, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PaperDocCreateArgs(ImportFormat importFormat) {
        this(importFormat, null);
    }

    public PaperDocCreateArgs(ImportFormat importFormat, String str) {
        this.parentFolderId = str;
        if (importFormat != null) {
            this.importFormat = importFormat;
        } else {
            jk.m6316("Required value for 'importFormat' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PaperDocCreateArgs paperDocCreateArgs;
        ImportFormat importFormat;
        ImportFormat importFormat2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((importFormat = this.importFormat) == (importFormat2 = (paperDocCreateArgs = (PaperDocCreateArgs) obj).importFormat) || importFormat.equals(importFormat2))) {
            String str = this.parentFolderId;
            String str2 = paperDocCreateArgs.parentFolderId;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public ImportFormat getImportFormat() {
        return this.importFormat;
    }

    public String getParentFolderId() {
        return this.parentFolderId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.parentFolderId, this.importFormat});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
