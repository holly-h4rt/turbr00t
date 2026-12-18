package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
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
public final class RemoveCustomQuotaResult {
    public static final RemoveCustomQuotaResult OTHER = new RemoveCustomQuotaResult().withTag(Tag.OTHER);
    private Tag _tag;
    private UserSelectorArg invalidUserValue;
    private UserSelectorArg successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.RemoveCustomQuotaResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$RemoveCustomQuotaResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$RemoveCustomQuotaResult$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$RemoveCustomQuotaResult$Tag[Tag.INVALID_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$RemoveCustomQuotaResult$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RemoveCustomQuotaResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RemoveCustomQuotaResult deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            RemoveCustomQuotaResult removeCustomQuotaResult;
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
                StoneSerializer.expectField("success", f61Var);
                removeCustomQuotaResult = RemoveCustomQuotaResult.success(UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("invalid_user".equals(readTag)) {
                StoneSerializer.expectField("invalid_user", f61Var);
                removeCustomQuotaResult = RemoveCustomQuotaResult.invalidUser(UserSelectorArg.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                removeCustomQuotaResult = RemoveCustomQuotaResult.OTHER;
            }
            if (z) {
                return removeCustomQuotaResult;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return removeCustomQuotaResult;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RemoveCustomQuotaResult removeCustomQuotaResult, w51 w51Var) {
            UserSelectorArg.Serializer serializer;
            UserSelectorArg userSelectorArg;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$RemoveCustomQuotaResult$Tag[removeCustomQuotaResult.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                w51Var.mo5803("success");
                serializer = UserSelectorArg.Serializer.INSTANCE;
                userSelectorArg = removeCustomQuotaResult.successValue;
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("invalid_user", w51Var);
                w51Var.mo5803("invalid_user");
                serializer = UserSelectorArg.Serializer.INSTANCE;
                userSelectorArg = removeCustomQuotaResult.invalidUserValue;
            }
            serializer.serialize(userSelectorArg, w51Var);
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

    private RemoveCustomQuotaResult() {
    }

    public static RemoveCustomQuotaResult invalidUser(UserSelectorArg userSelectorArg) {
        if (userSelectorArg != null) {
            return new RemoveCustomQuotaResult().withTagAndInvalidUser(Tag.INVALID_USER, userSelectorArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static RemoveCustomQuotaResult success(UserSelectorArg userSelectorArg) {
        if (userSelectorArg != null) {
            return new RemoveCustomQuotaResult().withTagAndSuccess(Tag.SUCCESS, userSelectorArg);
        }
        jk.m6316("Value is null");
        return null;
    }

    private RemoveCustomQuotaResult withTag(Tag tag) {
        RemoveCustomQuotaResult removeCustomQuotaResult = new RemoveCustomQuotaResult();
        removeCustomQuotaResult._tag = tag;
        return removeCustomQuotaResult;
    }

    private RemoveCustomQuotaResult withTagAndInvalidUser(Tag tag, UserSelectorArg userSelectorArg) {
        RemoveCustomQuotaResult removeCustomQuotaResult = new RemoveCustomQuotaResult();
        removeCustomQuotaResult._tag = tag;
        removeCustomQuotaResult.invalidUserValue = userSelectorArg;
        return removeCustomQuotaResult;
    }

    private RemoveCustomQuotaResult withTagAndSuccess(Tag tag, UserSelectorArg userSelectorArg) {
        RemoveCustomQuotaResult removeCustomQuotaResult = new RemoveCustomQuotaResult();
        removeCustomQuotaResult._tag = tag;
        removeCustomQuotaResult.successValue = userSelectorArg;
        return removeCustomQuotaResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof RemoveCustomQuotaResult)) {
            RemoveCustomQuotaResult removeCustomQuotaResult = (RemoveCustomQuotaResult) obj;
            Tag tag = this._tag;
            if (tag == removeCustomQuotaResult._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$RemoveCustomQuotaResult$Tag[tag.ordinal()];
                if (i2 == 1) {
                    UserSelectorArg userSelectorArg = this.successValue;
                    UserSelectorArg userSelectorArg2 = removeCustomQuotaResult.successValue;
                    if (userSelectorArg == userSelectorArg2 || userSelectorArg.equals(userSelectorArg2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    UserSelectorArg userSelectorArg3 = this.invalidUserValue;
                    UserSelectorArg userSelectorArg4 = removeCustomQuotaResult.invalidUserValue;
                    if (userSelectorArg3 == userSelectorArg4 || userSelectorArg3.equals(userSelectorArg4)) {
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

    public UserSelectorArg getSuccessValue() {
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
