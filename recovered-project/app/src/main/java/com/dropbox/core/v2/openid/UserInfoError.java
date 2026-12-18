package com.dropbox.core.v2.openid;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.openid.OpenIdError;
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
public final class UserInfoError {
    public static final UserInfoError OTHER = new UserInfoError().withTag(Tag.OTHER);
    private Tag _tag;
    private OpenIdError openidErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.openid.UserInfoError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$openid$UserInfoError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$openid$UserInfoError$Tag = iArr;
            try {
                iArr[Tag.OPENID_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$openid$UserInfoError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UserInfoError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UserInfoError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            UserInfoError userInfoError;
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
            if ("openid_error".equals(readTag)) {
                StoneSerializer.expectField("openid_error", f61Var);
                userInfoError = UserInfoError.openidError(OpenIdError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                userInfoError = UserInfoError.OTHER;
            }
            if (z) {
                return userInfoError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return userInfoError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UserInfoError userInfoError, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$openid$UserInfoError$Tag[userInfoError.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("openid_error", w51Var);
            w51Var.mo5803("openid_error");
            OpenIdError.Serializer.INSTANCE.serialize(userInfoError.openidErrorValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        OPENID_ERROR,
        OTHER
    }

    private UserInfoError() {
    }

    public static UserInfoError openidError(OpenIdError openIdError) {
        if (openIdError != null) {
            return new UserInfoError().withTagAndOpenidError(Tag.OPENID_ERROR, openIdError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UserInfoError withTag(Tag tag) {
        UserInfoError userInfoError = new UserInfoError();
        userInfoError._tag = tag;
        return userInfoError;
    }

    private UserInfoError withTagAndOpenidError(Tag tag, OpenIdError openIdError) {
        UserInfoError userInfoError = new UserInfoError();
        userInfoError._tag = tag;
        userInfoError.openidErrorValue = openIdError;
        return userInfoError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UserInfoError)) {
            UserInfoError userInfoError = (UserInfoError) obj;
            Tag tag = this._tag;
            if (tag == userInfoError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$openid$UserInfoError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    OpenIdError openIdError = this.openidErrorValue;
                    OpenIdError openIdError2 = userInfoError.openidErrorValue;
                    if (openIdError == openIdError2 || openIdError.equals(openIdError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public OpenIdError getOpenidErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.OPENID_ERROR) {
            return this.openidErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.OPENID_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.openidErrorValue});
    }

    public boolean isOpenidError() {
        return this._tag == Tag.OPENID_ERROR;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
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
