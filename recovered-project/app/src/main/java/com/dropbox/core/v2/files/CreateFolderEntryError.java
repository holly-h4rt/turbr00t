package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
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
public final class CreateFolderEntryError {
    public static final CreateFolderEntryError OTHER = new CreateFolderEntryError().withTag(Tag.OTHER);
    private Tag _tag;
    private WriteError pathValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.CreateFolderEntryError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$CreateFolderEntryError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$CreateFolderEntryError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$CreateFolderEntryError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<CreateFolderEntryError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public CreateFolderEntryError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            CreateFolderEntryError createFolderEntryError;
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
            if ("path".equals(readTag)) {
                StoneSerializer.expectField("path", f61Var);
                createFolderEntryError = CreateFolderEntryError.path(WriteError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                createFolderEntryError = CreateFolderEntryError.OTHER;
            }
            if (z) {
                return createFolderEntryError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return createFolderEntryError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(CreateFolderEntryError createFolderEntryError, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$CreateFolderEntryError$Tag[createFolderEntryError.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("path", w51Var);
            w51Var.mo5803("path");
            WriteError.Serializer.INSTANCE.serialize(createFolderEntryError.pathValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        OTHER
    }

    private CreateFolderEntryError() {
    }

    public static CreateFolderEntryError path(WriteError writeError) {
        if (writeError != null) {
            return new CreateFolderEntryError().withTagAndPath(Tag.PATH, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private CreateFolderEntryError withTag(Tag tag) {
        CreateFolderEntryError createFolderEntryError = new CreateFolderEntryError();
        createFolderEntryError._tag = tag;
        return createFolderEntryError;
    }

    private CreateFolderEntryError withTagAndPath(Tag tag, WriteError writeError) {
        CreateFolderEntryError createFolderEntryError = new CreateFolderEntryError();
        createFolderEntryError._tag = tag;
        createFolderEntryError.pathValue = writeError;
        return createFolderEntryError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof CreateFolderEntryError)) {
            CreateFolderEntryError createFolderEntryError = (CreateFolderEntryError) obj;
            Tag tag = this._tag;
            if (tag == createFolderEntryError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$CreateFolderEntryError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    WriteError writeError = this.pathValue;
                    WriteError writeError2 = createFolderEntryError.pathValue;
                    if (writeError == writeError2 || writeError.equals(writeError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public WriteError getPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH) {
            return this.pathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.pathValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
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
