package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.files.SingleUserLock;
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
public final class FileLockContent {
    private Tag _tag;
    private SingleUserLock singleUserValue;
    public static final FileLockContent UNLOCKED = new FileLockContent().withTag(Tag.UNLOCKED);
    public static final FileLockContent OTHER = new FileLockContent().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.FileLockContent$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$FileLockContent$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$FileLockContent$Tag = iArr;
            try {
                iArr[Tag.UNLOCKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$FileLockContent$Tag[Tag.SINGLE_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$FileLockContent$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<FileLockContent> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FileLockContent deserialize(f61 f61Var) {
            String readTag;
            boolean z;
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
            FileLockContent singleUser = "unlocked".equals(readTag) ? FileLockContent.UNLOCKED : "single_user".equals(readTag) ? FileLockContent.singleUser(SingleUserLock.Serializer.INSTANCE.deserialize(f61Var, true)) : FileLockContent.OTHER;
            if (z) {
                return singleUser;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return singleUser;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FileLockContent fileLockContent, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$FileLockContent$Tag[fileLockContent.tag().ordinal()];
            if (i2 == 1) {
                str = "unlocked";
            } else {
                if (i2 == 2) {
                    w51Var.mo5816();
                    writeTag("single_user", w51Var);
                    SingleUserLock.Serializer.INSTANCE.serialize(fileLockContent.singleUserValue, w51Var, true);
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
        UNLOCKED,
        SINGLE_USER,
        OTHER
    }

    private FileLockContent() {
    }

    public static FileLockContent singleUser(SingleUserLock singleUserLock) {
        if (singleUserLock != null) {
            return new FileLockContent().withTagAndSingleUser(Tag.SINGLE_USER, singleUserLock);
        }
        jk.m6316("Value is null");
        return null;
    }

    private FileLockContent withTag(Tag tag) {
        FileLockContent fileLockContent = new FileLockContent();
        fileLockContent._tag = tag;
        return fileLockContent;
    }

    private FileLockContent withTagAndSingleUser(Tag tag, SingleUserLock singleUserLock) {
        FileLockContent fileLockContent = new FileLockContent();
        fileLockContent._tag = tag;
        fileLockContent.singleUserValue = singleUserLock;
        return fileLockContent;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof FileLockContent)) {
            FileLockContent fileLockContent = (FileLockContent) obj;
            Tag tag = this._tag;
            if (tag == fileLockContent._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$FileLockContent$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 == 2) {
                    SingleUserLock singleUserLock = this.singleUserValue;
                    SingleUserLock singleUserLock2 = fileLockContent.singleUserValue;
                    if (singleUserLock == singleUserLock2 || singleUserLock.equals(singleUserLock2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public SingleUserLock getSingleUserValue() {
        Tag tag = this._tag;
        if (tag == Tag.SINGLE_USER) {
            return this.singleUserValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SINGLE_USER, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.singleUserValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isSingleUser() {
        return this._tag == Tag.SINGLE_USER;
    }

    public boolean isUnlocked() {
        return this._tag == Tag.UNLOCKED;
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
