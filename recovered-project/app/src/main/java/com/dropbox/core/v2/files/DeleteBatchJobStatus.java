package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.DeleteBatchError;
import com.dropbox.core.v2.files.DeleteBatchResult;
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
public final class DeleteBatchJobStatus {
    public static final DeleteBatchJobStatus IN_PROGRESS = new DeleteBatchJobStatus().withTag(Tag.IN_PROGRESS);
    public static final DeleteBatchJobStatus OTHER = new DeleteBatchJobStatus().withTag(Tag.OTHER);
    private Tag _tag;
    private DeleteBatchResult completeValue;
    private DeleteBatchError failedValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.DeleteBatchJobStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$DeleteBatchJobStatus$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$DeleteBatchJobStatus$Tag = iArr;
            try {
                iArr[Tag.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteBatchJobStatus$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteBatchJobStatus$Tag[Tag.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteBatchJobStatus$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DeleteBatchJobStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DeleteBatchJobStatus deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            DeleteBatchJobStatus deleteBatchJobStatus;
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
            if ("in_progress".equals(readTag)) {
                deleteBatchJobStatus = DeleteBatchJobStatus.IN_PROGRESS;
            } else if ("complete".equals(readTag)) {
                deleteBatchJobStatus = DeleteBatchJobStatus.complete(DeleteBatchResult.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("failed".equals(readTag)) {
                StoneSerializer.expectField("failed", f61Var);
                deleteBatchJobStatus = DeleteBatchJobStatus.failed(DeleteBatchError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                deleteBatchJobStatus = DeleteBatchJobStatus.OTHER;
            }
            if (z) {
                return deleteBatchJobStatus;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return deleteBatchJobStatus;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DeleteBatchJobStatus deleteBatchJobStatus, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$DeleteBatchJobStatus$Tag[deleteBatchJobStatus.tag().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    w51Var.mo5816();
                    writeTag("complete", w51Var);
                    DeleteBatchResult.Serializer.INSTANCE.serialize(deleteBatchJobStatus.completeValue, w51Var, true);
                } else if (i2 != 3) {
                    str = "other";
                } else {
                    w51Var.mo5816();
                    writeTag("failed", w51Var);
                    w51Var.mo5803("failed");
                    DeleteBatchError.Serializer.INSTANCE.serialize(deleteBatchJobStatus.failedValue, w51Var);
                }
                w51Var.mo5798();
                return;
            }
            str = "in_progress";
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        IN_PROGRESS,
        COMPLETE,
        FAILED,
        OTHER
    }

    private DeleteBatchJobStatus() {
    }

    public static DeleteBatchJobStatus complete(DeleteBatchResult deleteBatchResult) {
        if (deleteBatchResult != null) {
            return new DeleteBatchJobStatus().withTagAndComplete(Tag.COMPLETE, deleteBatchResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static DeleteBatchJobStatus failed(DeleteBatchError deleteBatchError) {
        if (deleteBatchError != null) {
            return new DeleteBatchJobStatus().withTagAndFailed(Tag.FAILED, deleteBatchError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private DeleteBatchJobStatus withTag(Tag tag) {
        DeleteBatchJobStatus deleteBatchJobStatus = new DeleteBatchJobStatus();
        deleteBatchJobStatus._tag = tag;
        return deleteBatchJobStatus;
    }

    private DeleteBatchJobStatus withTagAndComplete(Tag tag, DeleteBatchResult deleteBatchResult) {
        DeleteBatchJobStatus deleteBatchJobStatus = new DeleteBatchJobStatus();
        deleteBatchJobStatus._tag = tag;
        deleteBatchJobStatus.completeValue = deleteBatchResult;
        return deleteBatchJobStatus;
    }

    private DeleteBatchJobStatus withTagAndFailed(Tag tag, DeleteBatchError deleteBatchError) {
        DeleteBatchJobStatus deleteBatchJobStatus = new DeleteBatchJobStatus();
        deleteBatchJobStatus._tag = tag;
        deleteBatchJobStatus.failedValue = deleteBatchError;
        return deleteBatchJobStatus;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof DeleteBatchJobStatus)) {
            DeleteBatchJobStatus deleteBatchJobStatus = (DeleteBatchJobStatus) obj;
            Tag tag = this._tag;
            if (tag == deleteBatchJobStatus._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$DeleteBatchJobStatus$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    DeleteBatchResult deleteBatchResult = this.completeValue;
                    DeleteBatchResult deleteBatchResult2 = deleteBatchJobStatus.completeValue;
                    if (deleteBatchResult == deleteBatchResult2 || deleteBatchResult.equals(deleteBatchResult2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    DeleteBatchError deleteBatchError = this.failedValue;
                    DeleteBatchError deleteBatchError2 = deleteBatchJobStatus.failedValue;
                    if (deleteBatchError == deleteBatchError2 || deleteBatchError.equals(deleteBatchError2)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public DeleteBatchResult getCompleteValue() {
        Tag tag = this._tag;
        if (tag == Tag.COMPLETE) {
            return this.completeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.COMPLETE, but was Tag.");
        return null;
    }

    public DeleteBatchError getFailedValue() {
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

    public boolean isOther() {
        return this._tag == Tag.OTHER;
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
