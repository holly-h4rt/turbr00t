package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.UserDeleteEmailsResult;
import com.dropbox.core.v2.team.UserSelectorArg;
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
public final class UserDeleteResult {
    public static final UserDeleteResult OTHER = new UserDeleteResult().withTag(Tag.OTHER);
    private Tag _tag;
    private UserSelectorArg invalidUserValue;
    private UserDeleteEmailsResult successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.UserDeleteResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$UserDeleteResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$UserDeleteResult$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UserDeleteResult$Tag[Tag.INVALID_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UserDeleteResult$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UserDeleteResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UserDeleteResult deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            UserDeleteResult userDeleteResult;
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
            if ("success".equals(readTag)) {
                userDeleteResult = UserDeleteResult.success(UserDeleteEmailsResult.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("invalid_user".equals(readTag)) {
                StoneSerializer.expectField("invalid_user", f61Var);
                userDeleteResult = UserDeleteResult.invalidUser(UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                userDeleteResult = UserDeleteResult.OTHER;
            }
            if (z) {
                return userDeleteResult;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return userDeleteResult;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UserDeleteResult userDeleteResult, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$UserDeleteResult$Tag[userDeleteResult.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                UserDeleteEmailsResult.Serializer.INSTANCE.serialize(userDeleteResult.successValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("invalid_user", w51Var);
                w51Var.mo5803("invalid_user");
                UserSelectorArg.Serializer.INSTANCE.serialize(userDeleteResult.invalidUserValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        SUCCESS,
        INVALID_USER,
        OTHER
    }

    private UserDeleteResult() {
    }

    public static UserDeleteResult invalidUser(UserSelectorArg userSelectorArg) {
        if (userSelectorArg != null) {
            return new UserDeleteResult().withTagAndInvalidUser(Tag.INVALID_USER, userSelectorArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UserDeleteResult success(UserDeleteEmailsResult userDeleteEmailsResult) {
        if (userDeleteEmailsResult != null) {
            return new UserDeleteResult().withTagAndSuccess(Tag.SUCCESS, userDeleteEmailsResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UserDeleteResult withTag(Tag tag) {
        UserDeleteResult userDeleteResult = new UserDeleteResult();
        userDeleteResult._tag = tag;
        return userDeleteResult;
    }

    private UserDeleteResult withTagAndInvalidUser(Tag tag, UserSelectorArg userSelectorArg) {
        UserDeleteResult userDeleteResult = new UserDeleteResult();
        userDeleteResult._tag = tag;
        userDeleteResult.invalidUserValue = userSelectorArg;
        return userDeleteResult;
    }

    private UserDeleteResult withTagAndSuccess(Tag tag, UserDeleteEmailsResult userDeleteEmailsResult) {
        UserDeleteResult userDeleteResult = new UserDeleteResult();
        userDeleteResult._tag = tag;
        userDeleteResult.successValue = userDeleteEmailsResult;
        return userDeleteResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UserDeleteResult)) {
            UserDeleteResult userDeleteResult = (UserDeleteResult) obj;
            Tag tag = this._tag;
            if (tag == userDeleteResult._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$UserDeleteResult$Tag[tag.ordinal()];
                if (i2 == 1) {
                    UserDeleteEmailsResult userDeleteEmailsResult = this.successValue;
                    UserDeleteEmailsResult userDeleteEmailsResult2 = userDeleteResult.successValue;
                    if (userDeleteEmailsResult == userDeleteEmailsResult2 || userDeleteEmailsResult.equals(userDeleteEmailsResult2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    UserSelectorArg userSelectorArg = this.invalidUserValue;
                    UserSelectorArg userSelectorArg2 = userDeleteResult.invalidUserValue;
                    if (userSelectorArg == userSelectorArg2 || userSelectorArg.equals(userSelectorArg2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public UserSelectorArg getInvalidUserValue() {
        Tag tag = this._tag;
        if (tag == Tag.INVALID_USER) {
            return this.invalidUserValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.INVALID_USER, but was Tag.");
        return null;
    }

    public UserDeleteEmailsResult getSuccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.SUCCESS) {
            return this.successValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SUCCESS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.successValue, this.invalidUserValue});
    }

    public boolean isInvalidUser() {
        return this._tag == Tag.INVALID_USER;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isSuccess() {
        return this._tag == Tag.SUCCESS;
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
