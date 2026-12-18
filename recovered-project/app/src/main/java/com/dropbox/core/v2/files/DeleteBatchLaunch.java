package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.DeleteBatchResult;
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
public final class DeleteBatchLaunch {
    public static final DeleteBatchLaunch OTHER = new DeleteBatchLaunch().withTag(Tag.OTHER);
    private Tag _tag;
    private String asyncJobIdValue;
    private DeleteBatchResult completeValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.DeleteBatchLaunch$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$DeleteBatchLaunch$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$DeleteBatchLaunch$Tag = iArr;
            try {
                iArr[Tag.ASYNC_JOB_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteBatchLaunch$Tag[Tag.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteBatchLaunch$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DeleteBatchLaunch> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DeleteBatchLaunch deserialize(f61 f61Var) {
            String readTag;
            boolean z;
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
            DeleteBatchLaunch asyncJobId = "async_job_id".equals(readTag) ? DeleteBatchLaunch.asyncJobId((String) f30.m5273("async_job_id", f61Var, f61Var)) : "complete".equals(readTag) ? DeleteBatchLaunch.complete(DeleteBatchResult.Serializer.INSTANCE.deserialize(f61Var, true)) : DeleteBatchLaunch.OTHER;
            if (z) {
                return asyncJobId;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return asyncJobId;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DeleteBatchLaunch deleteBatchLaunch, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$DeleteBatchLaunch$Tag[deleteBatchLaunch.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("async_job_id", w51Var);
                w51Var.mo5803("async_job_id");
                StoneSerializers.string().serialize((StoneSerializer<String>) deleteBatchLaunch.asyncJobIdValue, w51Var);
            } else if (i2 != 2) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("complete", w51Var);
                DeleteBatchResult.Serializer.INSTANCE.serialize(deleteBatchLaunch.completeValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ASYNC_JOB_ID,
        COMPLETE,
        OTHER
    }

    private DeleteBatchLaunch() {
    }

    public static DeleteBatchLaunch asyncJobId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (str.length() >= 1) {
                return new DeleteBatchLaunch().withTagAndAsyncJobId(Tag.ASYNC_JOB_ID, str);
            }
            str2 = "String is shorter than 1";
        }
        jk.m6316(str2);
        return null;
    }

    public static DeleteBatchLaunch complete(DeleteBatchResult deleteBatchResult) {
        if (deleteBatchResult != null) {
            return new DeleteBatchLaunch().withTagAndComplete(Tag.COMPLETE, deleteBatchResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    private DeleteBatchLaunch withTag(Tag tag) {
        DeleteBatchLaunch deleteBatchLaunch = new DeleteBatchLaunch();
        deleteBatchLaunch._tag = tag;
        return deleteBatchLaunch;
    }

    private DeleteBatchLaunch withTagAndAsyncJobId(Tag tag, String str) {
        DeleteBatchLaunch deleteBatchLaunch = new DeleteBatchLaunch();
        deleteBatchLaunch._tag = tag;
        deleteBatchLaunch.asyncJobIdValue = str;
        return deleteBatchLaunch;
    }

    private DeleteBatchLaunch withTagAndComplete(Tag tag, DeleteBatchResult deleteBatchResult) {
        DeleteBatchLaunch deleteBatchLaunch = new DeleteBatchLaunch();
        deleteBatchLaunch._tag = tag;
        deleteBatchLaunch.completeValue = deleteBatchResult;
        return deleteBatchLaunch;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof DeleteBatchLaunch)) {
            DeleteBatchLaunch deleteBatchLaunch = (DeleteBatchLaunch) obj;
            Tag tag = this._tag;
            if (tag == deleteBatchLaunch._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$DeleteBatchLaunch$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.asyncJobIdValue;
                    String str2 = deleteBatchLaunch.asyncJobIdValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    DeleteBatchResult deleteBatchResult = this.completeValue;
                    DeleteBatchResult deleteBatchResult2 = deleteBatchLaunch.completeValue;
                    if (deleteBatchResult == deleteBatchResult2 || deleteBatchResult.equals(deleteBatchResult2)) {
                        return true;
                    }
                } else if (i2 == 3) {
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

    public DeleteBatchResult getCompleteValue() {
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
