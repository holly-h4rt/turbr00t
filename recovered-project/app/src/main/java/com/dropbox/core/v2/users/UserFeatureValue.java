package com.dropbox.core.v2.users;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.users.FileLockingValue;
import com.dropbox.core.v2.users.PaperAsFilesValue;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class UserFeatureValue {
    public static final UserFeatureValue OTHER = new UserFeatureValue().withTag(Tag.OTHER);
    private Tag _tag;
    private FileLockingValue fileLockingValue;
    private PaperAsFilesValue paperAsFilesValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.users.UserFeatureValue$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$users$UserFeatureValue$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$users$UserFeatureValue$Tag = iArr;
            try {
                iArr[Tag.PAPER_AS_FILES.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$users$UserFeatureValue$Tag[Tag.FILE_LOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$users$UserFeatureValue$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<UserFeatureValue> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UserFeatureValue deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            UserFeatureValue userFeatureValue;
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
            if ("paper_as_files".equals(readTag)) {
                StoneSerializer.expectField("paper_as_files", f61Var);
                userFeatureValue = UserFeatureValue.paperAsFiles(PaperAsFilesValue.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("file_locking".equals(readTag)) {
                StoneSerializer.expectField("file_locking", f61Var);
                userFeatureValue = UserFeatureValue.fileLocking(FileLockingValue.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                userFeatureValue = UserFeatureValue.OTHER;
            }
            if (z) {
                return userFeatureValue;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return userFeatureValue;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UserFeatureValue userFeatureValue, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$users$UserFeatureValue$Tag[userFeatureValue.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("paper_as_files", w51Var);
                w51Var.mo5803("paper_as_files");
                PaperAsFilesValue.Serializer.INSTANCE.serialize(userFeatureValue.paperAsFilesValue, w51Var);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("file_locking", w51Var);
                w51Var.mo5803("file_locking");
                FileLockingValue.Serializer.INSTANCE.serialize(userFeatureValue.fileLockingValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        PAPER_AS_FILES,
        FILE_LOCKING,
        OTHER
    }

    private UserFeatureValue() {
    }

    public static UserFeatureValue fileLocking(FileLockingValue fileLockingValue) {
        if (fileLockingValue != null) {
            return new UserFeatureValue().withTagAndFileLocking(Tag.FILE_LOCKING, fileLockingValue);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UserFeatureValue paperAsFiles(PaperAsFilesValue paperAsFilesValue) {
        if (paperAsFilesValue != null) {
            return new UserFeatureValue().withTagAndPaperAsFiles(Tag.PAPER_AS_FILES, paperAsFilesValue);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UserFeatureValue withTag(Tag tag) {
        UserFeatureValue userFeatureValue = new UserFeatureValue();
        userFeatureValue._tag = tag;
        return userFeatureValue;
    }

    private UserFeatureValue withTagAndFileLocking(Tag tag, FileLockingValue fileLockingValue) {
        UserFeatureValue userFeatureValue = new UserFeatureValue();
        userFeatureValue._tag = tag;
        userFeatureValue.fileLockingValue = fileLockingValue;
        return userFeatureValue;
    }

    private UserFeatureValue withTagAndPaperAsFiles(Tag tag, PaperAsFilesValue paperAsFilesValue) {
        UserFeatureValue userFeatureValue = new UserFeatureValue();
        userFeatureValue._tag = tag;
        userFeatureValue.paperAsFilesValue = paperAsFilesValue;
        return userFeatureValue;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UserFeatureValue)) {
            UserFeatureValue userFeatureValue = (UserFeatureValue) obj;
            Tag tag = this._tag;
            if (tag == userFeatureValue._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$users$UserFeatureValue$Tag[tag.ordinal()];
                if (i2 == 1) {
                    PaperAsFilesValue paperAsFilesValue = this.paperAsFilesValue;
                    PaperAsFilesValue paperAsFilesValue2 = userFeatureValue.paperAsFilesValue;
                    if (paperAsFilesValue == paperAsFilesValue2 || paperAsFilesValue.equals(paperAsFilesValue2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    FileLockingValue fileLockingValue = this.fileLockingValue;
                    FileLockingValue fileLockingValue2 = userFeatureValue.fileLockingValue;
                    if (fileLockingValue == fileLockingValue2 || fileLockingValue.equals(fileLockingValue2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public FileLockingValue getFileLockingValue() {
        Tag tag = this._tag;
        if (tag == Tag.FILE_LOCKING) {
            return this.fileLockingValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FILE_LOCKING, but was Tag.");
        return null;
    }

    public PaperAsFilesValue getPaperAsFilesValue() {
        Tag tag = this._tag;
        if (tag == Tag.PAPER_AS_FILES) {
            return this.paperAsFilesValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PAPER_AS_FILES, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.paperAsFilesValue, this.fileLockingValue});
    }

    public boolean isFileLocking() {
        return this._tag == Tag.FILE_LOCKING;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPaperAsFiles() {
        return this._tag == Tag.PAPER_AS_FILES;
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
