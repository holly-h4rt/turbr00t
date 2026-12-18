package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.MemberAccessLevelResult;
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
public final class RemoveFileMemberError {
    public static final RemoveFileMemberError OTHER = new RemoveFileMemberError().withTag(Tag.OTHER);
    private Tag _tag;
    private SharingFileAccessError accessErrorValue;
    private MemberAccessLevelResult noExplicitAccessValue;
    private SharingUserError userErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.RemoveFileMemberError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$RemoveFileMemberError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$RemoveFileMemberError$Tag = iArr;
            try {
                iArr[Tag.USER_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFileMemberError$Tag[Tag.ACCESS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFileMemberError$Tag[Tag.NO_EXPLICIT_ACCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RemoveFileMemberError$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RemoveFileMemberError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RemoveFileMemberError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            RemoveFileMemberError noExplicitAccess;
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
                noExplicitAccess = RemoveFileMemberError.userError(SharingUserError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("access_error".equals(readTag)) {
                StoneSerializer.expectField("access_error", f61Var);
                noExplicitAccess = RemoveFileMemberError.accessError(SharingFileAccessError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                noExplicitAccess = "no_explicit_access".equals(readTag) ? RemoveFileMemberError.noExplicitAccess(MemberAccessLevelResult.Serializer.INSTANCE.deserialize(f61Var, true)) : RemoveFileMemberError.OTHER;
            }
            if (z) {
                return noExplicitAccess;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return noExplicitAccess;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RemoveFileMemberError removeFileMemberError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$RemoveFileMemberError$Tag[removeFileMemberError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("user_error", w51Var);
                w51Var.mo5803("user_error");
                SharingUserError.Serializer.INSTANCE.serialize(removeFileMemberError.userErrorValue, w51Var);
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("access_error", w51Var);
                w51Var.mo5803("access_error");
                SharingFileAccessError.Serializer.INSTANCE.serialize(removeFileMemberError.accessErrorValue, w51Var);
            } else if (i2 != 3) {
                w51Var.mo5811("other");
                return;
            } else {
                w51Var.mo5816();
                writeTag("no_explicit_access", w51Var);
                MemberAccessLevelResult.Serializer.INSTANCE.serialize(removeFileMemberError.noExplicitAccessValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        USER_ERROR,
        ACCESS_ERROR,
        NO_EXPLICIT_ACCESS,
        OTHER
    }

    private RemoveFileMemberError() {
    }

    public static RemoveFileMemberError accessError(SharingFileAccessError sharingFileAccessError) {
        if (sharingFileAccessError != null) {
            return new RemoveFileMemberError().withTagAndAccessError(Tag.ACCESS_ERROR, sharingFileAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RemoveFileMemberError noExplicitAccess(MemberAccessLevelResult memberAccessLevelResult) {
        if (memberAccessLevelResult != null) {
            return new RemoveFileMemberError().withTagAndNoExplicitAccess(Tag.NO_EXPLICIT_ACCESS, memberAccessLevelResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RemoveFileMemberError userError(SharingUserError sharingUserError) {
        if (sharingUserError != null) {
            return new RemoveFileMemberError().withTagAndUserError(Tag.USER_ERROR, sharingUserError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RemoveFileMemberError withTag(Tag tag) {
        RemoveFileMemberError removeFileMemberError = new RemoveFileMemberError();
        removeFileMemberError._tag = tag;
        return removeFileMemberError;
    }

    private RemoveFileMemberError withTagAndAccessError(Tag tag, SharingFileAccessError sharingFileAccessError) {
        RemoveFileMemberError removeFileMemberError = new RemoveFileMemberError();
        removeFileMemberError._tag = tag;
        removeFileMemberError.accessErrorValue = sharingFileAccessError;
        return removeFileMemberError;
    }

    private RemoveFileMemberError withTagAndNoExplicitAccess(Tag tag, MemberAccessLevelResult memberAccessLevelResult) {
        RemoveFileMemberError removeFileMemberError = new RemoveFileMemberError();
        removeFileMemberError._tag = tag;
        removeFileMemberError.noExplicitAccessValue = memberAccessLevelResult;
        return removeFileMemberError;
    }

    private RemoveFileMemberError withTagAndUserError(Tag tag, SharingUserError sharingUserError) {
        RemoveFileMemberError removeFileMemberError = new RemoveFileMemberError();
        removeFileMemberError._tag = tag;
        removeFileMemberError.userErrorValue = sharingUserError;
        return removeFileMemberError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RemoveFileMemberError)) {
            RemoveFileMemberError removeFileMemberError = (RemoveFileMemberError) obj;
            Tag tag = this._tag;
            if (tag == removeFileMemberError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$RemoveFileMemberError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    SharingUserError sharingUserError = this.userErrorValue;
                    SharingUserError sharingUserError2 = removeFileMemberError.userErrorValue;
                    if (sharingUserError == sharingUserError2 || sharingUserError.equals(sharingUserError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    SharingFileAccessError sharingFileAccessError = this.accessErrorValue;
                    SharingFileAccessError sharingFileAccessError2 = removeFileMemberError.accessErrorValue;
                    if (sharingFileAccessError == sharingFileAccessError2 || sharingFileAccessError.equals(sharingFileAccessError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    MemberAccessLevelResult memberAccessLevelResult = this.noExplicitAccessValue;
                    MemberAccessLevelResult memberAccessLevelResult2 = removeFileMemberError.noExplicitAccessValue;
                    if (memberAccessLevelResult == memberAccessLevelResult2 || memberAccessLevelResult.equals(memberAccessLevelResult2)) {
                        return true;
                    }
                } else if (i2 == 4) {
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

    public MemberAccessLevelResult getNoExplicitAccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.NO_EXPLICIT_ACCESS) {
            return this.noExplicitAccessValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.NO_EXPLICIT_ACCESS, but was Tag.");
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
        return Arrays.hashCode(new Object[]{this._tag, this.userErrorValue, this.accessErrorValue, this.noExplicitAccessValue});
    }

    public boolean isAccessError() {
        return this._tag == Tag.ACCESS_ERROR;
    }

    public boolean isNoExplicitAccess() {
        return this._tag == Tag.NO_EXPLICIT_ACCESS;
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
