package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.CreateFolderEntryError;
import com.dropbox.core.v2.files.CreateFolderEntryResult;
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
public final class CreateFolderBatchResultEntry {
    private Tag _tag;
    private CreateFolderEntryError failureValue;
    private CreateFolderEntryResult successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.CreateFolderBatchResultEntry$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$CreateFolderBatchResultEntry$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$CreateFolderBatchResultEntry$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$CreateFolderBatchResultEntry$Tag[Tag.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<CreateFolderBatchResultEntry> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public CreateFolderBatchResultEntry deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            CreateFolderBatchResultEntry failure;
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
                    failure = CreateFolderBatchResultEntry.success(CreateFolderEntryResult.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("failure".equals(readTag)) {
                    StoneSerializer.expectField("failure", f61Var);
                    failure = CreateFolderBatchResultEntry.failure(CreateFolderEntryError.Serializer.INSTANCE.deserialize(f61Var));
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
        public void serialize(CreateFolderBatchResultEntry createFolderBatchResultEntry, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$CreateFolderBatchResultEntry$Tag[createFolderBatchResultEntry.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                CreateFolderEntryResult.Serializer.INSTANCE.serialize(createFolderBatchResultEntry.successValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    ab2.m3406(createFolderBatchResultEntry.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("failure", w51Var);
                w51Var.mo5803("failure");
                CreateFolderEntryError.Serializer.INSTANCE.serialize(createFolderBatchResultEntry.failureValue, w51Var);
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

    private CreateFolderBatchResultEntry() {
    }

    public static CreateFolderBatchResultEntry failure(CreateFolderEntryError createFolderEntryError) {
        if (createFolderEntryError != null) {
            return new CreateFolderBatchResultEntry().withTagAndFailure(Tag.FAILURE, createFolderEntryError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static CreateFolderBatchResultEntry success(CreateFolderEntryResult createFolderEntryResult) {
        if (createFolderEntryResult != null) {
            return new CreateFolderBatchResultEntry().withTagAndSuccess(Tag.SUCCESS, createFolderEntryResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    private CreateFolderBatchResultEntry withTag(Tag tag) {
        CreateFolderBatchResultEntry createFolderBatchResultEntry = new CreateFolderBatchResultEntry();
        createFolderBatchResultEntry._tag = tag;
        return createFolderBatchResultEntry;
    }

    private CreateFolderBatchResultEntry withTagAndFailure(Tag tag, CreateFolderEntryError createFolderEntryError) {
        CreateFolderBatchResultEntry createFolderBatchResultEntry = new CreateFolderBatchResultEntry();
        createFolderBatchResultEntry._tag = tag;
        createFolderBatchResultEntry.failureValue = createFolderEntryError;
        return createFolderBatchResultEntry;
    }

    private CreateFolderBatchResultEntry withTagAndSuccess(Tag tag, CreateFolderEntryResult createFolderEntryResult) {
        CreateFolderBatchResultEntry createFolderBatchResultEntry = new CreateFolderBatchResultEntry();
        createFolderBatchResultEntry._tag = tag;
        createFolderBatchResultEntry.successValue = createFolderEntryResult;
        return createFolderBatchResultEntry;
    }

    public boolean equals(Object obj) {
        CreateFolderEntryError createFolderEntryError;
        CreateFolderEntryError createFolderEntryError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof CreateFolderBatchResultEntry)) {
            CreateFolderBatchResultEntry createFolderBatchResultEntry = (CreateFolderBatchResultEntry) obj;
            Tag tag = this._tag;
            if (tag == createFolderBatchResultEntry._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$CreateFolderBatchResultEntry$Tag[tag.ordinal()];
                if (i2 == 1) {
                    CreateFolderEntryResult createFolderEntryResult = this.successValue;
                    CreateFolderEntryResult createFolderEntryResult2 = createFolderBatchResultEntry.successValue;
                    if (createFolderEntryResult == createFolderEntryResult2 || createFolderEntryResult.equals(createFolderEntryResult2)) {
                        return true;
                    }
                } else if (i2 == 2 && ((createFolderEntryError = this.failureValue) == (createFolderEntryError2 = createFolderBatchResultEntry.failureValue) || createFolderEntryError.equals(createFolderEntryError2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public CreateFolderEntryError getFailureValue() {
        Tag tag = this._tag;
        if (tag == Tag.FAILURE) {
            return this.failureValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FAILURE, but was Tag.");
        return null;
    }

    public CreateFolderEntryResult getSuccessValue() {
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
