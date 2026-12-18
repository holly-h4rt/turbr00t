package com.dropbox.core.v2.filerequests;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.filerequests.FileRequestDeadline;
import i.cu1;
import i.f61;
import i.hb1;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class UpdateFileRequestDeadline {
    public static final UpdateFileRequestDeadline NO_UPDATE = new UpdateFileRequestDeadline().withTag(Tag.NO_UPDATE);
    public static final UpdateFileRequestDeadline OTHER = new UpdateFileRequestDeadline().withTag(Tag.OTHER);
    private Tag _tag;
    private FileRequestDeadline updateValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.filerequests.UpdateFileRequestDeadline$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$filerequests$UpdateFileRequestDeadline$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$filerequests$UpdateFileRequestDeadline$Tag = iArr;
            try {
                iArr[Tag.NO_UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$UpdateFileRequestDeadline$Tag[Tag.UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$UpdateFileRequestDeadline$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UpdateFileRequestDeadline> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UpdateFileRequestDeadline deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            UpdateFileRequestDeadline updateFileRequestDeadline;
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
            UpdateFileRequestDeadline updateFileRequestDeadline2 = null;
            if (readTag != null) {
                if ("no_update".equals(readTag)) {
                    updateFileRequestDeadline = UpdateFileRequestDeadline.NO_UPDATE;
                } else if ("update".equals(readTag)) {
                    FileRequestDeadline fileRequestDeadline = cu1Var.f3865 != o61.f10575 ? (FileRequestDeadline) StoneSerializers.nullableStruct(FileRequestDeadline.Serializer.INSTANCE).deserialize(f61Var, true) : null;
                    updateFileRequestDeadline = fileRequestDeadline == null ? UpdateFileRequestDeadline.update() : UpdateFileRequestDeadline.update(fileRequestDeadline);
                } else {
                    updateFileRequestDeadline = UpdateFileRequestDeadline.OTHER;
                }
                updateFileRequestDeadline2 = updateFileRequestDeadline;
                if (!z) {
                    StoneSerializer.skipFields(f61Var);
                    StoneSerializer.expectEndObject(f61Var);
                }
            } else {
                hb1.m5791("Required field missing: .tag", f61Var);
            }
            return updateFileRequestDeadline2;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UpdateFileRequestDeadline updateFileRequestDeadline, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$filerequests$UpdateFileRequestDeadline$Tag[updateFileRequestDeadline.tag().ordinal()];
            if (i2 == 1) {
                str = "no_update";
            } else {
                if (i2 == 2) {
                    w51Var.mo5816();
                    writeTag("update", w51Var);
                    StoneSerializers.nullableStruct(FileRequestDeadline.Serializer.INSTANCE).serialize((StructSerializer) updateFileRequestDeadline.updateValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                }
                str = "other";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        NO_UPDATE,
        UPDATE,
        OTHER
    }

    private UpdateFileRequestDeadline() {
    }

    public static UpdateFileRequestDeadline update() {
        return update(null);
    }

    public static UpdateFileRequestDeadline update(FileRequestDeadline fileRequestDeadline) {
        return new UpdateFileRequestDeadline().withTagAndUpdate(Tag.UPDATE, fileRequestDeadline);
    }

    private UpdateFileRequestDeadline withTag(Tag tag) {
        UpdateFileRequestDeadline updateFileRequestDeadline = new UpdateFileRequestDeadline();
        updateFileRequestDeadline._tag = tag;
        return updateFileRequestDeadline;
    }

    private UpdateFileRequestDeadline withTagAndUpdate(Tag tag, FileRequestDeadline fileRequestDeadline) {
        UpdateFileRequestDeadline updateFileRequestDeadline = new UpdateFileRequestDeadline();
        updateFileRequestDeadline._tag = tag;
        updateFileRequestDeadline.updateValue = fileRequestDeadline;
        return updateFileRequestDeadline;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UpdateFileRequestDeadline)) {
            UpdateFileRequestDeadline updateFileRequestDeadline = (UpdateFileRequestDeadline) obj;
            Tag tag = this._tag;
            if (tag == updateFileRequestDeadline._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$filerequests$UpdateFileRequestDeadline$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    FileRequestDeadline fileRequestDeadline = this.updateValue;
                    FileRequestDeadline fileRequestDeadline2 = updateFileRequestDeadline.updateValue;
                    if (fileRequestDeadline == fileRequestDeadline2) {
                        return true;
                    }
                    if (fileRequestDeadline != null && fileRequestDeadline.equals(fileRequestDeadline2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public FileRequestDeadline getUpdateValue() {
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

    public boolean isNoUpdate() {
        return this._tag == Tag.NO_UPDATE;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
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
