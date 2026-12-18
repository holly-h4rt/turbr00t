package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LookupError;
import com.dropbox.core.v2.files.MoveIntoFamilyError;
import com.dropbox.core.v2.files.MoveIntoVaultError;
import com.dropbox.core.v2.files.WriteError;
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
public final class RelocationBatchError {
    private Tag _tag;
    private MoveIntoFamilyError cantMoveIntoFamilyValue;
    private MoveIntoVaultError cantMoveIntoVaultValue;
    private LookupError fromLookupValue;
    private WriteError fromWriteValue;
    private WriteError toValue;
    public static final RelocationBatchError CANT_COPY_SHARED_FOLDER = new RelocationBatchError().withTag(Tag.CANT_COPY_SHARED_FOLDER);
    public static final RelocationBatchError CANT_NEST_SHARED_FOLDER = new RelocationBatchError().withTag(Tag.CANT_NEST_SHARED_FOLDER);
    public static final RelocationBatchError CANT_MOVE_FOLDER_INTO_ITSELF = new RelocationBatchError().withTag(Tag.CANT_MOVE_FOLDER_INTO_ITSELF);
    public static final RelocationBatchError TOO_MANY_FILES = new RelocationBatchError().withTag(Tag.TOO_MANY_FILES);
    public static final RelocationBatchError DUPLICATED_OR_NESTED_PATHS = new RelocationBatchError().withTag(Tag.DUPLICATED_OR_NESTED_PATHS);
    public static final RelocationBatchError CANT_TRANSFER_OWNERSHIP = new RelocationBatchError().withTag(Tag.CANT_TRANSFER_OWNERSHIP);
    public static final RelocationBatchError INSUFFICIENT_QUOTA = new RelocationBatchError().withTag(Tag.INSUFFICIENT_QUOTA);
    public static final RelocationBatchError INTERNAL_ERROR = new RelocationBatchError().withTag(Tag.INTERNAL_ERROR);
    public static final RelocationBatchError CANT_MOVE_SHARED_FOLDER = new RelocationBatchError().withTag(Tag.CANT_MOVE_SHARED_FOLDER);
    public static final RelocationBatchError OTHER = new RelocationBatchError().withTag(Tag.OTHER);
    public static final RelocationBatchError TOO_MANY_WRITE_OPERATIONS = new RelocationBatchError().withTag(Tag.TOO_MANY_WRITE_OPERATIONS);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.RelocationBatchError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag = iArr;
            try {
                iArr[Tag.FROM_LOOKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.FROM_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.TO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.CANT_COPY_SHARED_FOLDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.CANT_NEST_SHARED_FOLDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.CANT_MOVE_FOLDER_INTO_ITSELF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.TOO_MANY_FILES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.DUPLICATED_OR_NESTED_PATHS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.CANT_TRANSFER_OWNERSHIP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.INSUFFICIENT_QUOTA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.INTERNAL_ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.CANT_MOVE_SHARED_FOLDER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.CANT_MOVE_INTO_VAULT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.CANT_MOVE_INTO_FAMILY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.OTHER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[Tag.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RelocationBatchError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RelocationBatchError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            RelocationBatchError relocationBatchError;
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
                if ("from_lookup".equals(readTag)) {
                    StoneSerializer.expectField("from_lookup", f61Var);
                    relocationBatchError = RelocationBatchError.fromLookup(LookupError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("from_write".equals(readTag)) {
                    StoneSerializer.expectField("from_write", f61Var);
                    relocationBatchError = RelocationBatchError.fromWrite(WriteError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("to".equals(readTag)) {
                    StoneSerializer.expectField("to", f61Var);
                    relocationBatchError = RelocationBatchError.to(WriteError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("cant_copy_shared_folder".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.CANT_COPY_SHARED_FOLDER;
                } else if ("cant_nest_shared_folder".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.CANT_NEST_SHARED_FOLDER;
                } else if ("cant_move_folder_into_itself".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.CANT_MOVE_FOLDER_INTO_ITSELF;
                } else if ("too_many_files".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.TOO_MANY_FILES;
                } else if ("duplicated_or_nested_paths".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.DUPLICATED_OR_NESTED_PATHS;
                } else if ("cant_transfer_ownership".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.CANT_TRANSFER_OWNERSHIP;
                } else if ("insufficient_quota".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.INSUFFICIENT_QUOTA;
                } else if ("internal_error".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.INTERNAL_ERROR;
                } else if ("cant_move_shared_folder".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.CANT_MOVE_SHARED_FOLDER;
                } else if ("cant_move_into_vault".equals(readTag)) {
                    StoneSerializer.expectField("cant_move_into_vault", f61Var);
                    relocationBatchError = RelocationBatchError.cantMoveIntoVault(MoveIntoVaultError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("cant_move_into_family".equals(readTag)) {
                    StoneSerializer.expectField("cant_move_into_family", f61Var);
                    relocationBatchError = RelocationBatchError.cantMoveIntoFamily(MoveIntoFamilyError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("other".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.OTHER;
                } else if ("too_many_write_operations".equals(readTag)) {
                    relocationBatchError = RelocationBatchError.TOO_MANY_WRITE_OPERATIONS;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return relocationBatchError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return relocationBatchError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RelocationBatchError relocationBatchError, w51 w51Var) {
            WriteError.Serializer serializer;
            WriteError writeError;
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[relocationBatchError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("from_lookup", w51Var);
                    w51Var.mo5803("from_lookup");
                    LookupError.Serializer.INSTANCE.serialize(relocationBatchError.fromLookupValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("from_write", w51Var);
                    w51Var.mo5803("from_write");
                    serializer = WriteError.Serializer.INSTANCE;
                    writeError = relocationBatchError.fromWriteValue;
                    serializer.serialize(writeError, w51Var);
                    w51Var.mo5798();
                    return;
                case 3:
                    w51Var.mo5816();
                    writeTag("to", w51Var);
                    w51Var.mo5803("to");
                    serializer = WriteError.Serializer.INSTANCE;
                    writeError = relocationBatchError.toValue;
                    serializer.serialize(writeError, w51Var);
                    w51Var.mo5798();
                    return;
                case 4:
                    str = "cant_copy_shared_folder";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "cant_nest_shared_folder";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "cant_move_folder_into_itself";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "too_many_files";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "duplicated_or_nested_paths";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "cant_transfer_ownership";
                    w51Var.mo5811(str);
                    return;
                case 10:
                    str = "insufficient_quota";
                    w51Var.mo5811(str);
                    return;
                case 11:
                    str = "internal_error";
                    w51Var.mo5811(str);
                    return;
                case 12:
                    str = "cant_move_shared_folder";
                    w51Var.mo5811(str);
                    return;
                case 13:
                    w51Var.mo5816();
                    writeTag("cant_move_into_vault", w51Var);
                    w51Var.mo5803("cant_move_into_vault");
                    MoveIntoVaultError.Serializer.INSTANCE.serialize(relocationBatchError.cantMoveIntoVaultValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 14:
                    w51Var.mo5816();
                    writeTag("cant_move_into_family", w51Var);
                    w51Var.mo5803("cant_move_into_family");
                    MoveIntoFamilyError.Serializer.INSTANCE.serialize(relocationBatchError.cantMoveIntoFamilyValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 15:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 16:
                    str = "too_many_write_operations";
                    w51Var.mo5811(str);
                    return;
                default:
                    ab2.m3406(relocationBatchError.tag(), "Unrecognized tag: ");
                    return;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        FROM_LOOKUP,
        FROM_WRITE,
        TO,
        CANT_COPY_SHARED_FOLDER,
        CANT_NEST_SHARED_FOLDER,
        CANT_MOVE_FOLDER_INTO_ITSELF,
        TOO_MANY_FILES,
        DUPLICATED_OR_NESTED_PATHS,
        CANT_TRANSFER_OWNERSHIP,
        INSUFFICIENT_QUOTA,
        INTERNAL_ERROR,
        CANT_MOVE_SHARED_FOLDER,
        CANT_MOVE_INTO_VAULT,
        CANT_MOVE_INTO_FAMILY,
        OTHER,
        TOO_MANY_WRITE_OPERATIONS
    }

    private RelocationBatchError() {
    }

    public static RelocationBatchError cantMoveIntoFamily(MoveIntoFamilyError moveIntoFamilyError) {
        if (moveIntoFamilyError != null) {
            return new RelocationBatchError().withTagAndCantMoveIntoFamily(Tag.CANT_MOVE_INTO_FAMILY, moveIntoFamilyError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationBatchError cantMoveIntoVault(MoveIntoVaultError moveIntoVaultError) {
        if (moveIntoVaultError != null) {
            return new RelocationBatchError().withTagAndCantMoveIntoVault(Tag.CANT_MOVE_INTO_VAULT, moveIntoVaultError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationBatchError fromLookup(LookupError lookupError) {
        if (lookupError != null) {
            return new RelocationBatchError().withTagAndFromLookup(Tag.FROM_LOOKUP, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationBatchError fromWrite(WriteError writeError) {
        if (writeError != null) {
            return new RelocationBatchError().withTagAndFromWrite(Tag.FROM_WRITE, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationBatchError to(WriteError writeError) {
        if (writeError != null) {
            return new RelocationBatchError().withTagAndTo(Tag.TO, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RelocationBatchError withTag(Tag tag) {
        RelocationBatchError relocationBatchError = new RelocationBatchError();
        relocationBatchError._tag = tag;
        return relocationBatchError;
    }

    private RelocationBatchError withTagAndCantMoveIntoFamily(Tag tag, MoveIntoFamilyError moveIntoFamilyError) {
        RelocationBatchError relocationBatchError = new RelocationBatchError();
        relocationBatchError._tag = tag;
        relocationBatchError.cantMoveIntoFamilyValue = moveIntoFamilyError;
        return relocationBatchError;
    }

    private RelocationBatchError withTagAndCantMoveIntoVault(Tag tag, MoveIntoVaultError moveIntoVaultError) {
        RelocationBatchError relocationBatchError = new RelocationBatchError();
        relocationBatchError._tag = tag;
        relocationBatchError.cantMoveIntoVaultValue = moveIntoVaultError;
        return relocationBatchError;
    }

    private RelocationBatchError withTagAndFromLookup(Tag tag, LookupError lookupError) {
        RelocationBatchError relocationBatchError = new RelocationBatchError();
        relocationBatchError._tag = tag;
        relocationBatchError.fromLookupValue = lookupError;
        return relocationBatchError;
    }

    private RelocationBatchError withTagAndFromWrite(Tag tag, WriteError writeError) {
        RelocationBatchError relocationBatchError = new RelocationBatchError();
        relocationBatchError._tag = tag;
        relocationBatchError.fromWriteValue = writeError;
        return relocationBatchError;
    }

    private RelocationBatchError withTagAndTo(Tag tag, WriteError writeError) {
        RelocationBatchError relocationBatchError = new RelocationBatchError();
        relocationBatchError._tag = tag;
        relocationBatchError.toValue = writeError;
        return relocationBatchError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RelocationBatchError)) {
            RelocationBatchError relocationBatchError = (RelocationBatchError) obj;
            Tag tag = this._tag;
            if (tag == relocationBatchError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchError$Tag[tag.ordinal()]) {
                    case 1:
                        LookupError lookupError = this.fromLookupValue;
                        LookupError lookupError2 = relocationBatchError.fromLookupValue;
                        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                            return true;
                        }
                        break;
                    case 2:
                        WriteError writeError = this.fromWriteValue;
                        WriteError writeError2 = relocationBatchError.fromWriteValue;
                        if (writeError == writeError2 || writeError.equals(writeError2)) {
                            return true;
                        }
                        break;
                    case 3:
                        WriteError writeError3 = this.toValue;
                        WriteError writeError4 = relocationBatchError.toValue;
                        if (writeError3 == writeError4 || writeError3.equals(writeError4)) {
                            return true;
                        }
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 15:
                    case 16:
                        return true;
                    case 13:
                        MoveIntoVaultError moveIntoVaultError = this.cantMoveIntoVaultValue;
                        MoveIntoVaultError moveIntoVaultError2 = relocationBatchError.cantMoveIntoVaultValue;
                        if (moveIntoVaultError == moveIntoVaultError2 || moveIntoVaultError.equals(moveIntoVaultError2)) {
                            return true;
                        }
                        break;
                    case 14:
                        MoveIntoFamilyError moveIntoFamilyError = this.cantMoveIntoFamilyValue;
                        MoveIntoFamilyError moveIntoFamilyError2 = relocationBatchError.cantMoveIntoFamilyValue;
                        if (moveIntoFamilyError == moveIntoFamilyError2 || moveIntoFamilyError.equals(moveIntoFamilyError2)) {
                            return true;
                        }
                        break;
                }
            }
        }
        return false;
    }

    public MoveIntoFamilyError getCantMoveIntoFamilyValue() {
        Tag tag = this._tag;
        if (tag == Tag.CANT_MOVE_INTO_FAMILY) {
            return this.cantMoveIntoFamilyValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.CANT_MOVE_INTO_FAMILY, but was Tag.");
        return null;
    }

    public MoveIntoVaultError getCantMoveIntoVaultValue() {
        Tag tag = this._tag;
        if (tag == Tag.CANT_MOVE_INTO_VAULT) {
            return this.cantMoveIntoVaultValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.CANT_MOVE_INTO_VAULT, but was Tag.");
        return null;
    }

    public LookupError getFromLookupValue() {
        Tag tag = this._tag;
        if (tag == Tag.FROM_LOOKUP) {
            return this.fromLookupValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FROM_LOOKUP, but was Tag.");
        return null;
    }

    public WriteError getFromWriteValue() {
        Tag tag = this._tag;
        if (tag == Tag.FROM_WRITE) {
            return this.fromWriteValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FROM_WRITE, but was Tag.");
        return null;
    }

    public WriteError getToValue() {
        Tag tag = this._tag;
        if (tag == Tag.TO) {
            return this.toValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TO, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.fromLookupValue, this.fromWriteValue, this.toValue, this.cantMoveIntoVaultValue, this.cantMoveIntoFamilyValue});
    }

    public boolean isCantCopySharedFolder() {
        return this._tag == Tag.CANT_COPY_SHARED_FOLDER;
    }

    public boolean isCantMoveFolderIntoItself() {
        return this._tag == Tag.CANT_MOVE_FOLDER_INTO_ITSELF;
    }

    public boolean isCantMoveIntoFamily() {
        return this._tag == Tag.CANT_MOVE_INTO_FAMILY;
    }

    public boolean isCantMoveIntoVault() {
        return this._tag == Tag.CANT_MOVE_INTO_VAULT;
    }

    public boolean isCantMoveSharedFolder() {
        return this._tag == Tag.CANT_MOVE_SHARED_FOLDER;
    }

    public boolean isCantNestSharedFolder() {
        return this._tag == Tag.CANT_NEST_SHARED_FOLDER;
    }

    public boolean isCantTransferOwnership() {
        return this._tag == Tag.CANT_TRANSFER_OWNERSHIP;
    }

    public boolean isDuplicatedOrNestedPaths() {
        return this._tag == Tag.DUPLICATED_OR_NESTED_PATHS;
    }

    public boolean isFromLookup() {
        return this._tag == Tag.FROM_LOOKUP;
    }

    public boolean isFromWrite() {
        return this._tag == Tag.FROM_WRITE;
    }

    public boolean isInsufficientQuota() {
        return this._tag == Tag.INSUFFICIENT_QUOTA;
    }

    public boolean isInternalError() {
        return this._tag == Tag.INTERNAL_ERROR;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isTo() {
        return this._tag == Tag.TO;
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
