package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.LookupError;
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
public final class DeleteError {
    private Tag _tag;
    private LookupError pathLookupValue;
    private WriteError pathWriteValue;
    public static final DeleteError TOO_MANY_WRITE_OPERATIONS = new DeleteError().withTag(Tag.TOO_MANY_WRITE_OPERATIONS);
    public static final DeleteError TOO_MANY_FILES = new DeleteError().withTag(Tag.TOO_MANY_FILES);
    public static final DeleteError OTHER = new DeleteError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.DeleteError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$DeleteError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$DeleteError$Tag = iArr;
            try {
                iArr[Tag.PATH_LOOKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteError$Tag[Tag.PATH_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteError$Tag[Tag.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteError$Tag[Tag.TOO_MANY_FILES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$DeleteError$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DeleteError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DeleteError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            DeleteError deleteError;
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
                deleteError = DeleteError.pathLookup(LookupError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("path_write".equals(readTag)) {
                StoneSerializer.expectField("path_write", f61Var);
                deleteError = DeleteError.pathWrite(WriteError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                deleteError = "too_many_write_operations".equals(readTag) ? DeleteError.TOO_MANY_WRITE_OPERATIONS : "too_many_files".equals(readTag) ? DeleteError.TOO_MANY_FILES : DeleteError.OTHER;
            }
            if (z) {
                return deleteError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return deleteError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DeleteError deleteError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$DeleteError$Tag[deleteError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("path_lookup", w51Var);
                w51Var.mo5803("path_lookup");
                LookupError.Serializer.INSTANCE.serialize(deleteError.pathLookupValue, w51Var);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811(i2 != 3 ? i2 != 4 ? "other" : "too_many_files" : "too_many_write_operations");
                    return;
                }
                w51Var.mo5816();
                writeTag("path_write", w51Var);
                w51Var.mo5803("path_write");
                WriteError.Serializer.INSTANCE.serialize(deleteError.pathWriteValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH_LOOKUP,
        PATH_WRITE,
        TOO_MANY_WRITE_OPERATIONS,
        TOO_MANY_FILES,
        OTHER
    }

    private DeleteError() {
    }

    public static DeleteError pathLookup(LookupError lookupError) {
        if (lookupError != null) {
            return new DeleteError().withTagAndPathLookup(Tag.PATH_LOOKUP, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static DeleteError pathWrite(WriteError writeError) {
        if (writeError != null) {
            return new DeleteError().withTagAndPathWrite(Tag.PATH_WRITE, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private DeleteError withTag(Tag tag) {
        DeleteError deleteError = new DeleteError();
        deleteError._tag = tag;
        return deleteError;
    }

    private DeleteError withTagAndPathLookup(Tag tag, LookupError lookupError) {
        DeleteError deleteError = new DeleteError();
        deleteError._tag = tag;
        deleteError.pathLookupValue = lookupError;
        return deleteError;
    }

    private DeleteError withTagAndPathWrite(Tag tag, WriteError writeError) {
        DeleteError deleteError = new DeleteError();
        deleteError._tag = tag;
        deleteError.pathWriteValue = writeError;
        return deleteError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof DeleteError)) {
            DeleteError deleteError = (DeleteError) obj;
            Tag tag = this._tag;
            if (tag == deleteError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$DeleteError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookupError lookupError = this.pathLookupValue;
                    LookupError lookupError2 = deleteError.pathLookupValue;
                    if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    WriteError writeError = this.pathWriteValue;
                    WriteError writeError2 = deleteError.pathWriteValue;
                    if (writeError == writeError2 || writeError.equals(writeError2)) {
                        return true;
                    }
                } else if (i2 == 3 || i2 == 4 || i2 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public LookupError getPathLookupValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH_LOOKUP) {
            return this.pathLookupValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH_LOOKUP, but was Tag.");
        return null;
    }

    public WriteError getPathWriteValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH_WRITE) {
            return this.pathWriteValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH_WRITE, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.pathLookupValue, this.pathWriteValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPathLookup() {
        return this._tag == Tag.PATH_LOOKUP;
    }

    public boolean isPathWrite() {
        return this._tag == Tag.PATH_WRITE;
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
