package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.RelocationBatchV2Result;
import i.ab2;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class RelocationBatchV2Launch {
    private Tag _tag;
    private String asyncJobIdValue;
    private RelocationBatchV2Result completeValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.RelocationBatchV2Launch$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2Launch$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2Launch$Tag = iArr;
            try {
                iArr[Tag.ASYNC_JOB_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2Launch$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RelocationBatchV2Launch> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RelocationBatchV2Launch deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            RelocationBatchV2Launch complete;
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
                if ("async_job_id".equals(readTag)) {
                    complete = RelocationBatchV2Launch.asyncJobId((String) f30.m5273("async_job_id", f61Var, f61Var));
                } else if ("complete".equals(readTag)) {
                    complete = RelocationBatchV2Launch.complete(RelocationBatchV2Result.Serializer.INSTANCE.deserialize(f61Var, true));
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
        public void serialize(RelocationBatchV2Launch relocationBatchV2Launch, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2Launch$Tag[relocationBatchV2Launch.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("async_job_id", w51Var);
                w51Var.mo5803("async_job_id");
                StoneSerializers.string().serialize((StoneSerializer<String>) relocationBatchV2Launch.asyncJobIdValue, w51Var);
            } else if (i2 != 2) {
                ab2.m3406(relocationBatchV2Launch.tag(), "Unrecognized tag: ");
                return;
            } else {
                w51Var.mo5816();
                writeTag("complete", w51Var);
                RelocationBatchV2Result.Serializer.INSTANCE.serialize(relocationBatchV2Launch.completeValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ASYNC_JOB_ID,
        COMPLETE
    }

    private RelocationBatchV2Launch() {
    }

    public static RelocationBatchV2Launch asyncJobId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (str.length() >= 1) {
                return new RelocationBatchV2Launch().withTagAndAsyncJobId(Tag.ASYNC_JOB_ID, str);
            }
            str2 = "String is shorter than 1";
        }
        jk.m6316(str2);
        return null;
    }

    public static RelocationBatchV2Launch complete(RelocationBatchV2Result relocationBatchV2Result) {
        if (relocationBatchV2Result != null) {
            return new RelocationBatchV2Launch().withTagAndComplete(Tag.COMPLETE, relocationBatchV2Result);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RelocationBatchV2Launch withTag(Tag tag) {
        RelocationBatchV2Launch relocationBatchV2Launch = new RelocationBatchV2Launch();
        relocationBatchV2Launch._tag = tag;
        return relocationBatchV2Launch;
    }

    private RelocationBatchV2Launch withTagAndAsyncJobId(Tag tag, String str) {
        RelocationBatchV2Launch relocationBatchV2Launch = new RelocationBatchV2Launch();
        relocationBatchV2Launch._tag = tag;
        relocationBatchV2Launch.asyncJobIdValue = str;
        return relocationBatchV2Launch;
    }

    private RelocationBatchV2Launch withTagAndComplete(Tag tag, RelocationBatchV2Result relocationBatchV2Result) {
        RelocationBatchV2Launch relocationBatchV2Launch = new RelocationBatchV2Launch();
        relocationBatchV2Launch._tag = tag;
        relocationBatchV2Launch.completeValue = relocationBatchV2Result;
        return relocationBatchV2Launch;
    }

    public boolean equals(Object obj) {
        RelocationBatchV2Result relocationBatchV2Result;
        RelocationBatchV2Result relocationBatchV2Result2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RelocationBatchV2Launch)) {
            RelocationBatchV2Launch relocationBatchV2Launch = (RelocationBatchV2Launch) obj;
            Tag tag = this._tag;
            if (tag == relocationBatchV2Launch._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchV2Launch$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.asyncJobIdValue;
                    String str2 = relocationBatchV2Launch.asyncJobIdValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2 && ((relocationBatchV2Result = this.completeValue) == (relocationBatchV2Result2 = relocationBatchV2Launch.completeValue) || relocationBatchV2Result.equals(relocationBatchV2Result2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getAsyncJobIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.ASYNC_JOB_ID) {
            return this.asyncJobIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ASYNC_JOB_ID, but was Tag.");
        return null;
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.asyncJobIdValue, this.completeValue});
    }

    public boolean isAsyncJobId() {
        return this._tag == Tag.ASYNC_JOB_ID;
    }

    public boolean isComplete() {
        return this._tag == Tag.COMPLETE;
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
