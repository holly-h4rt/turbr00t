package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.FileMetadata;
import com.dropbox.core.v2.files.UploadSessionFinishError;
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
public final class UploadSessionFinishBatchResultEntry {
    private Tag _tag;
    private UploadSessionFinishError failureValue;
    private FileMetadata successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.UploadSessionFinishBatchResultEntry$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchResultEntry$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchResultEntry$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchResultEntry$Tag[Tag.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UploadSessionFinishBatchResultEntry> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UploadSessionFinishBatchResultEntry deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            UploadSessionFinishBatchResultEntry failure;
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
                if ("success".equals(readTag)) {
                    failure = UploadSessionFinishBatchResultEntry.success(FileMetadata.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("failure".equals(readTag)) {
                    StoneSerializer.expectField("failure", f61Var);
                    failure = UploadSessionFinishBatchResultEntry.failure(UploadSessionFinishError.Serializer.INSTANCE.deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return failure;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return failure;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UploadSessionFinishBatchResultEntry uploadSessionFinishBatchResultEntry, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchResultEntry$Tag[uploadSessionFinishBatchResultEntry.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                FileMetadata.Serializer.INSTANCE.serialize(uploadSessionFinishBatchResultEntry.successValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    ab2.m3406(uploadSessionFinishBatchResultEntry.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("failure", w51Var);
                w51Var.mo5803("failure");
                UploadSessionFinishError.Serializer.INSTANCE.serialize(uploadSessionFinishBatchResultEntry.failureValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        SUCCESS,
        FAILURE
    }

    private UploadSessionFinishBatchResultEntry() {
    }

    public static UploadSessionFinishBatchResultEntry failure(UploadSessionFinishError uploadSessionFinishError) {
        if (uploadSessionFinishError != null) {
            return new UploadSessionFinishBatchResultEntry().withTagAndFailure(Tag.FAILURE, uploadSessionFinishError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UploadSessionFinishBatchResultEntry success(FileMetadata fileMetadata) {
        if (fileMetadata != null) {
            return new UploadSessionFinishBatchResultEntry().withTagAndSuccess(Tag.SUCCESS, fileMetadata);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UploadSessionFinishBatchResultEntry withTag(Tag tag) {
        UploadSessionFinishBatchResultEntry uploadSessionFinishBatchResultEntry = new UploadSessionFinishBatchResultEntry();
        uploadSessionFinishBatchResultEntry._tag = tag;
        return uploadSessionFinishBatchResultEntry;
    }

    private UploadSessionFinishBatchResultEntry withTagAndFailure(Tag tag, UploadSessionFinishError uploadSessionFinishError) {
        UploadSessionFinishBatchResultEntry uploadSessionFinishBatchResultEntry = new UploadSessionFinishBatchResultEntry();
        uploadSessionFinishBatchResultEntry._tag = tag;
        uploadSessionFinishBatchResultEntry.failureValue = uploadSessionFinishError;
        return uploadSessionFinishBatchResultEntry;
    }

    private UploadSessionFinishBatchResultEntry withTagAndSuccess(Tag tag, FileMetadata fileMetadata) {
        UploadSessionFinishBatchResultEntry uploadSessionFinishBatchResultEntry = new UploadSessionFinishBatchResultEntry();
        uploadSessionFinishBatchResultEntry._tag = tag;
        uploadSessionFinishBatchResultEntry.successValue = fileMetadata;
        return uploadSessionFinishBatchResultEntry;
    }

    public boolean equals(Object obj) {
        UploadSessionFinishError uploadSessionFinishError;
        UploadSessionFinishError uploadSessionFinishError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UploadSessionFinishBatchResultEntry)) {
            UploadSessionFinishBatchResultEntry uploadSessionFinishBatchResultEntry = (UploadSessionFinishBatchResultEntry) obj;
            Tag tag = this._tag;
            if (tag == uploadSessionFinishBatchResultEntry._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchResultEntry$Tag[tag.ordinal()];
                if (i2 == 1) {
                    FileMetadata fileMetadata = this.successValue;
                    FileMetadata fileMetadata2 = uploadSessionFinishBatchResultEntry.successValue;
                    if (fileMetadata == fileMetadata2 || fileMetadata.equals(fileMetadata2)) {
                        return true;
                    }
                } else if (i2 == 2 && ((uploadSessionFinishError = this.failureValue) == (uploadSessionFinishError2 = uploadSessionFinishBatchResultEntry.failureValue) || uploadSessionFinishError.equals(uploadSessionFinishError2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public UploadSessionFinishError getFailureValue() {
        Tag tag = this._tag;
        if (tag == Tag.FAILURE) {
            return this.failureValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FAILURE, but was Tag.");
        return null;
    }

    public FileMetadata getSuccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.SUCCESS) {
            return this.successValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SUCCESS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.successValue, this.failureValue});
    }

    public boolean isFailure() {
        return this._tag == Tag.FAILURE;
    }

    public boolean isSuccess() {
        return this._tag == Tag.SUCCESS;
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
