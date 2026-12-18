package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LookupError;
import com.dropbox.core.v2.files.MoveIntoFamilyError;
import com.dropbox.core.v2.files.MoveIntoVaultError;
import com.dropbox.core.v2.files.WriteError;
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
public final class RelocationError {
    private Tag _tag;
    private MoveIntoFamilyError cantMoveIntoFamilyValue;
    private MoveIntoVaultError cantMoveIntoVaultValue;
    private LookupError fromLookupValue;
    private WriteError fromWriteValue;
    private WriteError toValue;
    public static final RelocationError CANT_COPY_SHARED_FOLDER = new RelocationError().withTag(Tag.CANT_COPY_SHARED_FOLDER);
    public static final RelocationError CANT_NEST_SHARED_FOLDER = new RelocationError().withTag(Tag.CANT_NEST_SHARED_FOLDER);
    public static final RelocationError CANT_MOVE_FOLDER_INTO_ITSELF = new RelocationError().withTag(Tag.CANT_MOVE_FOLDER_INTO_ITSELF);
    public static final RelocationError TOO_MANY_FILES = new RelocationError().withTag(Tag.TOO_MANY_FILES);
    public static final RelocationError DUPLICATED_OR_NESTED_PATHS = new RelocationError().withTag(Tag.DUPLICATED_OR_NESTED_PATHS);
    public static final RelocationError CANT_TRANSFER_OWNERSHIP = new RelocationError().withTag(Tag.CANT_TRANSFER_OWNERSHIP);
    public static final RelocationError INSUFFICIENT_QUOTA = new RelocationError().withTag(Tag.INSUFFICIENT_QUOTA);
    public static final RelocationError INTERNAL_ERROR = new RelocationError().withTag(Tag.INTERNAL_ERROR);
    public static final RelocationError CANT_MOVE_SHARED_FOLDER = new RelocationError().withTag(Tag.CANT_MOVE_SHARED_FOLDER);
    public static final RelocationError OTHER = new RelocationError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.RelocationError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag = iArr;
            try {
                iArr[Tag.FROM_LOOKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.FROM_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.TO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.CANT_COPY_SHARED_FOLDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.CANT_NEST_SHARED_FOLDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.CANT_MOVE_FOLDER_INTO_ITSELF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.TOO_MANY_FILES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.DUPLICATED_OR_NESTED_PATHS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.CANT_TRANSFER_OWNERSHIP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.INSUFFICIENT_QUOTA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.INTERNAL_ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.CANT_MOVE_SHARED_FOLDER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.CANT_MOVE_INTO_VAULT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.CANT_MOVE_INTO_FAMILY.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[Tag.OTHER.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RelocationError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RelocationError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            RelocationError relocationError;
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
            if ("from_lookup".equals(readTag)) {
                StoneSerializer.expectField("from_lookup", f61Var);
                relocationError = RelocationError.fromLookup(LookupError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("from_write".equals(readTag)) {
                StoneSerializer.expectField("from_write", f61Var);
                relocationError = RelocationError.fromWrite(WriteError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("to".equals(readTag)) {
                StoneSerializer.expectField("to", f61Var);
                relocationError = RelocationError.to(WriteError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("cant_copy_shared_folder".equals(readTag)) {
                relocationError = RelocationError.CANT_COPY_SHARED_FOLDER;
            } else if ("cant_nest_shared_folder".equals(readTag)) {
                relocationError = RelocationError.CANT_NEST_SHARED_FOLDER;
            } else if ("cant_move_folder_into_itself".equals(readTag)) {
                relocationError = RelocationError.CANT_MOVE_FOLDER_INTO_ITSELF;
            } else if ("too_many_files".equals(readTag)) {
                relocationError = RelocationError.TOO_MANY_FILES;
            } else if ("duplicated_or_nested_paths".equals(readTag)) {
                relocationError = RelocationError.DUPLICATED_OR_NESTED_PATHS;
            } else if ("cant_transfer_ownership".equals(readTag)) {
                relocationError = RelocationError.CANT_TRANSFER_OWNERSHIP;
            } else if ("insufficient_quota".equals(readTag)) {
                relocationError = RelocationError.INSUFFICIENT_QUOTA;
            } else if ("internal_error".equals(readTag)) {
                relocationError = RelocationError.INTERNAL_ERROR;
            } else if ("cant_move_shared_folder".equals(readTag)) {
                relocationError = RelocationError.CANT_MOVE_SHARED_FOLDER;
            } else if ("cant_move_into_vault".equals(readTag)) {
                StoneSerializer.expectField("cant_move_into_vault", f61Var);
                relocationError = RelocationError.cantMoveIntoVault(MoveIntoVaultError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("cant_move_into_family".equals(readTag)) {
                StoneSerializer.expectField("cant_move_into_family", f61Var);
                relocationError = RelocationError.cantMoveIntoFamily(MoveIntoFamilyError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                relocationError = RelocationError.OTHER;
            }
            if (z) {
                return relocationError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return relocationError;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RelocationError relocationError, w51 w51Var) {
            WriteError.Serializer serializer;
            WriteError writeError;
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[relocationError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("from_lookup", w51Var);
                    w51Var.mo5803("from_lookup");
                    LookupError.Serializer.INSTANCE.serialize(relocationError.fromLookupValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("from_write", w51Var);
                    w51Var.mo5803("from_write");
                    serializer = WriteError.Serializer.INSTANCE;
                    writeError = relocationError.fromWriteValue;
                    serializer.serialize(writeError, w51Var);
                    w51Var.mo5798();
                    return;
                case 3:
                    w51Var.mo5816();
                    writeTag("to", w51Var);
                    w51Var.mo5803("to");
                    serializer = WriteError.Serializer.INSTANCE;
                    writeError = relocationError.toValue;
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
                    MoveIntoVaultError.Serializer.INSTANCE.serialize(relocationError.cantMoveIntoVaultValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 14:
                    w51Var.mo5816();
                    writeTag("cant_move_into_family", w51Var);
                    w51Var.mo5803("cant_move_into_family");
                    MoveIntoFamilyError.Serializer.INSTANCE.serialize(relocationError.cantMoveIntoFamilyValue, w51Var);
                    w51Var.mo5798();
                    return;
                default:
                    str = "other";
                    w51Var.mo5811(str);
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
        OTHER
    }

    private RelocationError() {
    }

    public static RelocationError cantMoveIntoFamily(MoveIntoFamilyError moveIntoFamilyError) {
        if (moveIntoFamilyError != null) {
            return new RelocationError().withTagAndCantMoveIntoFamily(Tag.CANT_MOVE_INTO_FAMILY, moveIntoFamilyError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationError cantMoveIntoVault(MoveIntoVaultError moveIntoVaultError) {
        if (moveIntoVaultError != null) {
            return new RelocationError().withTagAndCantMoveIntoVault(Tag.CANT_MOVE_INTO_VAULT, moveIntoVaultError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationError fromLookup(LookupError lookupError) {
        if (lookupError != null) {
            return new RelocationError().withTagAndFromLookup(Tag.FROM_LOOKUP, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationError fromWrite(WriteError writeError) {
        if (writeError != null) {
            return new RelocationError().withTagAndFromWrite(Tag.FROM_WRITE, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RelocationError to(WriteError writeError) {
        if (writeError != null) {
            return new RelocationError().withTagAndTo(Tag.TO, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RelocationError withTag(Tag tag) {
        RelocationError relocationError = new RelocationError();
        relocationError._tag = tag;
        return relocationError;
    }

    private RelocationError withTagAndCantMoveIntoFamily(Tag tag, MoveIntoFamilyError moveIntoFamilyError) {
        RelocationError relocationError = new RelocationError();
        relocationError._tag = tag;
        relocationError.cantMoveIntoFamilyValue = moveIntoFamilyError;
        return relocationError;
    }

    private RelocationError withTagAndCantMoveIntoVault(Tag tag, MoveIntoVaultError moveIntoVaultError) {
        RelocationError relocationError = new RelocationError();
        relocationError._tag = tag;
        relocationError.cantMoveIntoVaultValue = moveIntoVaultError;
        return relocationError;
    }

    private RelocationError withTagAndFromLookup(Tag tag, LookupError lookupError) {
        RelocationError relocationError = new RelocationError();
        relocationError._tag = tag;
        relocationError.fromLookupValue = lookupError;
        return relocationError;
    }

    private RelocationError withTagAndFromWrite(Tag tag, WriteError writeError) {
        RelocationError relocationError = new RelocationError();
        relocationError._tag = tag;
        relocationError.fromWriteValue = writeError;
        return relocationError;
    }

    private RelocationError withTagAndTo(Tag tag, WriteError writeError) {
        RelocationError relocationError = new RelocationError();
        relocationError._tag = tag;
        relocationError.toValue = writeError;
        return relocationError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RelocationError)) {
            RelocationError relocationError = (RelocationError) obj;
            Tag tag = this._tag;
            if (tag == relocationError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationError$Tag[tag.ordinal()]) {
                    case 1:
                        LookupError lookupError = this.fromLookupValue;
                        LookupError lookupError2 = relocationError.fromLookupValue;
                        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                            return true;
                        }
                        break;
                    case 2:
                        WriteError writeError = this.fromWriteValue;
                        WriteError writeError2 = relocationError.fromWriteValue;
                        if (writeError == writeError2 || writeError.equals(writeError2)) {
                            return true;
                        }
                        break;
                    case 3:
                        WriteError writeError3 = this.toValue;
                        WriteError writeError4 = relocationError.toValue;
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
                        return true;
                    case 13:
                        MoveIntoVaultError moveIntoVaultError = this.cantMoveIntoVaultValue;
                        MoveIntoVaultError moveIntoVaultError2 = relocationError.cantMoveIntoVaultValue;
                        if (moveIntoVaultError == moveIntoVaultError2 || moveIntoVaultError.equals(moveIntoVaultError2)) {
                            return true;
                        }
                        break;
                    case 14:
                        MoveIntoFamilyError moveIntoFamilyError = this.cantMoveIntoFamilyValue;
                        MoveIntoFamilyError moveIntoFamilyError2 = relocationError.cantMoveIntoFamilyValue;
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
        return Arrays.hashCode(new Object[]{this._tag, this.fromLookupValue, this.fromWriteValue, this.toValue, this.cantMoveIntoVaultValue, this.cantMoveIntoFamilyValue});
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
