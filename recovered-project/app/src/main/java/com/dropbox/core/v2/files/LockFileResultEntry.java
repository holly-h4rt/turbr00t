package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LockFileError;
import com.dropbox.core.v2.files.LockFileResult;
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
public final class LockFileResultEntry {
    private Tag _tag;
    private LockFileError failureValue;
    private LockFileResult successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.LockFileResultEntry$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$LockFileResultEntry$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$LockFileResultEntry$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$LockFileResultEntry$Tag[Tag.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LockFileResultEntry> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LockFileResultEntry deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            LockFileResultEntry failure;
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
                    failure = LockFileResultEntry.success(LockFileResult.Serializer.INSTANCE.deserialize(f61Var, true));
                } else if ("failure".equals(readTag)) {
                    StoneSerializer.expectField("failure", f61Var);
                    failure = LockFileResultEntry.failure(LockFileError.Serializer.INSTANCE.deserialize(f61Var));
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
        public void serialize(LockFileResultEntry lockFileResultEntry, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$LockFileResultEntry$Tag[lockFileResultEntry.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                LockFileResult.Serializer.INSTANCE.serialize(lockFileResultEntry.successValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    ab2.m3406(lockFileResultEntry.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag("failure", w51Var);
                w51Var.mo5803("failure");
                LockFileError.Serializer.INSTANCE.serialize(lockFileResultEntry.failureValue, w51Var);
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

    private LockFileResultEntry() {
    }

    public static LockFileResultEntry failure(LockFileError lockFileError) {
        if (lockFileError != null) {
            return new LockFileResultEntry().withTagAndFailure(Tag.FAILURE, lockFileError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static LockFileResultEntry success(LockFileResult lockFileResult) {
        if (lockFileResult != null) {
            return new LockFileResultEntry().withTagAndSuccess(Tag.SUCCESS, lockFileResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    private LockFileResultEntry withTag(Tag tag) {
        LockFileResultEntry lockFileResultEntry = new LockFileResultEntry();
        lockFileResultEntry._tag = tag;
        return lockFileResultEntry;
    }

    private LockFileResultEntry withTagAndFailure(Tag tag, LockFileError lockFileError) {
        LockFileResultEntry lockFileResultEntry = new LockFileResultEntry();
        lockFileResultEntry._tag = tag;
        lockFileResultEntry.failureValue = lockFileError;
        return lockFileResultEntry;
    }

    private LockFileResultEntry withTagAndSuccess(Tag tag, LockFileResult lockFileResult) {
        LockFileResultEntry lockFileResultEntry = new LockFileResultEntry();
        lockFileResultEntry._tag = tag;
        lockFileResultEntry.successValue = lockFileResult;
        return lockFileResultEntry;
    }

    public boolean equals(Object obj) {
        LockFileError lockFileError;
        LockFileError lockFileError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof LockFileResultEntry)) {
            LockFileResultEntry lockFileResultEntry = (LockFileResultEntry) obj;
            Tag tag = this._tag;
            if (tag == lockFileResultEntry._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$LockFileResultEntry$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LockFileResult lockFileResult = this.successValue;
                    LockFileResult lockFileResult2 = lockFileResultEntry.successValue;
                    if (lockFileResult == lockFileResult2 || lockFileResult.equals(lockFileResult2)) {
                        return true;
                    }
                } else if (i2 == 2 && ((lockFileError = this.failureValue) == (lockFileError2 = lockFileResultEntry.failureValue) || lockFileError.equals(lockFileError2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public LockFileError getFailureValue() {
        Tag tag = this._tag;
        if (tag == Tag.FAILURE) {
            return this.failureValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FAILURE, but was Tag.");
        return null;
    }

    public LockFileResult getSuccessValue() {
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
