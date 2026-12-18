package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.DeleteBatchResultData;
import com.dropbox.core.v2.files.DeleteError;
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
public final class DeleteBatchResultEntry {
    private Tag _tag;
    private DeleteError failureValue;
    private DeleteBatchResultData successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.DeleteBatchResultEntry$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$DeleteBatchResultEntry$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$DeleteBatchResultEntry$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteBatchResultEntry$Tag[Tag.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DeleteBatchResultEntry> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DeleteBatchResultEntry deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            DeleteBatchResultEntry failure;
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
                    failure = DeleteBatchResultEntry.success(DeleteBatchResultData.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("failure".equals(readTag)) {
                    StoneSerializer.expectField("failure", f61Var);
                    failure = DeleteBatchResultEntry.failure(DeleteError.Serializer.INSTANCE.deserialize(f61Var));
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
        public void serialize(DeleteBatchResultEntry deleteBatchResultEntry, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$DeleteBatchResultEntry$Tag[deleteBatchResultEntry.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                DeleteBatchResultData.Serializer.INSTANCE.serialize(deleteBatchResultEntry.successValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    ab2.m3406(deleteBatchResultEntry.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("failure", w51Var);
                w51Var.mo5803("failure");
                DeleteError.Serializer.INSTANCE.serialize(deleteBatchResultEntry.failureValue, w51Var);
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

    private DeleteBatchResultEntry() {
    }

    public static DeleteBatchResultEntry failure(DeleteError deleteError) {
        if (deleteError != null) {
            return new DeleteBatchResultEntry().withTagAndFailure(Tag.FAILURE, deleteError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static DeleteBatchResultEntry success(DeleteBatchResultData deleteBatchResultData) {
        if (deleteBatchResultData != null) {
            return new DeleteBatchResultEntry().withTagAndSuccess(Tag.SUCCESS, deleteBatchResultData);
        }
        jk.m6316("Value is null");
        return null;
    }

    private DeleteBatchResultEntry withTag(Tag tag) {
        DeleteBatchResultEntry deleteBatchResultEntry = new DeleteBatchResultEntry();
        deleteBatchResultEntry._tag = tag;
        return deleteBatchResultEntry;
    }

    private DeleteBatchResultEntry withTagAndFailure(Tag tag, DeleteError deleteError) {
        DeleteBatchResultEntry deleteBatchResultEntry = new DeleteBatchResultEntry();
        deleteBatchResultEntry._tag = tag;
        deleteBatchResultEntry.failureValue = deleteError;
        return deleteBatchResultEntry;
    }

    private DeleteBatchResultEntry withTagAndSuccess(Tag tag, DeleteBatchResultData deleteBatchResultData) {
        DeleteBatchResultEntry deleteBatchResultEntry = new DeleteBatchResultEntry();
        deleteBatchResultEntry._tag = tag;
        deleteBatchResultEntry.successValue = deleteBatchResultData;
        return deleteBatchResultEntry;
    }

    public boolean equals(Object obj) {
        DeleteError deleteError;
        DeleteError deleteError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof DeleteBatchResultEntry)) {
            DeleteBatchResultEntry deleteBatchResultEntry = (DeleteBatchResultEntry) obj;
            Tag tag = this._tag;
            if (tag == deleteBatchResultEntry._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$DeleteBatchResultEntry$Tag[tag.ordinal()];
                if (i2 == 1) {
                    DeleteBatchResultData deleteBatchResultData = this.successValue;
                    DeleteBatchResultData deleteBatchResultData2 = deleteBatchResultEntry.successValue;
                    if (deleteBatchResultData == deleteBatchResultData2 || deleteBatchResultData.equals(deleteBatchResultData2)) {
                        return true;
                    }
                } else if (i2 == 2 && ((deleteError = this.failureValue) == (deleteError2 = deleteBatchResultEntry.failureValue) || deleteError.equals(deleteError2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public DeleteError getFailureValue() {
        Tag tag = this._tag;
        if (tag == Tag.FAILURE) {
            return this.failureValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FAILURE, but was Tag.");
        return null;
    }

    public DeleteBatchResultData getSuccessValue() {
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
