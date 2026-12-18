package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LookupError;
import i.ab2;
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
public final class PreviewError {
    private Tag _tag;
    private LookupError pathValue;
    public static final PreviewError IN_PROGRESS = new PreviewError().withTag(Tag.IN_PROGRESS);
    public static final PreviewError UNSUPPORTED_EXTENSION = new PreviewError().withTag(Tag.UNSUPPORTED_EXTENSION);
    public static final PreviewError UNSUPPORTED_CONTENT = new PreviewError().withTag(Tag.UNSUPPORTED_CONTENT);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.PreviewError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$PreviewError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$PreviewError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PreviewError$Tag[Tag.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PreviewError$Tag[Tag.UNSUPPORTED_EXTENSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PreviewError$Tag[Tag.UNSUPPORTED_CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PreviewError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PreviewError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            PreviewError previewError;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag != null) {
                if ("path".equals(readTag)) {
                    StoneSerializer.expectField("path", f61Var);
                    previewError = PreviewError.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("in_progress".equals(readTag)) {
                    previewError = PreviewError.IN_PROGRESS;
                } else if ("unsupported_extension".equals(readTag)) {
                    previewError = PreviewError.UNSUPPORTED_EXTENSION;
                } else if ("unsupported_content".equals(readTag)) {
                    previewError = PreviewError.UNSUPPORTED_CONTENT;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return previewError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return previewError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PreviewError previewError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$PreviewError$Tag[previewError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("path", w51Var);
                w51Var.mo5803("path");
                LookupError.Serializer.INSTANCE.serialize(previewError.pathValue, w51Var);
                w51Var.mo5798();
                return;
            }
            if (i2 == 2) {
                str = "in_progress";
            } else if (i2 == 3) {
                str = "unsupported_extension";
            } else {
                if (i2 != 4) {
                    ab2.m3406(previewError.tag(), "Unrecognized tag: ");
                    return;
                }
                str = "unsupported_content";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        IN_PROGRESS,
        UNSUPPORTED_EXTENSION,
        UNSUPPORTED_CONTENT
    }

    private PreviewError() {
    }

    public static PreviewError path(LookupError lookupError) {
        if (lookupError != null) {
            return new PreviewError().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private PreviewError withTag(Tag tag) {
        PreviewError previewError = new PreviewError();
        previewError._tag = tag;
        return previewError;
    }

    private PreviewError withTagAndPath(Tag tag, LookupError lookupError) {
        PreviewError previewError = new PreviewError();
        previewError._tag = tag;
        previewError.pathValue = lookupError;
        return previewError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof PreviewError)) {
            PreviewError previewError = (PreviewError) obj;
            Tag tag = this._tag;
            if (tag == previewError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$PreviewError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookupError lookupError = this.pathValue;
                    LookupError lookupError2 = previewError.pathValue;
                    if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                        return true;
                    }
                } else if (i2 == 2 || i2 == 3 || i2 == 4) {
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

    public boolean isInProgress() {
        return this._tag == Tag.IN_PROGRESS;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isUnsupportedContent() {
        return this._tag == Tag.UNSUPPORTED_CONTENT;
    }

    public boolean isUnsupportedExtension() {
        return this._tag == Tag.UNSUPPORTED_EXTENSION;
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
