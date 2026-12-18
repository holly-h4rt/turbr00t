package com.dropbox.core.v2.auth;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.auth.InvalidAccountTypeError;
import com.dropbox.core.v2.auth.PaperAccessError;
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
public final class AccessError {
    public static final AccessError OTHER = new AccessError().withTag(Tag.OTHER);
    private Tag _tag;
    private InvalidAccountTypeError invalidAccountTypeValue;
    private PaperAccessError paperAccessDeniedValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.auth.AccessError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$auth$AccessError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$auth$AccessError$Tag = iArr;
            try {
                iArr[Tag.INVALID_ACCOUNT_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$auth$AccessError$Tag[Tag.PAPER_ACCESS_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$auth$AccessError$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<AccessError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AccessError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            AccessError accessError;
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
            if ("invalid_account_type".equals(readTag)) {
                StoneSerializer.expectField("invalid_account_type", f61Var);
                accessError = AccessError.invalidAccountType(InvalidAccountTypeError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("paper_access_denied".equals(readTag)) {
                StoneSerializer.expectField("paper_access_denied", f61Var);
                accessError = AccessError.paperAccessDenied(PaperAccessError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                accessError = AccessError.OTHER;
            }
            if (z) {
                return accessError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return accessError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AccessError accessError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$auth$AccessError$Tag[accessError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("invalid_account_type", w51Var);
                w51Var.mo5803("invalid_account_type");
                InvalidAccountTypeError.Serializer.INSTANCE.serialize(accessError.invalidAccountTypeValue, w51Var);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("paper_access_denied", w51Var);
                w51Var.mo5803("paper_access_denied");
                PaperAccessError.Serializer.INSTANCE.serialize(accessError.paperAccessDeniedValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        INVALID_ACCOUNT_TYPE,
        PAPER_ACCESS_DENIED,
        OTHER
    }

    private AccessError() {
    }

    public static AccessError invalidAccountType(InvalidAccountTypeError invalidAccountTypeError) {
        if (invalidAccountTypeError != null) {
            return new AccessError().withTagAndInvalidAccountType(Tag.INVALID_ACCOUNT_TYPE, invalidAccountTypeError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AccessError paperAccessDenied(PaperAccessError paperAccessError) {
        if (paperAccessError != null) {
            return new AccessError().withTagAndPaperAccessDenied(Tag.PAPER_ACCESS_DENIED, paperAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private AccessError withTag(Tag tag) {
        AccessError accessError = new AccessError();
        accessError._tag = tag;
        return accessError;
    }

    private AccessError withTagAndInvalidAccountType(Tag tag, InvalidAccountTypeError invalidAccountTypeError) {
        AccessError accessError = new AccessError();
        accessError._tag = tag;
        accessError.invalidAccountTypeValue = invalidAccountTypeError;
        return accessError;
    }

    private AccessError withTagAndPaperAccessDenied(Tag tag, PaperAccessError paperAccessError) {
        AccessError accessError = new AccessError();
        accessError._tag = tag;
        accessError.paperAccessDeniedValue = paperAccessError;
        return accessError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof AccessError)) {
            AccessError accessError = (AccessError) obj;
            Tag tag = this._tag;
            if (tag == accessError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$auth$AccessError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    InvalidAccountTypeError invalidAccountTypeError = this.invalidAccountTypeValue;
                    InvalidAccountTypeError invalidAccountTypeError2 = accessError.invalidAccountTypeValue;
                    if (invalidAccountTypeError == invalidAccountTypeError2 || invalidAccountTypeError.equals(invalidAccountTypeError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    PaperAccessError paperAccessError = this.paperAccessDeniedValue;
                    PaperAccessError paperAccessError2 = accessError.paperAccessDeniedValue;
                    if (paperAccessError == paperAccessError2 || paperAccessError.equals(paperAccessError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public InvalidAccountTypeError getInvalidAccountTypeValue() {
        Tag tag = this._tag;
        if (tag == Tag.INVALID_ACCOUNT_TYPE) {
            return this.invalidAccountTypeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.INVALID_ACCOUNT_TYPE, but was Tag.");
        return null;
    }

    public PaperAccessError getPaperAccessDeniedValue() {
        Tag tag = this._tag;
        if (tag == Tag.PAPER_ACCESS_DENIED) {
            return this.paperAccessDeniedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PAPER_ACCESS_DENIED, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.invalidAccountTypeValue, this.paperAccessDeniedValue});
    }

    public boolean isInvalidAccountType() {
        return this._tag == Tag.INVALID_ACCOUNT_TYPE;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPaperAccessDenied() {
        return this._tag == Tag.PAPER_ACCESS_DENIED;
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
