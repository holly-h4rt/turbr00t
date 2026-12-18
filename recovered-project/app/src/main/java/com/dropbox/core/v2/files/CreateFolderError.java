package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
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
public final class CreateFolderError {
    private Tag _tag;
    private WriteError pathValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.CreateFolderError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$CreateFolderError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$CreateFolderError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<CreateFolderError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public CreateFolderError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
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
                str = "Required field missing: .tag";
            } else {
                if ("path".equals(readTag)) {
                    StoneSerializer.expectField("path", f61Var);
                    CreateFolderError path = CreateFolderError.path(WriteError.Serializer.INSTANCE.deserialize(f61Var));
                    if (z) {
                        return path;
                    }
                    StoneSerializer.skipFields(f61Var);
                    StoneSerializer.expectEndObject(f61Var);
                    return path;
                }
                str = "Unknown tag: ".concat(readTag);
            }
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(CreateFolderError createFolderError, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$CreateFolderError$Tag[createFolderError.tag().ordinal()] != 1) {
                ab2.m3406(createFolderError.tag(), "Unrecognized tag: ");
                return;
            }
            w51Var.mo5816();
            writeTag("path", w51Var);
            w51Var.mo5803("path");
            WriteError.Serializer.INSTANCE.serialize(createFolderError.pathValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH
    }

    private CreateFolderError() {
    }

    public static CreateFolderError path(WriteError writeError) {
        if (writeError != null) {
            return new CreateFolderError().withTagAndPath(Tag.PATH, writeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private CreateFolderError withTag(Tag tag) {
        CreateFolderError createFolderError = new CreateFolderError();
        createFolderError._tag = tag;
        return createFolderError;
    }

    private CreateFolderError withTagAndPath(Tag tag, WriteError writeError) {
        CreateFolderError createFolderError = new CreateFolderError();
        createFolderError._tag = tag;
        createFolderError.pathValue = writeError;
        return createFolderError;
    }

    public boolean equals(Object obj) {
        WriteError writeError;
        WriteError writeError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof CreateFolderError)) {
            CreateFolderError createFolderError = (CreateFolderError) obj;
            Tag tag = this._tag;
            if (tag == createFolderError._tag && AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$CreateFolderError$Tag[tag.ordinal()] == 1 && ((writeError = this.pathValue) == (writeError2 = createFolderError.pathValue) || writeError.equals(writeError2))) {
                return true;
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
