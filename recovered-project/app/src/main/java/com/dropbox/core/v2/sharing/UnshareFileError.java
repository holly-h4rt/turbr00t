package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharingFileAccessError;
import com.dropbox.core.v2.sharing.SharingUserError;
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
public final class UnshareFileError {
    public static final UnshareFileError OTHER = new UnshareFileError().withTag(Tag.OTHER);
    private Tag _tag;
    private SharingFileAccessError accessErrorValue;
    private SharingUserError userErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.UnshareFileError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$UnshareFileError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$UnshareFileError$Tag = iArr;
            try {
                iArr[Tag.USER_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$UnshareFileError$Tag[Tag.ACCESS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$UnshareFileError$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UnshareFileError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UnshareFileError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            UnshareFileError unshareFileError;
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
            if ("user_error".equals(readTag)) {
                StoneSerializer.expectField("user_error", f61Var);
                unshareFileError = UnshareFileError.userError(SharingUserError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("access_error".equals(readTag)) {
                StoneSerializer.expectField("access_error", f61Var);
                unshareFileError = UnshareFileError.accessError(SharingFileAccessError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                unshareFileError = UnshareFileError.OTHER;
            }
            if (z) {
                return unshareFileError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return unshareFileError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UnshareFileError unshareFileError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$UnshareFileError$Tag[unshareFileError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("user_error", w51Var);
                w51Var.mo5803("user_error");
                SharingUserError.Serializer.INSTANCE.serialize(unshareFileError.userErrorValue, w51Var);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("access_error", w51Var);
                w51Var.mo5803("access_error");
                SharingFileAccessError.Serializer.INSTANCE.serialize(unshareFileError.accessErrorValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        USER_ERROR,
        ACCESS_ERROR,
        OTHER
    }

    private UnshareFileError() {
    }

    public static UnshareFileError accessError(SharingFileAccessError sharingFileAccessError) {
        if (sharingFileAccessError != null) {
            return new UnshareFileError().withTagAndAccessError(Tag.ACCESS_ERROR, sharingFileAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UnshareFileError userError(SharingUserError sharingUserError) {
        if (sharingUserError != null) {
            return new UnshareFileError().withTagAndUserError(Tag.USER_ERROR, sharingUserError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UnshareFileError withTag(Tag tag) {
        UnshareFileError unshareFileError = new UnshareFileError();
        unshareFileError._tag = tag;
        return unshareFileError;
    }

    private UnshareFileError withTagAndAccessError(Tag tag, SharingFileAccessError sharingFileAccessError) {
        UnshareFileError unshareFileError = new UnshareFileError();
        unshareFileError._tag = tag;
        unshareFileError.accessErrorValue = sharingFileAccessError;
        return unshareFileError;
    }

    private UnshareFileError withTagAndUserError(Tag tag, SharingUserError sharingUserError) {
        UnshareFileError unshareFileError = new UnshareFileError();
        unshareFileError._tag = tag;
        unshareFileError.userErrorValue = sharingUserError;
        return unshareFileError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UnshareFileError)) {
            UnshareFileError unshareFileError = (UnshareFileError) obj;
            Tag tag = this._tag;
            if (tag == unshareFileError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$UnshareFileError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    SharingUserError sharingUserError = this.userErrorValue;
                    SharingUserError sharingUserError2 = unshareFileError.userErrorValue;
                    if (sharingUserError == sharingUserError2 || sharingUserError.equals(sharingUserError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    SharingFileAccessError sharingFileAccessError = this.accessErrorValue;
                    SharingFileAccessError sharingFileAccessError2 = unshareFileError.accessErrorValue;
                    if (sharingFileAccessError == sharingFileAccessError2 || sharingFileAccessError.equals(sharingFileAccessError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public SharingFileAccessError getAccessErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.ACCESS_ERROR) {
            return this.accessErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ACCESS_ERROR, but was Tag.");
        return null;
    }

    public SharingUserError getUserErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER_ERROR) {
            return this.userErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.userErrorValue, this.accessErrorValue});
    }

    public boolean isAccessError() {
        return this._tag == Tag.ACCESS_ERROR;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isUserError() {
        return this._tag == Tag.USER_ERROR;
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
