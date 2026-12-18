package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.SaveUrlError;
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
public final class SaveUrlJobStatus {
    public static final SaveUrlJobStatus IN_PROGRESS = new SaveUrlJobStatus().withTag(Tag.IN_PROGRESS);
    private Tag _tag;
    private FileMetadata completeValue;
    private SaveUrlError failedValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.SaveUrlJobStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$SaveUrlJobStatus$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$SaveUrlJobStatus$Tag = iArr;
            try {
                iArr[Tag.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveUrlJobStatus$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SaveUrlJobStatus$Tag[Tag.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SaveUrlJobStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SaveUrlJobStatus deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            SaveUrlJobStatus failed;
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
                if ("in_progress".equals(readTag)) {
                    failed = SaveUrlJobStatus.IN_PROGRESS;
                } else if ("complete".equals(readTag)) {
                    failed = SaveUrlJobStatus.complete(FileMetadata.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("failed".equals(readTag)) {
                    StoneSerializer.expectField("failed", f61Var);
                    failed = SaveUrlJobStatus.failed(SaveUrlError.Serializer.INSTANCE.deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return failed;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return failed;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SaveUrlJobStatus saveUrlJobStatus, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SaveUrlJobStatus$Tag[saveUrlJobStatus.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5811("in_progress");
                return;
            }
            if (i2 == 2) {
                w51Var.mo5816();
                writeTag("complete", w51Var);
                FileMetadata.Serializer.INSTANCE.serialize(saveUrlJobStatus.completeValue, w51Var, true);
            } else {
                if (i2 != 3) {
                    ab2.m3406(saveUrlJobStatus.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("failed", w51Var);
                w51Var.mo5803("failed");
                SaveUrlError.Serializer.INSTANCE.serialize(saveUrlJobStatus.failedValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        IN_PROGRESS,
        COMPLETE,
        FAILED
    }

    private SaveUrlJobStatus() {
    }

    public static SaveUrlJobStatus complete(FileMetadata fileMetadata) {
        if (fileMetadata != null) {
            return new SaveUrlJobStatus().withTagAndComplete(Tag.COMPLETE, fileMetadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static SaveUrlJobStatus failed(SaveUrlError saveUrlError) {
        if (saveUrlError != null) {
            return new SaveUrlJobStatus().withTagAndFailed(Tag.FAILED, saveUrlError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private SaveUrlJobStatus withTag(Tag tag) {
        SaveUrlJobStatus saveUrlJobStatus = new SaveUrlJobStatus();
        saveUrlJobStatus._tag = tag;
        return saveUrlJobStatus;
    }

    private SaveUrlJobStatus withTagAndComplete(Tag tag, FileMetadata fileMetadata) {
        SaveUrlJobStatus saveUrlJobStatus = new SaveUrlJobStatus();
        saveUrlJobStatus._tag = tag;
        saveUrlJobStatus.completeValue = fileMetadata;
        return saveUrlJobStatus;
    }

    private SaveUrlJobStatus withTagAndFailed(Tag tag, SaveUrlError saveUrlError) {
        SaveUrlJobStatus saveUrlJobStatus = new SaveUrlJobStatus();
        saveUrlJobStatus._tag = tag;
        saveUrlJobStatus.failedValue = saveUrlError;
        return saveUrlJobStatus;
    }

    public boolean equals(Object obj) {
        SaveUrlError saveUrlError;
        SaveUrlError saveUrlError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof SaveUrlJobStatus)) {
            SaveUrlJobStatus saveUrlJobStatus = (SaveUrlJobStatus) obj;
            Tag tag = this._tag;
            if (tag == saveUrlJobStatus._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SaveUrlJobStatus$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    FileMetadata fileMetadata = this.completeValue;
                    FileMetadata fileMetadata2 = saveUrlJobStatus.completeValue;
                    if (fileMetadata == fileMetadata2 || fileMetadata.equals(fileMetadata2)) {
                        return true;
                    }
                } else if (i2 == 3 && ((saveUrlError = this.failedValue) == (saveUrlError2 = saveUrlJobStatus.failedValue) || saveUrlError.equals(saveUrlError2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public FileMetadata getCompleteValue() {
        Tag tag = this._tag;
        if (tag == Tag.COMPLETE) {
            return this.completeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.COMPLETE, but was Tag.");
        return null;
    }

    public SaveUrlError getFailedValue() {
        Tag tag = this._tag;
        if (tag == Tag.FAILED) {
            return this.failedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FAILED, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.completeValue, this.failedValue});
    }

    public boolean isComplete() {
        return this._tag == Tag.COMPLETE;
    }

    public boolean isFailed() {
        return this._tag == Tag.FAILED;
    }

    public boolean isInProgress() {
        return this._tag == Tag.IN_PROGRESS;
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
