package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.ab2;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class WriteMode {
    public static final WriteMode ADD = new WriteMode().withTag(Tag.ADD);
    public static final WriteMode OVERWRITE = new WriteMode().withTag(Tag.OVERWRITE);
    private Tag _tag;
    private String updateValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.WriteMode$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$WriteMode$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$WriteMode$Tag = iArr;
            try {
                iArr[Tag.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteMode$Tag[Tag.OVERWRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$WriteMode$Tag[Tag.UPDATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<WriteMode> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public WriteMode deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            WriteMode update;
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
                if ("add".equals(readTag)) {
                    update = WriteMode.ADD;
                } else if ("overwrite".equals(readTag)) {
                    update = WriteMode.OVERWRITE;
                } else if ("update".equals(readTag)) {
                    update = WriteMode.update((String) f30.m5273("update", f61Var, f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return update;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return update;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(WriteMode writeMode, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$WriteMode$Tag[writeMode.tag().ordinal()];
            if (i2 == 1) {
                str = "add";
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        ab2.m3406(writeMode.tag(), "Unrecognized tag: ");
                        return;
                    }
                    w51Var.mo5816();
                    writeTag("update", w51Var);
                    w51Var.mo5803("update");
                    StoneSerializers.string().serialize((StoneSerializer<String>) writeMode.updateValue, w51Var);
                    w51Var.mo5798();
                    return;
                }
                str = "overwrite";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ADD,
        OVERWRITE,
        UPDATE
    }

    private WriteMode() {
    }

    public static WriteMode update(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() < 9) {
            str2 = "String is shorter than 9";
        } else {
            if (Pattern.matches("[0-9a-f]+", str)) {
                return new WriteMode().withTagAndUpdate(Tag.UPDATE, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private WriteMode withTag(Tag tag) {
        WriteMode writeMode = new WriteMode();
        writeMode._tag = tag;
        return writeMode;
    }

    private WriteMode withTagAndUpdate(Tag tag, String str) {
        WriteMode writeMode = new WriteMode();
        writeMode._tag = tag;
        writeMode.updateValue = str;
        return writeMode;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof WriteMode)) {
            WriteMode writeMode = (WriteMode) obj;
            Tag tag = this._tag;
            if (tag == writeMode._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$WriteMode$Tag[tag.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    return true;
                }
                if (i2 == 3 && ((str = this.updateValue) == (str2 = writeMode.updateValue) || str.equals(str2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getUpdateValue() {
        Tag tag = this._tag;
        if (tag == Tag.UPDATE) {
            return this.updateValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.UPDATE, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.updateValue});
    }

    public boolean isAdd() {
        return this._tag == Tag.ADD;
    }

    public boolean isOverwrite() {
        return this._tag == Tag.OVERWRITE;
    }

    public boolean isUpdate() {
        return this._tag == Tag.UPDATE;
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
