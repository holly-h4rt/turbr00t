package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.RelocationBatchError;
import com.dropbox.core.v2.files.RelocationBatchResult;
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
public final class RelocationBatchJobStatus {
    public static final RelocationBatchJobStatus IN_PROGRESS = new RelocationBatchJobStatus().withTag(Tag.IN_PROGRESS);
    private Tag _tag;
    private RelocationBatchResult completeValue;
    private RelocationBatchError failedValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.RelocationBatchJobStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$RelocationBatchJobStatus$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$RelocationBatchJobStatus$Tag = iArr;
            try {
                iArr[Tag.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchJobStatus$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchJobStatus$Tag[Tag.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RelocationBatchJobStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RelocationBatchJobStatus deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            RelocationBatchJobStatus failed;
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
                    failed = RelocationBatchJobStatus.IN_PROGRESS;
                } else if ("complete".equals(readTag)) {
                    failed = RelocationBatchJobStatus.complete(RelocationBatchResult.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("failed".equals(readTag)) {
                    StoneSerializer.expectField("failed", f61Var);
                    failed = RelocationBatchJobStatus.failed(RelocationBatchError.Serializer.INSTANCE.deserialize(f61Var));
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
        public void serialize(RelocationBatchJobStatus relocationBatchJobStatus, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchJobStatus$Tag[relocationBatchJobStatus.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5811("in_progress");
                return;
            }
            if (i2 == 2) {
                w51Var.mo5816();
                writeTag("complete", w51Var);
                RelocationBatchResult.Serializer.INSTANCE.serialize(relocationBatchJobStatus.completeValue, w51Var, true);
            } else {
                if (i2 != 3) {
                    ab2.m3406(relocationBatchJobStatus.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("failed", w51Var);
                w51Var.mo5803("failed");
                RelocationBatchError.Serializer.INSTANCE.serialize(relocationBatchJobStatus.failedValue, w51Var);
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

    private RelocationBatchJobStatus() {
    }

    public static RelocationBatchJobStatus complete(RelocationBatchResult relocationBatchResult) {
        if (relocationBatchResult != null) {
            return new RelocationBatchJobStatus().withTagAndComplete(Tag.COMPLETE, relocationBatchResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationBatchJobStatus failed(RelocationBatchError relocationBatchError) {
        if (relocationBatchError != null) {
            return new RelocationBatchJobStatus().withTagAndFailed(Tag.FAILED, relocationBatchError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RelocationBatchJobStatus withTag(Tag tag) {
        RelocationBatchJobStatus relocationBatchJobStatus = new RelocationBatchJobStatus();
        relocationBatchJobStatus._tag = tag;
        return relocationBatchJobStatus;
    }

    private RelocationBatchJobStatus withTagAndComplete(Tag tag, RelocationBatchResult relocationBatchResult) {
        RelocationBatchJobStatus relocationBatchJobStatus = new RelocationBatchJobStatus();
        relocationBatchJobStatus._tag = tag;
        relocationBatchJobStatus.completeValue = relocationBatchResult;
        return relocationBatchJobStatus;
    }

    private RelocationBatchJobStatus withTagAndFailed(Tag tag, RelocationBatchError relocationBatchError) {
        RelocationBatchJobStatus relocationBatchJobStatus = new RelocationBatchJobStatus();
        relocationBatchJobStatus._tag = tag;
        relocationBatchJobStatus.failedValue = relocationBatchError;
        return relocationBatchJobStatus;
    }

    public boolean equals(Object obj) {
        RelocationBatchError relocationBatchError;
        RelocationBatchError relocationBatchError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RelocationBatchJobStatus)) {
            RelocationBatchJobStatus relocationBatchJobStatus = (RelocationBatchJobStatus) obj;
            Tag tag = this._tag;
            if (tag == relocationBatchJobStatus._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchJobStatus$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    RelocationBatchResult relocationBatchResult = this.completeValue;
                    RelocationBatchResult relocationBatchResult2 = relocationBatchJobStatus.completeValue;
                    if (relocationBatchResult == relocationBatchResult2 || relocationBatchResult.equals(relocationBatchResult2)) {
                        return true;
                    }
                } else if (i2 == 3 && ((relocationBatchError = this.failedValue) == (relocationBatchError2 = relocationBatchJobStatus.failedValue) || relocationBatchError.equals(relocationBatchError2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public RelocationBatchResult getCompleteValue() {
        Tag tag = this._tag;
        if (tag == Tag.COMPLETE) {
            return this.completeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.COMPLETE, but was Tag.");
        return null;
    }

    public RelocationBatchError getFailedValue() {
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
