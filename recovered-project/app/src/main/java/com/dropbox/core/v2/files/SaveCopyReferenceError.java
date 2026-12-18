package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.WriteError;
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
public final class SaveCopyReferenceError {
    private Tag _tag;
    private WriteError pathValue;
    public static final SaveCopyReferenceError INVALID_COPY_REFERENCE = new SaveCopyReferenceError().withTag(Tag.INVALID_COPY_REFERENCE);
    public static final SaveCopyReferenceError NO_PERMISSION = new SaveCopyReferenceError().withTag(Tag.NO_PERMISSION);
    public static final SaveCopyReferenceError NOT_FOUND = new SaveCopyReferenceError().withTag(Tag.NOT_FOUND);
    public static final SaveCopyReferenceError TOO_MANY_FILES = new SaveCopyReferenceError().withTag(Tag.TOO_MANY_FILES);
    public static final SaveCopyReferenceError OTHER = new SaveCopyReferenceError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.SaveCopyReferenceError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$SaveCopyReferenceError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$SaveCopyReferenceError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveCopyReferenceError$Tag[Tag.INVALID_COPY_REFERENCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveCopyReferenceError$Tag[Tag.NO_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveCopyReferenceError$Tag[Tag.NOT_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveCopyReferenceError$Tag[Tag.TOO_MANY_FILES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveCopyReferenceError$Tag[Tag.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SaveCopyReferenceError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SaveCopyReferenceError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            SaveCopyReferenceError saveCopyReferenceError;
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
                saveCopyReferenceError = SaveCopyReferenceError.path(WriteError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                saveCopyReferenceError = "invalid_copy_reference".equals(readTag) ? SaveCopyReferenceError.INVALID_COPY_REFERENCE : "no_permission".equals(readTag) ? SaveCopyReferenceError.NO_PERMISSION : "not_found".equals(readTag) ? SaveCopyReferenceError.NOT_FOUND : "too_many_files".equals(readTag) ? SaveCopyReferenceError.TOO_MANY_FILES : SaveCopyReferenceError.OTHER;
            }
            if (z) {
                return saveCopyReferenceError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return saveCopyReferenceError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SaveCopyReferenceError saveCopyReferenceError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SaveCopyReferenceError$Tag[saveCopyReferenceError.tag().ordinal()];
            if (i2 != 1) {
                w51Var.mo5811(i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "other" : "too_many_files" : "not_found" : "no_permission" : "invalid_copy_reference");
                return;
            }
            w51Var.mo5816();
            writeTag("path", w51Var);
            w51Var.mo5803("path");
            WriteError.Serializer.INSTANCE.serialize(saveCopyReferenceError.pathValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        INVALID_COPY_REFERENCE,
        NO_PERMISSION,
        NOT_FOUND,
        TOO_MANY_FILES,
        OTHER
    }

    private SaveCopyReferenceError() {
    }

    public static SaveCopyReferenceError path(WriteError writeError) {
        if (writeError != null) {
            return new SaveCopyReferenceError().withTagAndPath(Tag.PATH, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private SaveCopyReferenceError withTag(Tag tag) {
        SaveCopyReferenceError saveCopyReferenceError = new SaveCopyReferenceError();
        saveCopyReferenceError._tag = tag;
        return saveCopyReferenceError;
    }

    private SaveCopyReferenceError withTagAndPath(Tag tag, WriteError writeError) {
        SaveCopyReferenceError saveCopyReferenceError = new SaveCopyReferenceError();
        saveCopyReferenceError._tag = tag;
        saveCopyReferenceError.pathValue = writeError;
        return saveCopyReferenceError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof SaveCopyReferenceError)) {
            SaveCopyReferenceError saveCopyReferenceError = (SaveCopyReferenceError) obj;
            Tag tag = this._tag;
            if (tag == saveCopyReferenceError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SaveCopyReferenceError$Tag[tag.ordinal()]) {
                    case 1:
                        WriteError writeError = this.pathValue;
                        WriteError writeError2 = saveCopyReferenceError.pathValue;
                        if (writeError == writeError2 || writeError.equals(writeError2)) {
                            return true;
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                }
            }
        }
        return false;
    }

    public WriteError getPathValue() {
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

    public boolean isInvalidCopyReference() {
        return this._tag == Tag.INVALID_COPY_REFERENCE;
    }

    public boolean isNoPermission() {
        return this._tag == Tag.NO_PERMISSION;
    }

    public boolean isNotFound() {
        return this._tag == Tag.NOT_FOUND;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isTooManyFiles() {
        return this._tag == Tag.TOO_MANY_FILES;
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
