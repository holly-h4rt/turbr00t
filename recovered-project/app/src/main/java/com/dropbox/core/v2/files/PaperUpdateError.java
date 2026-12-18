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
public final class PaperUpdateError {
    private Tag _tag;
    private LookupError pathValue;
    public static final PaperUpdateError INSUFFICIENT_PERMISSIONS = new PaperUpdateError().withTag(Tag.INSUFFICIENT_PERMISSIONS);
    public static final PaperUpdateError CONTENT_MALFORMED = new PaperUpdateError().withTag(Tag.CONTENT_MALFORMED);
    public static final PaperUpdateError DOC_LENGTH_EXCEEDED = new PaperUpdateError().withTag(Tag.DOC_LENGTH_EXCEEDED);
    public static final PaperUpdateError IMAGE_SIZE_EXCEEDED = new PaperUpdateError().withTag(Tag.IMAGE_SIZE_EXCEEDED);
    public static final PaperUpdateError OTHER = new PaperUpdateError().withTag(Tag.OTHER);
    public static final PaperUpdateError REVISION_MISMATCH = new PaperUpdateError().withTag(Tag.REVISION_MISMATCH);
    public static final PaperUpdateError DOC_ARCHIVED = new PaperUpdateError().withTag(Tag.DOC_ARCHIVED);
    public static final PaperUpdateError DOC_DELETED = new PaperUpdateError().withTag(Tag.DOC_DELETED);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.PaperUpdateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag = iArr;
            try {
                iArr[Tag.INSUFFICIENT_PERMISSIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[Tag.CONTENT_MALFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[Tag.DOC_LENGTH_EXCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[Tag.IMAGE_SIZE_EXCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[Tag.PATH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[Tag.REVISION_MISMATCH.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[Tag.DOC_ARCHIVED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[Tag.DOC_DELETED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PaperUpdateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PaperUpdateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            PaperUpdateError paperUpdateError;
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
                if ("insufficient_permissions".equals(readTag)) {
                    paperUpdateError = PaperUpdateError.INSUFFICIENT_PERMISSIONS;
                } else if ("content_malformed".equals(readTag)) {
                    paperUpdateError = PaperUpdateError.CONTENT_MALFORMED;
                } else if ("doc_length_exceeded".equals(readTag)) {
                    paperUpdateError = PaperUpdateError.DOC_LENGTH_EXCEEDED;
                } else if ("image_size_exceeded".equals(readTag)) {
                    paperUpdateError = PaperUpdateError.IMAGE_SIZE_EXCEEDED;
                } else if ("other".equals(readTag)) {
                    paperUpdateError = PaperUpdateError.OTHER;
                } else if ("path".equals(readTag)) {
                    StoneSerializer.expectField("path", f61Var);
                    paperUpdateError = PaperUpdateError.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("revision_mismatch".equals(readTag)) {
                    paperUpdateError = PaperUpdateError.REVISION_MISMATCH;
                } else if ("doc_archived".equals(readTag)) {
                    paperUpdateError = PaperUpdateError.DOC_ARCHIVED;
                } else if ("doc_deleted".equals(readTag)) {
                    paperUpdateError = PaperUpdateError.DOC_DELETED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return paperUpdateError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return paperUpdateError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PaperUpdateError paperUpdateError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[paperUpdateError.tag().ordinal()]) {
                case 1:
                    str = "insufficient_permissions";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "content_malformed";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "doc_length_exceeded";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "image_size_exceeded";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    w51Var.mo5816();
                    writeTag("path", w51Var);
                    w51Var.mo5803("path");
                    LookupError.Serializer.INSTANCE.serialize(paperUpdateError.pathValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 7:
                    str = "revision_mismatch";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "doc_archived";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "doc_deleted";
                    w51Var.mo5811(str);
                    return;
                default:
                    ab2.m3406(paperUpdateError.tag(), "Unrecognized tag: ");
                    return;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        INSUFFICIENT_PERMISSIONS,
        CONTENT_MALFORMED,
        DOC_LENGTH_EXCEEDED,
        IMAGE_SIZE_EXCEEDED,
        OTHER,
        PATH,
        REVISION_MISMATCH,
        DOC_ARCHIVED,
        DOC_DELETED
    }

    private PaperUpdateError() {
    }

    public static PaperUpdateError path(LookupError lookupError) {
        if (lookupError != null) {
            return new PaperUpdateError().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private PaperUpdateError withTag(Tag tag) {
        PaperUpdateError paperUpdateError = new PaperUpdateError();
        paperUpdateError._tag = tag;
        return paperUpdateError;
    }

    private PaperUpdateError withTagAndPath(Tag tag, LookupError lookupError) {
        PaperUpdateError paperUpdateError = new PaperUpdateError();
        paperUpdateError._tag = tag;
        paperUpdateError.pathValue = lookupError;
        return paperUpdateError;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof PaperUpdateError)) {
            PaperUpdateError paperUpdateError = (PaperUpdateError) obj;
            Tag tag = this._tag;
            if (tag == paperUpdateError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$PaperUpdateError$Tag[tag.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 8:
                    case 9:
                        return true;
                    case 6:
                        LookupError lookupError = this.pathValue;
                        LookupError lookupError2 = paperUpdateError.pathValue;
                        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                            return true;
                        }
                        break;
                    default:
                        return false;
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.pathValue});
    }

    public boolean isContentMalformed() {
        return this._tag == Tag.CONTENT_MALFORMED;
    }

    public boolean isDocArchived() {
        return this._tag == Tag.DOC_ARCHIVED;
    }

    public boolean isDocDeleted() {
        return this._tag == Tag.DOC_DELETED;
    }

    public boolean isDocLengthExceeded() {
        return this._tag == Tag.DOC_LENGTH_EXCEEDED;
    }

    public boolean isImageSizeExceeded() {
        return this._tag == Tag.IMAGE_SIZE_EXCEEDED;
    }

    public boolean isInsufficientPermissions() {
        return this._tag == Tag.INSUFFICIENT_PERMISSIONS;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isRevisionMismatch() {
        return this._tag == Tag.REVISION_MISMATCH;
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
