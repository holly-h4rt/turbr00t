package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LookupError;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ExportError {
    private Tag _tag;
    private LookupError pathValue;
    public static final ExportError NON_EXPORTABLE = new ExportError().withTag(Tag.NON_EXPORTABLE);
    public static final ExportError INVALID_EXPORT_FORMAT = new ExportError().withTag(Tag.INVALID_EXPORT_FORMAT);
    public static final ExportError RETRY_ERROR = new ExportError().withTag(Tag.RETRY_ERROR);
    public static final ExportError OTHER = new ExportError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.ExportError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$ExportError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$ExportError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ExportError$Tag[Tag.NON_EXPORTABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ExportError$Tag[Tag.INVALID_EXPORT_FORMAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ExportError$Tag[Tag.RETRY_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ExportError$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ExportError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ExportError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            ExportError exportError;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            if ("path".equals(readTag)) {
                StoneSerializer.expectField("path", f61Var);
                exportError = ExportError.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                exportError = "non_exportable".equals(readTag) ? ExportError.NON_EXPORTABLE : "invalid_export_format".equals(readTag) ? ExportError.INVALID_EXPORT_FORMAT : "retry_error".equals(readTag) ? ExportError.RETRY_ERROR : ExportError.OTHER;
            }
            if (z) {
                return exportError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return exportError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ExportError exportError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$ExportError$Tag[exportError.tag().ordinal()];
            if (i2 != 1) {
                w51Var.mo5811(i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "retry_error" : "invalid_export_format" : "non_exportable");
                return;
            }
            w51Var.mo5816();
            writeTag("path", w51Var);
            w51Var.mo5803("path");
            LookupError.Serializer.INSTANCE.serialize(exportError.pathValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        NON_EXPORTABLE,
        INVALID_EXPORT_FORMAT,
        RETRY_ERROR,
        OTHER
    }

    private ExportError() {
    }

    public static ExportError path(LookupError lookupError) {
        if (lookupError != null) {
            return new ExportError().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ExportError withTag(Tag tag) {
        ExportError exportError = new ExportError();
        exportError._tag = tag;
        return exportError;
    }

    private ExportError withTagAndPath(Tag tag, LookupError lookupError) {
        ExportError exportError = new ExportError();
        exportError._tag = tag;
        exportError.pathValue = lookupError;
        return exportError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ExportError)) {
            ExportError exportError = (ExportError) obj;
            Tag tag = this._tag;
            if (tag == exportError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$ExportError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookupError lookupError = this.pathValue;
                    LookupError lookupError2 = exportError.pathValue;
                    if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                        return true;
                    }
                } else if (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public LookupError getPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH) {
            return this.pathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.pathValue});
    }

    public boolean isInvalidExportFormat() {
        return this._tag == Tag.INVALID_EXPORT_FORMAT;
    }

    public boolean isNonExportable() {
        return this._tag == Tag.NON_EXPORTABLE;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isRetryError() {
        return this._tag == Tag.RETRY_ERROR;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
