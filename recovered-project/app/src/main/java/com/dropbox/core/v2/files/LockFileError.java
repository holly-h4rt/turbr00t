package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LockConflictError;
import com.dropbox.core.v2.files.LookupError;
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
public final class LockFileError {
    private Tag _tag;
    private LockConflictError lockConflictValue;
    private LookupError pathLookupValue;
    public static final LockFileError TOO_MANY_WRITE_OPERATIONS = new LockFileError().withTag(Tag.TOO_MANY_WRITE_OPERATIONS);
    public static final LockFileError TOO_MANY_FILES = new LockFileError().withTag(Tag.TOO_MANY_FILES);
    public static final LockFileError NO_WRITE_PERMISSION = new LockFileError().withTag(Tag.NO_WRITE_PERMISSION);
    public static final LockFileError CANNOT_BE_LOCKED = new LockFileError().withTag(Tag.CANNOT_BE_LOCKED);
    public static final LockFileError FILE_NOT_SHARED = new LockFileError().withTag(Tag.FILE_NOT_SHARED);
    public static final LockFileError INTERNAL_ERROR = new LockFileError().withTag(Tag.INTERNAL_ERROR);
    public static final LockFileError OTHER = new LockFileError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.LockFileError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag = iArr;
            try {
                iArr[Tag.PATH_LOOKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[Tag.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[Tag.TOO_MANY_FILES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[Tag.NO_WRITE_PERMISSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[Tag.CANNOT_BE_LOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[Tag.FILE_NOT_SHARED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[Tag.LOCK_CONFLICT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[Tag.INTERNAL_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[Tag.OTHER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LockFileError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LockFileError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            LockFileError lockConflict;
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
            if ("path_lookup".equals(readTag)) {
                StoneSerializer.expectField("path_lookup", f61Var);
                lockConflict = LockFileError.pathLookup(LookupError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                lockConflict = "too_many_write_operations".equals(readTag) ? LockFileError.TOO_MANY_WRITE_OPERATIONS : "too_many_files".equals(readTag) ? LockFileError.TOO_MANY_FILES : "no_write_permission".equals(readTag) ? LockFileError.NO_WRITE_PERMISSION : "cannot_be_locked".equals(readTag) ? LockFileError.CANNOT_BE_LOCKED : "file_not_shared".equals(readTag) ? LockFileError.FILE_NOT_SHARED : "lock_conflict".equals(readTag) ? LockFileError.lockConflict(LockConflictError.Serializer.INSTANCE.deserialize(f61Var, true)) : "internal_error".equals(readTag) ? LockFileError.INTERNAL_ERROR : LockFileError.OTHER;
            }
            if (z) {
                return lockConflict;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return lockConflict;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LockFileError lockFileError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[lockFileError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("path_lookup", w51Var);
                    w51Var.mo5803("path_lookup");
                    LookupError.Serializer.INSTANCE.serialize(lockFileError.pathLookupValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    str = "too_many_write_operations";
                    break;
                case 3:
                    str = "too_many_files";
                    break;
                case 4:
                    str = "no_write_permission";
                    break;
                case 5:
                    str = "cannot_be_locked";
                    break;
                case 6:
                    str = "file_not_shared";
                    break;
                case 7:
                    w51Var.mo5816();
                    writeTag("lock_conflict", w51Var);
                    LockConflictError.Serializer.INSTANCE.serialize(lockFileError.lockConflictValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                case 8:
                    str = "internal_error";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH_LOOKUP,
        TOO_MANY_WRITE_OPERATIONS,
        TOO_MANY_FILES,
        NO_WRITE_PERMISSION,
        CANNOT_BE_LOCKED,
        FILE_NOT_SHARED,
        LOCK_CONFLICT,
        INTERNAL_ERROR,
        OTHER
    }

    private LockFileError() {
    }

    public static LockFileError lockConflict(LockConflictError lockConflictError) {
        if (lockConflictError != null) {
            return new LockFileError().withTagAndLockConflict(Tag.LOCK_CONFLICT, lockConflictError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static LockFileError pathLookup(LookupError lookupError) {
        if (lookupError != null) {
            return new LockFileError().withTagAndPathLookup(Tag.PATH_LOOKUP, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private LockFileError withTag(Tag tag) {
        LockFileError lockFileError = new LockFileError();
        lockFileError._tag = tag;
        return lockFileError;
    }

    private LockFileError withTagAndLockConflict(Tag tag, LockConflictError lockConflictError) {
        LockFileError lockFileError = new LockFileError();
        lockFileError._tag = tag;
        lockFileError.lockConflictValue = lockConflictError;
        return lockFileError;
    }

    private LockFileError withTagAndPathLookup(Tag tag, LookupError lookupError) {
        LockFileError lockFileError = new LockFileError();
        lockFileError._tag = tag;
        lockFileError.pathLookupValue = lookupError;
        return lockFileError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof LockFileError)) {
            LockFileError lockFileError = (LockFileError) obj;
            Tag tag = this._tag;
            if (tag == lockFileError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$LockFileError$Tag[tag.ordinal()]) {
                    case 1:
                        LookupError lookupError = this.pathLookupValue;
                        LookupError lookupError2 = lockFileError.pathLookupValue;
                        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                            return true;
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                        return true;
                    case 7:
                        LockConflictError lockConflictError = this.lockConflictValue;
                        LockConflictError lockConflictError2 = lockFileError.lockConflictValue;
                        if (lockConflictError == lockConflictError2 || lockConflictError.equals(lockConflictError2)) {
                            return true;
                        }
                        break;
                }
            }
        }
        return false;
    }

    public LockConflictError getLockConflictValue() {
        Tag tag = this._tag;
        if (tag == Tag.LOCK_CONFLICT) {
            return this.lockConflictValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.LOCK_CONFLICT, but was Tag.");
        return null;
    }

    public LookupError getPathLookupValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH_LOOKUP) {
            return this.pathLookupValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH_LOOKUP, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.pathLookupValue, this.lockConflictValue});
    }

    public boolean isCannotBeLocked() {
        return this._tag == Tag.CANNOT_BE_LOCKED;
    }

    public boolean isFileNotShared() {
        return this._tag == Tag.FILE_NOT_SHARED;
    }

    public boolean isInternalError() {
        return this._tag == Tag.INTERNAL_ERROR;
    }

    public boolean isLockConflict() {
        return this._tag == Tag.LOCK_CONFLICT;
    }

    public boolean isNoWritePermission() {
        return this._tag == Tag.NO_WRITE_PERMISSION;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPathLookup() {
        return this._tag == Tag.PATH_LOOKUP;
    }

    public boolean isTooManyFiles() {
        return this._tag == Tag.TOO_MANY_FILES;
    }

    public boolean isTooManyWriteOperations() {
        return this._tag == Tag.TOO_MANY_WRITE_OPERATIONS;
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
