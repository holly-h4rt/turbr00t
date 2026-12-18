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
public final class SaveUrlError {
    public static final SaveUrlError DOWNLOAD_FAILED = new SaveUrlError().withTag(Tag.DOWNLOAD_FAILED);
    public static final SaveUrlError INVALID_URL = new SaveUrlError().withTag(Tag.INVALID_URL);
    public static final SaveUrlError NOT_FOUND = new SaveUrlError().withTag(Tag.NOT_FOUND);
    public static final SaveUrlError OTHER = new SaveUrlError().withTag(Tag.OTHER);
    private Tag _tag;
    private WriteError pathValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.SaveUrlError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$SaveUrlError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$SaveUrlError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveUrlError$Tag[Tag.DOWNLOAD_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveUrlError$Tag[Tag.INVALID_URL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveUrlError$Tag[Tag.NOT_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveUrlError$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SaveUrlError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SaveUrlError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            SaveUrlError saveUrlError;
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
                saveUrlError = SaveUrlError.path(WriteError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                saveUrlError = "download_failed".equals(readTag) ? SaveUrlError.DOWNLOAD_FAILED : "invalid_url".equals(readTag) ? SaveUrlError.INVALID_URL : "not_found".equals(readTag) ? SaveUrlError.NOT_FOUND : SaveUrlError.OTHER;
            }
            if (z) {
                return saveUrlError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return saveUrlError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SaveUrlError saveUrlError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SaveUrlError$Tag[saveUrlError.tag().ordinal()];
            if (i2 != 1) {
                w51Var.mo5811(i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "not_found" : "invalid_url" : "download_failed");
                return;
            }
            w51Var.mo5816();
            writeTag("path", w51Var);
            w51Var.mo5803("path");
            WriteError.Serializer.INSTANCE.serialize(saveUrlError.pathValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        DOWNLOAD_FAILED,
        INVALID_URL,
        NOT_FOUND,
        OTHER
    }

    private SaveUrlError() {
    }

    public static SaveUrlError path(WriteError writeError) {
        if (writeError != null) {
            return new SaveUrlError().withTagAndPath(Tag.PATH, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private SaveUrlError withTag(Tag tag) {
        SaveUrlError saveUrlError = new SaveUrlError();
        saveUrlError._tag = tag;
        return saveUrlError;
    }

    private SaveUrlError withTagAndPath(Tag tag, WriteError writeError) {
        SaveUrlError saveUrlError = new SaveUrlError();
        saveUrlError._tag = tag;
        saveUrlError.pathValue = writeError;
        return saveUrlError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof SaveUrlError)) {
            SaveUrlError saveUrlError = (SaveUrlError) obj;
            Tag tag = this._tag;
            if (tag == saveUrlError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SaveUrlError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    WriteError writeError = this.pathValue;
                    WriteError writeError2 = saveUrlError.pathValue;
                    if (writeError == writeError2 || writeError.equals(writeError2)) {
                        return true;
                    }
                } else if (i2 == 2 || i2 == 3 || i2 == 4 || i2 == 5) {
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

    public boolean isDownloadFailed() {
        return this._tag == Tag.DOWNLOAD_FAILED;
    }

    public boolean isInvalidUrl() {
        return this._tag == Tag.INVALID_URL;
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
