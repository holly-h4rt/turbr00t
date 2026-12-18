package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.RelocationError;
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
public final class RelocationBatchErrorEntry {
    private Tag _tag;
    private RelocationError relocationErrorValue;
    public static final RelocationBatchErrorEntry INTERNAL_ERROR = new RelocationBatchErrorEntry().withTag(Tag.INTERNAL_ERROR);
    public static final RelocationBatchErrorEntry TOO_MANY_WRITE_OPERATIONS = new RelocationBatchErrorEntry().withTag(Tag.TOO_MANY_WRITE_OPERATIONS);
    public static final RelocationBatchErrorEntry OTHER = new RelocationBatchErrorEntry().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.RelocationBatchErrorEntry$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$RelocationBatchErrorEntry$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$RelocationBatchErrorEntry$Tag = iArr;
            try {
                iArr[Tag.RELOCATION_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchErrorEntry$Tag[Tag.INTERNAL_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchErrorEntry$Tag[Tag.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$RelocationBatchErrorEntry$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RelocationBatchErrorEntry> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RelocationBatchErrorEntry deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            RelocationBatchErrorEntry relocationBatchErrorEntry;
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
            if ("relocation_error".equals(readTag)) {
                StoneSerializer.expectField("relocation_error", f61Var);
                relocationBatchErrorEntry = RelocationBatchErrorEntry.relocationError(RelocationError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                relocationBatchErrorEntry = "internal_error".equals(readTag) ? RelocationBatchErrorEntry.INTERNAL_ERROR : "too_many_write_operations".equals(readTag) ? RelocationBatchErrorEntry.TOO_MANY_WRITE_OPERATIONS : RelocationBatchErrorEntry.OTHER;
            }
            if (z) {
                return relocationBatchErrorEntry;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return relocationBatchErrorEntry;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RelocationBatchErrorEntry relocationBatchErrorEntry, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchErrorEntry$Tag[relocationBatchErrorEntry.tag().ordinal()];
            if (i2 != 1) {
                w51Var.mo5811(i2 != 2 ? i2 != 3 ? "other" : "too_many_write_operations" : "internal_error");
                return;
            }
            w51Var.mo5816();
            writeTag("relocation_error", w51Var);
            w51Var.mo5803("relocation_error");
            RelocationError.Serializer.INSTANCE.serialize(relocationBatchErrorEntry.relocationErrorValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        RELOCATION_ERROR,
        INTERNAL_ERROR,
        TOO_MANY_WRITE_OPERATIONS,
        OTHER
    }

    private RelocationBatchErrorEntry() {
    }

    public static RelocationBatchErrorEntry relocationError(RelocationError relocationError) {
        if (relocationError != null) {
            return new RelocationBatchErrorEntry().withTagAndRelocationError(Tag.RELOCATION_ERROR, relocationError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RelocationBatchErrorEntry withTag(Tag tag) {
        RelocationBatchErrorEntry relocationBatchErrorEntry = new RelocationBatchErrorEntry();
        relocationBatchErrorEntry._tag = tag;
        return relocationBatchErrorEntry;
    }

    private RelocationBatchErrorEntry withTagAndRelocationError(Tag tag, RelocationError relocationError) {
        RelocationBatchErrorEntry relocationBatchErrorEntry = new RelocationBatchErrorEntry();
        relocationBatchErrorEntry._tag = tag;
        relocationBatchErrorEntry.relocationErrorValue = relocationError;
        return relocationBatchErrorEntry;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RelocationBatchErrorEntry)) {
            RelocationBatchErrorEntry relocationBatchErrorEntry = (RelocationBatchErrorEntry) obj;
            Tag tag = this._tag;
            if (tag == relocationBatchErrorEntry._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$RelocationBatchErrorEntry$Tag[tag.ordinal()];
                if (i2 == 1) {
                    RelocationError relocationError = this.relocationErrorValue;
                    RelocationError relocationError2 = relocationBatchErrorEntry.relocationErrorValue;
                    if (relocationError == relocationError2 || relocationError.equals(relocationError2)) {
                        return true;
                    }
                } else if (i2 == 2 || i2 == 3 || i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public RelocationError getRelocationErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.RELOCATION_ERROR) {
            return this.relocationErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.RELOCATION_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.relocationErrorValue});
    }

    public boolean isInternalError() {
        return this._tag == Tag.INTERNAL_ERROR;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isRelocationError() {
        return this._tag == Tag.RELOCATION_ERROR;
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
