package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.UserCustomQuotaResult;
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
public final class CustomQuotaResult {
    public static final CustomQuotaResult OTHER = new CustomQuotaResult().withTag(Tag.OTHER);
    private Tag _tag;
    private UserSelectorArg invalidUserValue;
    private UserCustomQuotaResult successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.CustomQuotaResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$CustomQuotaResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$CustomQuotaResult$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$CustomQuotaResult$Tag[Tag.INVALID_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$CustomQuotaResult$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<CustomQuotaResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public CustomQuotaResult deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            CustomQuotaResult customQuotaResult;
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
                customQuotaResult = CustomQuotaResult.success(UserCustomQuotaResult.Serializer.INSTANCE.deserialize(f61Var, true));
            } else if ("invalid_user".equals(readTag)) {
                StoneSerializer.expectField("invalid_user", f61Var);
                customQuotaResult = CustomQuotaResult.invalidUser(UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                customQuotaResult = CustomQuotaResult.OTHER;
            }
            if (z) {
                return customQuotaResult;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return customQuotaResult;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(CustomQuotaResult customQuotaResult, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$CustomQuotaResult$Tag[customQuotaResult.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                UserCustomQuotaResult.Serializer.INSTANCE.serialize(customQuotaResult.successValue, w51Var, true);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("invalid_user", w51Var);
                w51Var.mo5803("invalid_user");
                UserSelectorArg.Serializer.INSTANCE.serialize(customQuotaResult.invalidUserValue, w51Var);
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

    private CustomQuotaResult() {
    }

    public static CustomQuotaResult invalidUser(UserSelectorArg userSelectorArg) {
        if (userSelectorArg != null) {
            return new CustomQuotaResult().withTagAndInvalidUser(Tag.INVALID_USER, userSelectorArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static CustomQuotaResult success(UserCustomQuotaResult userCustomQuotaResult) {
        if (userCustomQuotaResult != null) {
            return new CustomQuotaResult().withTagAndSuccess(Tag.SUCCESS, userCustomQuotaResult);
        }
        jk.m6316("Value is null");
        return null;
    }

    private CustomQuotaResult withTag(Tag tag) {
        CustomQuotaResult customQuotaResult = new CustomQuotaResult();
        customQuotaResult._tag = tag;
        return customQuotaResult;
    }

    private CustomQuotaResult withTagAndInvalidUser(Tag tag, UserSelectorArg userSelectorArg) {
        CustomQuotaResult customQuotaResult = new CustomQuotaResult();
        customQuotaResult._tag = tag;
        customQuotaResult.invalidUserValue = userSelectorArg;
        return customQuotaResult;
    }

    private CustomQuotaResult withTagAndSuccess(Tag tag, UserCustomQuotaResult userCustomQuotaResult) {
        CustomQuotaResult customQuotaResult = new CustomQuotaResult();
        customQuotaResult._tag = tag;
        customQuotaResult.successValue = userCustomQuotaResult;
        return customQuotaResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof CustomQuotaResult)) {
            CustomQuotaResult customQuotaResult = (CustomQuotaResult) obj;
            Tag tag = this._tag;
            if (tag == customQuotaResult._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$CustomQuotaResult$Tag[tag.ordinal()];
                if (i2 == 1) {
                    UserCustomQuotaResult userCustomQuotaResult = this.successValue;
                    UserCustomQuotaResult userCustomQuotaResult2 = customQuotaResult.successValue;
                    if (userCustomQuotaResult == userCustomQuotaResult2 || userCustomQuotaResult.equals(userCustomQuotaResult2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    UserSelectorArg userSelectorArg = this.invalidUserValue;
                    UserSelectorArg userSelectorArg2 = customQuotaResult.invalidUserValue;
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

    public UserCustomQuotaResult getSuccessValue() {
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
