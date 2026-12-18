package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.WriteConflictError;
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
public final class WriteError {
    private Tag _tag;
    private WriteConflictError conflictValue;
    private String malformedPathValue;
    public static final WriteError NO_WRITE_PERMISSION = new WriteError().withTag(Tag.NO_WRITE_PERMISSION);
    public static final WriteError INSUFFICIENT_SPACE = new WriteError().withTag(Tag.INSUFFICIENT_SPACE);
    public static final WriteError DISALLOWED_NAME = new WriteError().withTag(Tag.DISALLOWED_NAME);
    public static final WriteError TEAM_FOLDER = new WriteError().withTag(Tag.TEAM_FOLDER);
    public static final WriteError OPERATION_SUPPRESSED = new WriteError().withTag(Tag.OPERATION_SUPPRESSED);
    public static final WriteError TOO_MANY_WRITE_OPERATIONS = new WriteError().withTag(Tag.TOO_MANY_WRITE_OPERATIONS);
    public static final WriteError OTHER = new WriteError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.WriteError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag = iArr;
            try {
                iArr[Tag.MALFORMED_PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[Tag.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[Tag.NO_WRITE_PERMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[Tag.INSUFFICIENT_SPACE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[Tag.DISALLOWED_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[Tag.TEAM_FOLDER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[Tag.OPERATION_SUPPRESSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[Tag.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[Tag.OTHER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<WriteError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public WriteError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            WriteError writeError;
            cu1 cu1Var = (cu1) f61Var;
            if (cu1Var.f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            WriteError writeError2 = null;
            String str = null;
            if (readTag != null) {
                if ("malformed_path".equals(readTag)) {
                    if (cu1Var.f3865 != o61.f10575) {
                        StoneSerializer.expectField("malformed_path", f61Var);
                        str = (String) StoneSerializers.nullable(StoneSerializers.string()).deserialize(f61Var);
                    }
                    writeError = str == null ? WriteError.malformedPath() : WriteError.malformedPath(str);
                } else if ("conflict".equals(readTag)) {
                    StoneSerializer.expectField("conflict", f61Var);
                    writeError = WriteError.conflict(WriteConflictError.Serializer.INSTANCE.deserialize(f61Var));
                } else {
                    writeError = "no_write_permission".equals(readTag) ? WriteError.NO_WRITE_PERMISSION : "insufficient_space".equals(readTag) ? WriteError.INSUFFICIENT_SPACE : "disallowed_name".equals(readTag) ? WriteError.DISALLOWED_NAME : "team_folder".equals(readTag) ? WriteError.TEAM_FOLDER : "operation_suppressed".equals(readTag) ? WriteError.OPERATION_SUPPRESSED : "too_many_write_operations".equals(readTag) ? WriteError.TOO_MANY_WRITE_OPERATIONS : WriteError.OTHER;
                }
                writeError2 = writeError;
                if (!z) {
                    StoneSerializer.skipFields(f61Var);
                    StoneSerializer.expectEndObject(f61Var);
                }
            } else {
                hb1.m5791("Required field missing: .tag", f61Var);
            }
            return writeError2;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(WriteError writeError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[writeError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("malformed_path", w51Var);
                    w51Var.mo5803("malformed_path");
                    StoneSerializers.nullable(StoneSerializers.string()).serialize((StoneSerializer) writeError.malformedPathValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("conflict", w51Var);
                    w51Var.mo5803("conflict");
                    WriteConflictError.Serializer.INSTANCE.serialize(writeError.conflictValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 3:
                    str = "no_write_permission";
                    break;
                case 4:
                    str = "insufficient_space";
                    break;
                case 5:
                    str = "disallowed_name";
                    break;
                case 6:
                    str = "team_folder";
                    break;
                case 7:
                    str = "operation_suppressed";
                    break;
                case 8:
                    str = "too_many_write_operations";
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
        MALFORMED_PATH,
        CONFLICT,
        NO_WRITE_PERMISSION,
        INSUFFICIENT_SPACE,
        DISALLOWED_NAME,
        TEAM_FOLDER,
        OPERATION_SUPPRESSED,
        TOO_MANY_WRITE_OPERATIONS,
        OTHER
    }

    private WriteError() {
    }

    public static WriteError conflict(WriteConflictError writeConflictError) {
        if (writeConflictError != null) {
            return new WriteError().withTagAndConflict(Tag.CONFLICT, writeConflictError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static WriteError malformedPath() {
        return malformedPath(null);
    }

    public static WriteError malformedPath(String str) {
        return new WriteError().withTagAndMalformedPath(Tag.MALFORMED_PATH, str);
    }

    private WriteError withTag(Tag tag) {
        WriteError writeError = new WriteError();
        writeError._tag = tag;
        return writeError;
    }

    private WriteError withTagAndConflict(Tag tag, WriteConflictError writeConflictError) {
        WriteError writeError = new WriteError();
        writeError._tag = tag;
        writeError.conflictValue = writeConflictError;
        return writeError;
    }

    private WriteError withTagAndMalformedPath(Tag tag, String str) {
        WriteError writeError = new WriteError();
        writeError._tag = tag;
        writeError.malformedPathValue = str;
        return writeError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof WriteError)) {
            WriteError writeError = (WriteError) obj;
            Tag tag = this._tag;
            if (tag == writeError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$WriteError$Tag[tag.ordinal()]) {
                    case 1:
                        String str = this.malformedPathValue;
                        String str2 = writeError.malformedPathValue;
                        if (str == str2) {
                            return true;
                        }
                        if (str != null && str.equals(str2)) {
                            return true;
                        }
                        break;
                    case 2:
                        WriteConflictError writeConflictError = this.conflictValue;
                        WriteConflictError writeConflictError2 = writeError.conflictValue;
                        if (writeConflictError == writeConflictError2 || writeConflictError.equals(writeConflictError2)) {
                            return true;
                        }
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        return true;
                }
            }
        }
        return false;
    }

    public WriteConflictError getConflictValue() {
        Tag tag = this._tag;
        if (tag == Tag.CONFLICT) {
            return this.conflictValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.CONFLICT, but was Tag.");
        return null;
    }

    public String getMalformedPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.MALFORMED_PATH) {
            return this.malformedPathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.MALFORMED_PATH, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.malformedPathValue, this.conflictValue});
    }

    public boolean isConflict() {
        return this._tag == Tag.CONFLICT;
    }

    public boolean isDisallowedName() {
        return this._tag == Tag.DISALLOWED_NAME;
    }

    public boolean isInsufficientSpace() {
        return this._tag == Tag.INSUFFICIENT_SPACE;
    }

    public boolean isMalformedPath() {
        return this._tag == Tag.MALFORMED_PATH;
    }

    public boolean isNoWritePermission() {
        return this._tag == Tag.NO_WRITE_PERMISSION;
    }

    public boolean isOperationSuppressed() {
        return this._tag == Tag.OPERATION_SUPPRESSED;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isTeamFolder() {
        return this._tag == Tag.TEAM_FOLDER;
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
