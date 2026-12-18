package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.secondaryemails.SecondaryEmail;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AddSecondaryEmailResult {
    public static final AddSecondaryEmailResult OTHER = new AddSecondaryEmailResult().withTag(Tag.OTHER);
    private Tag _tag;
    private String alreadyOwnedByUserValue;
    private String alreadyPendingValue;
    private String rateLimitedValue;
    private String reachedLimitValue;
    private SecondaryEmail successValue;
    private String tooManyUpdatesValue;
    private String transientErrorValue;
    private String unavailableValue;
    private String unknownErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.AddSecondaryEmailResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[Tag.UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[Tag.ALREADY_PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[Tag.ALREADY_OWNED_BY_USER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[Tag.REACHED_LIMIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[Tag.TRANSIENT_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[Tag.TOO_MANY_UPDATES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[Tag.UNKNOWN_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[Tag.RATE_LIMITED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[Tag.OTHER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<AddSecondaryEmailResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AddSecondaryEmailResult deserialize(f61 f61Var) {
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
            AddSecondaryEmailResult success = "success".equals(readTag) ? AddSecondaryEmailResult.success(SecondaryEmail.Serializer.INSTANCE.deserialize(f61Var, true)) : "unavailable".equals(readTag) ? AddSecondaryEmailResult.unavailable((String) f30.m5273("unavailable", f61Var, f61Var)) : "already_pending".equals(readTag) ? AddSecondaryEmailResult.alreadyPending((String) f30.m5273("already_pending", f61Var, f61Var)) : "already_owned_by_user".equals(readTag) ? AddSecondaryEmailResult.alreadyOwnedByUser((String) f30.m5273("already_owned_by_user", f61Var, f61Var)) : "reached_limit".equals(readTag) ? AddSecondaryEmailResult.reachedLimit((String) f30.m5273("reached_limit", f61Var, f61Var)) : "transient_error".equals(readTag) ? AddSecondaryEmailResult.transientError((String) f30.m5273("transient_error", f61Var, f61Var)) : "too_many_updates".equals(readTag) ? AddSecondaryEmailResult.tooManyUpdates((String) f30.m5273("too_many_updates", f61Var, f61Var)) : "unknown_error".equals(readTag) ? AddSecondaryEmailResult.unknownError((String) f30.m5273("unknown_error", f61Var, f61Var)) : "rate_limited".equals(readTag) ? AddSecondaryEmailResult.rateLimited((String) f30.m5273("rate_limited", f61Var, f61Var)) : AddSecondaryEmailResult.OTHER;
            if (z) {
                return success;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return success;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AddSecondaryEmailResult addSecondaryEmailResult, w51 w51Var) {
            StoneSerializer<String> string;
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[addSecondaryEmailResult.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("success", w51Var);
                    SecondaryEmail.Serializer.INSTANCE.serialize(addSecondaryEmailResult.successValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("unavailable", w51Var);
                    w51Var.mo5803("unavailable");
                    string = StoneSerializers.string();
                    str = addSecondaryEmailResult.unavailableValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 3:
                    w51Var.mo5816();
                    writeTag("already_pending", w51Var);
                    w51Var.mo5803("already_pending");
                    string = StoneSerializers.string();
                    str = addSecondaryEmailResult.alreadyPendingValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 4:
                    w51Var.mo5816();
                    writeTag("already_owned_by_user", w51Var);
                    w51Var.mo5803("already_owned_by_user");
                    string = StoneSerializers.string();
                    str = addSecondaryEmailResult.alreadyOwnedByUserValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 5:
                    w51Var.mo5816();
                    writeTag("reached_limit", w51Var);
                    w51Var.mo5803("reached_limit");
                    string = StoneSerializers.string();
                    str = addSecondaryEmailResult.reachedLimitValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 6:
                    w51Var.mo5816();
                    writeTag("transient_error", w51Var);
                    w51Var.mo5803("transient_error");
                    string = StoneSerializers.string();
                    str = addSecondaryEmailResult.transientErrorValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 7:
                    w51Var.mo5816();
                    writeTag("too_many_updates", w51Var);
                    w51Var.mo5803("too_many_updates");
                    string = StoneSerializers.string();
                    str = addSecondaryEmailResult.tooManyUpdatesValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 8:
                    w51Var.mo5816();
                    writeTag("unknown_error", w51Var);
                    w51Var.mo5803("unknown_error");
                    string = StoneSerializers.string();
                    str = addSecondaryEmailResult.unknownErrorValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 9:
                    w51Var.mo5816();
                    writeTag("rate_limited", w51Var);
                    w51Var.mo5803("rate_limited");
                    string = StoneSerializers.string();
                    str = addSecondaryEmailResult.rateLimitedValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                default:
                    w51Var.mo5811("other");
                    return;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        SUCCESS,
        UNAVAILABLE,
        ALREADY_PENDING,
        ALREADY_OWNED_BY_USER,
        REACHED_LIMIT,
        TRANSIENT_ERROR,
        TOO_MANY_UPDATES,
        UNKNOWN_ERROR,
        RATE_LIMITED,
        OTHER
    }

    private AddSecondaryEmailResult() {
    }

    public static AddSecondaryEmailResult alreadyOwnedByUser(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new AddSecondaryEmailResult().withTagAndAlreadyOwnedByUser(Tag.ALREADY_OWNED_BY_USER, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static AddSecondaryEmailResult alreadyPending(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new AddSecondaryEmailResult().withTagAndAlreadyPending(Tag.ALREADY_PENDING, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static AddSecondaryEmailResult rateLimited(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new AddSecondaryEmailResult().withTagAndRateLimited(Tag.RATE_LIMITED, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static AddSecondaryEmailResult reachedLimit(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new AddSecondaryEmailResult().withTagAndReachedLimit(Tag.REACHED_LIMIT, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static AddSecondaryEmailResult success(SecondaryEmail secondaryEmail) {
        if (secondaryEmail != null) {
            return new AddSecondaryEmailResult().withTagAndSuccess(Tag.SUCCESS, secondaryEmail);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static AddSecondaryEmailResult tooManyUpdates(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new AddSecondaryEmailResult().withTagAndTooManyUpdates(Tag.TOO_MANY_UPDATES, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static AddSecondaryEmailResult transientError(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new AddSecondaryEmailResult().withTagAndTransientError(Tag.TRANSIENT_ERROR, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static AddSecondaryEmailResult unavailable(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new AddSecondaryEmailResult().withTagAndUnavailable(Tag.UNAVAILABLE, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static AddSecondaryEmailResult unknownError(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new AddSecondaryEmailResult().withTagAndUnknownError(Tag.UNKNOWN_ERROR, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private AddSecondaryEmailResult withTag(Tag tag) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        return addSecondaryEmailResult;
    }

    private AddSecondaryEmailResult withTagAndAlreadyOwnedByUser(Tag tag, String str) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        addSecondaryEmailResult.alreadyOwnedByUserValue = str;
        return addSecondaryEmailResult;
    }

    private AddSecondaryEmailResult withTagAndAlreadyPending(Tag tag, String str) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        addSecondaryEmailResult.alreadyPendingValue = str;
        return addSecondaryEmailResult;
    }

    private AddSecondaryEmailResult withTagAndRateLimited(Tag tag, String str) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        addSecondaryEmailResult.rateLimitedValue = str;
        return addSecondaryEmailResult;
    }

    private AddSecondaryEmailResult withTagAndReachedLimit(Tag tag, String str) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        addSecondaryEmailResult.reachedLimitValue = str;
        return addSecondaryEmailResult;
    }

    private AddSecondaryEmailResult withTagAndSuccess(Tag tag, SecondaryEmail secondaryEmail) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        addSecondaryEmailResult.successValue = secondaryEmail;
        return addSecondaryEmailResult;
    }

    private AddSecondaryEmailResult withTagAndTooManyUpdates(Tag tag, String str) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        addSecondaryEmailResult.tooManyUpdatesValue = str;
        return addSecondaryEmailResult;
    }

    private AddSecondaryEmailResult withTagAndTransientError(Tag tag, String str) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        addSecondaryEmailResult.transientErrorValue = str;
        return addSecondaryEmailResult;
    }

    private AddSecondaryEmailResult withTagAndUnavailable(Tag tag, String str) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        addSecondaryEmailResult.unavailableValue = str;
        return addSecondaryEmailResult;
    }

    private AddSecondaryEmailResult withTagAndUnknownError(Tag tag, String str) {
        AddSecondaryEmailResult addSecondaryEmailResult = new AddSecondaryEmailResult();
        addSecondaryEmailResult._tag = tag;
        addSecondaryEmailResult.unknownErrorValue = str;
        return addSecondaryEmailResult;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof AddSecondaryEmailResult)) {
            AddSecondaryEmailResult addSecondaryEmailResult = (AddSecondaryEmailResult) obj;
            Tag tag = this._tag;
            if (tag == addSecondaryEmailResult._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$AddSecondaryEmailResult$Tag[tag.ordinal()]) {
                    case 1:
                        SecondaryEmail secondaryEmail = this.successValue;
                        SecondaryEmail secondaryEmail2 = addSecondaryEmailResult.successValue;
                        if (secondaryEmail == secondaryEmail2 || secondaryEmail.equals(secondaryEmail2)) {
                            return true;
                        }
                        break;
                    case 2:
                        String str = this.unavailableValue;
                        String str2 = addSecondaryEmailResult.unavailableValue;
                        if (str == str2 || str.equals(str2)) {
                            return true;
                        }
                        break;
                    case 3:
                        String str3 = this.alreadyPendingValue;
                        String str4 = addSecondaryEmailResult.alreadyPendingValue;
                        if (str3 == str4 || str3.equals(str4)) {
                            return true;
                        }
                        break;
                    case 4:
                        String str5 = this.alreadyOwnedByUserValue;
                        String str6 = addSecondaryEmailResult.alreadyOwnedByUserValue;
                        if (str5 == str6 || str5.equals(str6)) {
                            return true;
                        }
                        break;
                    case 5:
                        String str7 = this.reachedLimitValue;
                        String str8 = addSecondaryEmailResult.reachedLimitValue;
                        if (str7 == str8 || str7.equals(str8)) {
                            return true;
                        }
                        break;
                    case 6:
                        String str9 = this.transientErrorValue;
                        String str10 = addSecondaryEmailResult.transientErrorValue;
                        if (str9 == str10 || str9.equals(str10)) {
                            return true;
                        }
                        break;
                    case 7:
                        String str11 = this.tooManyUpdatesValue;
                        String str12 = addSecondaryEmailResult.tooManyUpdatesValue;
                        if (str11 == str12 || str11.equals(str12)) {
                            return true;
                        }
                        break;
                    case 8:
                        String str13 = this.unknownErrorValue;
                        String str14 = addSecondaryEmailResult.unknownErrorValue;
                        if (str13 == str14 || str13.equals(str14)) {
                            return true;
                        }
                        break;
                    case 9:
                        String str15 = this.rateLimitedValue;
                        String str16 = addSecondaryEmailResult.rateLimitedValue;
                        if (str15 == str16 || str15.equals(str16)) {
                            return true;
                        }
                        break;
                    case 10:
                        return true;
                }
            }
        }
        return false;
    }

    public String getAlreadyOwnedByUserValue() {
        Tag tag = this._tag;
        if (tag == Tag.ALREADY_OWNED_BY_USER) {
            return this.alreadyOwnedByUserValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ALREADY_OWNED_BY_USER, but was Tag.");
        return null;
    }

    public String getAlreadyPendingValue() {
        Tag tag = this._tag;
        if (tag == Tag.ALREADY_PENDING) {
            return this.alreadyPendingValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ALREADY_PENDING, but was Tag.");
        return null;
    }

    public String getRateLimitedValue() {
        Tag tag = this._tag;
        if (tag == Tag.RATE_LIMITED) {
            return this.rateLimitedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.RATE_LIMITED, but was Tag.");
        return null;
    }

    public String getReachedLimitValue() {
        Tag tag = this._tag;
        if (tag == Tag.REACHED_LIMIT) {
            return this.reachedLimitValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.REACHED_LIMIT, but was Tag.");
        return null;
    }

    public SecondaryEmail getSuccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.SUCCESS) {
            return this.successValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SUCCESS, but was Tag.");
        return null;
    }

    public String getTooManyUpdatesValue() {
        Tag tag = this._tag;
        if (tag == Tag.TOO_MANY_UPDATES) {
            return this.tooManyUpdatesValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TOO_MANY_UPDATES, but was Tag.");
        return null;
    }

    public String getTransientErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.TRANSIENT_ERROR) {
            return this.transientErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TRANSIENT_ERROR, but was Tag.");
        return null;
    }

    public String getUnavailableValue() {
        Tag tag = this._tag;
        if (tag == Tag.UNAVAILABLE) {
            return this.unavailableValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.UNAVAILABLE, but was Tag.");
        return null;
    }

    public String getUnknownErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.UNKNOWN_ERROR) {
            return this.unknownErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.UNKNOWN_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.successValue, this.unavailableValue, this.alreadyPendingValue, this.alreadyOwnedByUserValue, this.reachedLimitValue, this.transientErrorValue, this.tooManyUpdatesValue, this.unknownErrorValue, this.rateLimitedValue});
    }

    public boolean isAlreadyOwnedByUser() {
        return this._tag == Tag.ALREADY_OWNED_BY_USER;
    }

    public boolean isAlreadyPending() {
        return this._tag == Tag.ALREADY_PENDING;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isRateLimited() {
        return this._tag == Tag.RATE_LIMITED;
    }

    public boolean isReachedLimit() {
        return this._tag == Tag.REACHED_LIMIT;
    }

    public boolean isSuccess() {
        return this._tag == Tag.SUCCESS;
    }

    public boolean isTooManyUpdates() {
        return this._tag == Tag.TOO_MANY_UPDATES;
    }

    public boolean isTransientError() {
        return this._tag == Tag.TRANSIENT_ERROR;
    }

    public boolean isUnavailable() {
        return this._tag == Tag.UNAVAILABLE;
    }

    public boolean isUnknownError() {
        return this._tag == Tag.UNKNOWN_ERROR;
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
