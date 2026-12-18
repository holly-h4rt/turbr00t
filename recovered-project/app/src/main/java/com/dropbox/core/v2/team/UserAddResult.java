package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.UserSecondaryEmailsResult;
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
public final class UserAddResult {
    public static final UserAddResult OTHER = new UserAddResult().withTag(Tag.OTHER);
    private Tag _tag;
    private UserSelectorArg invalidUserValue;
    private UserSelectorArg placeholderUserValue;
    private UserSecondaryEmailsResult successValue;
    private UserSelectorArg unverifiedValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.UserAddResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$UserAddResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$UserAddResult$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UserAddResult$Tag[Tag.INVALID_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UserAddResult$Tag[Tag.UNVERIFIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UserAddResult$Tag[Tag.PLACEHOLDER_USER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UserAddResult$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UserAddResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UserAddResult deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            UserAddResult userAddResult;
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
                userAddResult = UserAddResult.success(UserSecondaryEmailsResult.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("invalid_user".equals(readTag)) {
                StoneSerializer.expectField("invalid_user", f61Var);
                userAddResult = UserAddResult.invalidUser(UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("unverified".equals(readTag)) {
                StoneSerializer.expectField("unverified", f61Var);
                userAddResult = UserAddResult.unverified(UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("placeholder_user".equals(readTag)) {
                StoneSerializer.expectField("placeholder_user", f61Var);
                userAddResult = UserAddResult.placeholderUser(UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                userAddResult = UserAddResult.OTHER;
            }
            if (z) {
                return userAddResult;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return userAddResult;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UserAddResult userAddResult, w51 w51Var) {
            UserSelectorArg.Serializer serializer;
            UserSelectorArg userSelectorArg;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$UserAddResult$Tag[userAddResult.tag().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    w51Var.mo5816();
                    writeTag("invalid_user", w51Var);
                    w51Var.mo5803("invalid_user");
                    serializer = UserSelectorArg.Serializer.INSTANCE;
                    userSelectorArg = userAddResult.invalidUserValue;
                } else if (i2 == 3) {
                    w51Var.mo5816();
                    writeTag("unverified", w51Var);
                    w51Var.mo5803("unverified");
                    serializer = UserSelectorArg.Serializer.INSTANCE;
                    userSelectorArg = userAddResult.unverifiedValue;
                } else {
                    if (i2 != 4) {
                        w51Var.mo5811("other");
                        return;
                    }
                    w51Var.mo5816();
                    writeTag("placeholder_user", w51Var);
                    w51Var.mo5803("placeholder_user");
                    serializer = UserSelectorArg.Serializer.INSTANCE;
                    userSelectorArg = userAddResult.placeholderUserValue;
                }
                serializer.serialize(userSelectorArg, w51Var);
            } else {
                w51Var.mo5816();
                writeTag("success", w51Var);
                UserSecondaryEmailsResult.Serializer.INSTANCE.serialize(userAddResult.successValue, w51Var, true);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        SUCCESS,
        INVALID_USER,
        UNVERIFIED,
        PLACEHOLDER_USER,
        OTHER
    }

    private UserAddResult() {
    }

    public static UserAddResult invalidUser(UserSelectorArg userSelectorArg) {
        if (userSelectorArg != null) {
            return new UserAddResult().withTagAndInvalidUser(Tag.INVALID_USER, userSelectorArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UserAddResult placeholderUser(UserSelectorArg userSelectorArg) {
        if (userSelectorArg != null) {
            return new UserAddResult().withTagAndPlaceholderUser(Tag.PLACEHOLDER_USER, userSelectorArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UserAddResult success(UserSecondaryEmailsResult userSecondaryEmailsResult) {
        if (userSecondaryEmailsResult != null) {
            return new UserAddResult().withTagAndSuccess(Tag.SUCCESS, userSecondaryEmailsResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UserAddResult unverified(UserSelectorArg userSelectorArg) {
        if (userSelectorArg != null) {
            return new UserAddResult().withTagAndUnverified(Tag.UNVERIFIED, userSelectorArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UserAddResult withTag(Tag tag) {
        UserAddResult userAddResult = new UserAddResult();
        userAddResult._tag = tag;
        return userAddResult;
    }

    private UserAddResult withTagAndInvalidUser(Tag tag, UserSelectorArg userSelectorArg) {
        UserAddResult userAddResult = new UserAddResult();
        userAddResult._tag = tag;
        userAddResult.invalidUserValue = userSelectorArg;
        return userAddResult;
    }

    private UserAddResult withTagAndPlaceholderUser(Tag tag, UserSelectorArg userSelectorArg) {
        UserAddResult userAddResult = new UserAddResult();
        userAddResult._tag = tag;
        userAddResult.placeholderUserValue = userSelectorArg;
        return userAddResult;
    }

    private UserAddResult withTagAndSuccess(Tag tag, UserSecondaryEmailsResult userSecondaryEmailsResult) {
        UserAddResult userAddResult = new UserAddResult();
        userAddResult._tag = tag;
        userAddResult.successValue = userSecondaryEmailsResult;
        return userAddResult;
    }

    private UserAddResult withTagAndUnverified(Tag tag, UserSelectorArg userSelectorArg) {
        UserAddResult userAddResult = new UserAddResult();
        userAddResult._tag = tag;
        userAddResult.unverifiedValue = userSelectorArg;
        return userAddResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UserAddResult)) {
            UserAddResult userAddResult = (UserAddResult) obj;
            Tag tag = this._tag;
            if (tag == userAddResult._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$UserAddResult$Tag[tag.ordinal()];
                if (i2 == 1) {
                    UserSecondaryEmailsResult userSecondaryEmailsResult = this.successValue;
                    UserSecondaryEmailsResult userSecondaryEmailsResult2 = userAddResult.successValue;
                    if (userSecondaryEmailsResult == userSecondaryEmailsResult2 || userSecondaryEmailsResult.equals(userSecondaryEmailsResult2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    UserSelectorArg userSelectorArg = this.invalidUserValue;
                    UserSelectorArg userSelectorArg2 = userAddResult.invalidUserValue;
                    if (userSelectorArg == userSelectorArg2 || userSelectorArg.equals(userSelectorArg2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    UserSelectorArg userSelectorArg3 = this.unverifiedValue;
                    UserSelectorArg userSelectorArg4 = userAddResult.unverifiedValue;
                    if (userSelectorArg3 == userSelectorArg4 || userSelectorArg3.equals(userSelectorArg4)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    UserSelectorArg userSelectorArg5 = this.placeholderUserValue;
                    UserSelectorArg userSelectorArg6 = userAddResult.placeholderUserValue;
                    if (userSelectorArg5 == userSelectorArg6 || userSelectorArg5.equals(userSelectorArg6)) {
                        return true;
                    }
                } else if (i2 == 5) {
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

    public UserSelectorArg getPlaceholderUserValue() {
        Tag tag = this._tag;
        if (tag == Tag.PLACEHOLDER_USER) {
            return this.placeholderUserValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PLACEHOLDER_USER, but was Tag.");
        return null;
    }

    public UserSecondaryEmailsResult getSuccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.SUCCESS) {
            return this.successValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SUCCESS, but was Tag.");
        return null;
    }

    public UserSelectorArg getUnverifiedValue() {
        Tag tag = this._tag;
        if (tag == Tag.UNVERIFIED) {
            return this.unverifiedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.UNVERIFIED, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.successValue, this.invalidUserValue, this.unverifiedValue, this.placeholderUserValue});
    }

    public boolean isInvalidUser() {
        return this._tag == Tag.INVALID_USER;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPlaceholderUser() {
        return this._tag == Tag.PLACEHOLDER_USER;
    }

    public boolean isSuccess() {
        return this._tag == Tag.SUCCESS;
    }

    public boolean isUnverified() {
        return this._tag == Tag.UNVERIFIED;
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
