package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.RelocationBatchV2Result;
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
public final class RelocationBatchV2JobStatus {
    public static final RelocationBatchV2JobStatus IN_PROGRESS = new RelocationBatchV2JobStatus().withTag(Tag.IN_PROGRESS);
    private Tag _tag;
    private RelocationBatchV2Result completeValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.RelocationBatchV2JobStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2JobStatus$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2JobStatus$Tag = iArr;
            try {
                iArr[Tag.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2JobStatus$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RelocationBatchV2JobStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RelocationBatchV2JobStatus deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            RelocationBatchV2JobStatus complete;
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
                    complete = RelocationBatchV2JobStatus.IN_PROGRESS;
                } else if ("complete".equals(readTag)) {
                    complete = RelocationBatchV2JobStatus.complete(RelocationBatchV2Result.Serializer.INSTANCE.deserialize(f61Var, true));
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
        public void serialize(RelocationBatchV2JobStatus relocationBatchV2JobStatus, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2JobStatus$Tag[relocationBatchV2JobStatus.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5811("in_progress");
                return;
            }
            if (i2 != 2) {
                ab2.m3406(relocationBatchV2JobStatus.tag(), "Unrecognized tag: ");
                return;
            }
            w51Var.mo5816();
            writeTag("complete", w51Var);
            RelocationBatchV2Result.Serializer.INSTANCE.serialize(relocationBatchV2JobStatus.completeValue, w51Var, true);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        IN_PROGRESS,
        COMPLETE
    }

    private RelocationBatchV2JobStatus() {
    }

    public static RelocationBatchV2JobStatus complete(RelocationBatchV2Result relocationBatchV2Result) {
        if (relocationBatchV2Result != null) {
            return new RelocationBatchV2JobStatus().withTagAndComplete(Tag.COMPLETE, relocationBatchV2Result);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RelocationBatchV2JobStatus withTag(Tag tag) {
        RelocationBatchV2JobStatus relocationBatchV2JobStatus = new RelocationBatchV2JobStatus();
        relocationBatchV2JobStatus._tag = tag;
        return relocationBatchV2JobStatus;
    }

    private RelocationBatchV2JobStatus withTagAndComplete(Tag tag, RelocationBatchV2Result relocationBatchV2Result) {
        RelocationBatchV2JobStatus relocationBatchV2JobStatus = new RelocationBatchV2JobStatus();
        relocationBatchV2JobStatus._tag = tag;
        relocationBatchV2JobStatus.completeValue = relocationBatchV2Result;
        return relocationBatchV2JobStatus;
    }

    public boolean equals(Object obj) {
        RelocationBatchV2Result relocationBatchV2Result;
        RelocationBatchV2Result relocationBatchV2Result2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RelocationBatchV2JobStatus)) {
            RelocationBatchV2JobStatus relocationBatchV2JobStatus = (RelocationBatchV2JobStatus) obj;
            Tag tag = this._tag;
            if (tag == relocationBatchV2JobStatus._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2JobStatus$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2 && ((relocationBatchV2Result = this.completeValue) == (relocationBatchV2Result2 = relocationBatchV2JobStatus.completeValue) || relocationBatchV2Result.equals(relocationBatchV2Result2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public RelocationBatchV2Result getCompleteValue() {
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
