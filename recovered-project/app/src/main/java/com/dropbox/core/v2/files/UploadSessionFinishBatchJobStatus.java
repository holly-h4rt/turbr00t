package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.UploadSessionFinishBatchResult;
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
public final class UploadSessionFinishBatchJobStatus {
    public static final UploadSessionFinishBatchJobStatus IN_PROGRESS = new UploadSessionFinishBatchJobStatus().withTag(Tag.IN_PROGRESS);
    private Tag _tag;
    private UploadSessionFinishBatchResult completeValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.UploadSessionFinishBatchJobStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchJobStatus$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchJobStatus$Tag = iArr;
            try {
                iArr[Tag.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchJobStatus$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UploadSessionFinishBatchJobStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UploadSessionFinishBatchJobStatus deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            UploadSessionFinishBatchJobStatus complete;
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
                    complete = UploadSessionFinishBatchJobStatus.IN_PROGRESS;
                } else if ("complete".equals(readTag)) {
                    complete = UploadSessionFinishBatchJobStatus.complete(UploadSessionFinishBatchResult.Serializer.INSTANCE.deserialize(f61Var, true));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return complete;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return complete;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UploadSessionFinishBatchJobStatus uploadSessionFinishBatchJobStatus, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchJobStatus$Tag[uploadSessionFinishBatchJobStatus.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5811("in_progress");
                return;
            }
            if (i2 != 2) {
                ab2.m3406(uploadSessionFinishBatchJobStatus.tag(), "Unrecognized tag: ");
                return;
            }
            w51Var.mo5816();
            writeTag("complete", w51Var);
            UploadSessionFinishBatchResult.Serializer.INSTANCE.serialize(uploadSessionFinishBatchJobStatus.completeValue, w51Var, true);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        IN_PROGRESS,
        COMPLETE
    }

    private UploadSessionFinishBatchJobStatus() {
    }

    public static UploadSessionFinishBatchJobStatus complete(UploadSessionFinishBatchResult uploadSessionFinishBatchResult) {
        if (uploadSessionFinishBatchResult != null) {
            return new UploadSessionFinishBatchJobStatus().withTagAndComplete(Tag.COMPLETE, uploadSessionFinishBatchResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UploadSessionFinishBatchJobStatus withTag(Tag tag) {
        UploadSessionFinishBatchJobStatus uploadSessionFinishBatchJobStatus = new UploadSessionFinishBatchJobStatus();
        uploadSessionFinishBatchJobStatus._tag = tag;
        return uploadSessionFinishBatchJobStatus;
    }

    private UploadSessionFinishBatchJobStatus withTagAndComplete(Tag tag, UploadSessionFinishBatchResult uploadSessionFinishBatchResult) {
        UploadSessionFinishBatchJobStatus uploadSessionFinishBatchJobStatus = new UploadSessionFinishBatchJobStatus();
        uploadSessionFinishBatchJobStatus._tag = tag;
        uploadSessionFinishBatchJobStatus.completeValue = uploadSessionFinishBatchResult;
        return uploadSessionFinishBatchJobStatus;
    }

    public boolean equals(Object obj) {
        UploadSessionFinishBatchResult uploadSessionFinishBatchResult;
        UploadSessionFinishBatchResult uploadSessionFinishBatchResult2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UploadSessionFinishBatchJobStatus)) {
            UploadSessionFinishBatchJobStatus uploadSessionFinishBatchJobStatus = (UploadSessionFinishBatchJobStatus) obj;
            Tag tag = this._tag;
            if (tag == uploadSessionFinishBatchJobStatus._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadSessionFinishBatchJobStatus$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2 && ((uploadSessionFinishBatchResult = this.completeValue) == (uploadSessionFinishBatchResult2 = uploadSessionFinishBatchJobStatus.completeValue) || uploadSessionFinishBatchResult.equals(uploadSessionFinishBatchResult2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public UploadSessionFinishBatchResult getCompleteValue() {
        Tag tag = this._tag;
        if (tag == Tag.COMPLETE) {
            return this.completeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.COMPLETE, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.completeValue});
    }

    public boolean isComplete() {
        return this._tag == Tag.COMPLETE;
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
