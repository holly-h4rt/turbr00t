package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.JobError;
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
public final class JobStatus {
    private Tag _tag;
    private JobError failedValue;
    public static final JobStatus IN_PROGRESS = new JobStatus().withTag(Tag.IN_PROGRESS);
    public static final JobStatus COMPLETE = new JobStatus().withTag(Tag.COMPLETE);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.JobStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$JobStatus$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$JobStatus$Tag = iArr;
            try {
                iArr[Tag.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$JobStatus$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$JobStatus$Tag[Tag.FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<JobStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public JobStatus deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            JobStatus failed;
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
                    failed = JobStatus.IN_PROGRESS;
                } else if ("complete".equals(readTag)) {
                    failed = JobStatus.COMPLETE;
                } else if ("failed".equals(readTag)) {
                    StoneSerializer.expectField("failed", f61Var);
                    failed = JobStatus.failed(JobError.Serializer.INSTANCE.deserialize(f61Var));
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
        public void serialize(JobStatus jobStatus, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$JobStatus$Tag[jobStatus.tag().ordinal()];
            if (i2 == 1) {
                str = "in_progress";
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        ab2.m3406(jobStatus.tag(), "Unrecognized tag: ");
                        return;
                    }
                    w51Var.mo5816();
                    writeTag("failed", w51Var);
                    w51Var.mo5803("failed");
                    JobError.Serializer.INSTANCE.serialize(jobStatus.failedValue, w51Var);
                    w51Var.mo5798();
                    return;
                }
                str = "complete";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        IN_PROGRESS,
        COMPLETE,
        FAILED
    }

    private JobStatus() {
    }

    public static JobStatus failed(JobError jobError) {
        if (jobError != null) {
            return new JobStatus().withTagAndFailed(Tag.FAILED, jobError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private JobStatus withTag(Tag tag) {
        JobStatus jobStatus = new JobStatus();
        jobStatus._tag = tag;
        return jobStatus;
    }

    private JobStatus withTagAndFailed(Tag tag, JobError jobError) {
        JobStatus jobStatus = new JobStatus();
        jobStatus._tag = tag;
        jobStatus.failedValue = jobError;
        return jobStatus;
    }

    public boolean equals(Object obj) {
        JobError jobError;
        JobError jobError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof JobStatus)) {
            JobStatus jobStatus = (JobStatus) obj;
            Tag tag = this._tag;
            if (tag == jobStatus._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$JobStatus$Tag[tag.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    return true;
                }
                if (i2 == 3 && ((jobError = this.failedValue) == (jobError2 = jobStatus.failedValue) || jobError.equals(jobError2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public JobError getFailedValue() {
        Tag tag = this._tag;
        if (tag == Tag.FAILED) {
            return this.failedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FAILED, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.failedValue});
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
