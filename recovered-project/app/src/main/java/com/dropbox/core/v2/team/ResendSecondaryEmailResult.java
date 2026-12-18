package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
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
public final class ResendSecondaryEmailResult {
    public static final ResendSecondaryEmailResult OTHER = new ResendSecondaryEmailResult().withTag(Tag.OTHER);
    private Tag _tag;
    private String notPendingValue;
    private String rateLimitedValue;
    private String successValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.ResendSecondaryEmailResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$ResendSecondaryEmailResult$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$ResendSecondaryEmailResult$Tag = iArr;
            try {
                iArr[Tag.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$ResendSecondaryEmailResult$Tag[Tag.NOT_PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$ResendSecondaryEmailResult$Tag[Tag.RATE_LIMITED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$ResendSecondaryEmailResult$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ResendSecondaryEmailResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ResendSecondaryEmailResult deserialize(f61 f61Var) {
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
            ResendSecondaryEmailResult success = "success".equals(readTag) ? ResendSecondaryEmailResult.success((String) f30.m5273("success", f61Var, f61Var)) : "not_pending".equals(readTag) ? ResendSecondaryEmailResult.notPending((String) f30.m5273("not_pending", f61Var, f61Var)) : "rate_limited".equals(readTag) ? ResendSecondaryEmailResult.rateLimited((String) f30.m5273("rate_limited", f61Var, f61Var)) : ResendSecondaryEmailResult.OTHER;
            if (z) {
                return success;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return success;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ResendSecondaryEmailResult resendSecondaryEmailResult, w51 w51Var) {
            StoneSerializer<String> string;
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$ResendSecondaryEmailResult$Tag[resendSecondaryEmailResult.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("success", w51Var);
                w51Var.mo5803("success");
                string = StoneSerializers.string();
                str = resendSecondaryEmailResult.successValue;
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("not_pending", w51Var);
                w51Var.mo5803("not_pending");
                string = StoneSerializers.string();
                str = resendSecondaryEmailResult.notPendingValue;
            } else {
                if (i2 != 3) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("rate_limited", w51Var);
                w51Var.mo5803("rate_limited");
                string = StoneSerializers.string();
                str = resendSecondaryEmailResult.rateLimitedValue;
            }
            string.serialize((StoneSerializer<String>) str, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        SUCCESS,
        NOT_PENDING,
        RATE_LIMITED,
        OTHER
    }

    private ResendSecondaryEmailResult() {
    }

    public static ResendSecondaryEmailResult notPending(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new ResendSecondaryEmailResult().withTagAndNotPending(Tag.NOT_PENDING, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static ResendSecondaryEmailResult rateLimited(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new ResendSecondaryEmailResult().withTagAndRateLimited(Tag.RATE_LIMITED, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static ResendSecondaryEmailResult success(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new ResendSecondaryEmailResult().withTagAndSuccess(Tag.SUCCESS, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private ResendSecondaryEmailResult withTag(Tag tag) {
        ResendSecondaryEmailResult resendSecondaryEmailResult = new ResendSecondaryEmailResult();
        resendSecondaryEmailResult._tag = tag;
        return resendSecondaryEmailResult;
    }

    private ResendSecondaryEmailResult withTagAndNotPending(Tag tag, String str) {
        ResendSecondaryEmailResult resendSecondaryEmailResult = new ResendSecondaryEmailResult();
        resendSecondaryEmailResult._tag = tag;
        resendSecondaryEmailResult.notPendingValue = str;
        return resendSecondaryEmailResult;
    }

    private ResendSecondaryEmailResult withTagAndRateLimited(Tag tag, String str) {
        ResendSecondaryEmailResult resendSecondaryEmailResult = new ResendSecondaryEmailResult();
        resendSecondaryEmailResult._tag = tag;
        resendSecondaryEmailResult.rateLimitedValue = str;
        return resendSecondaryEmailResult;
    }

    private ResendSecondaryEmailResult withTagAndSuccess(Tag tag, String str) {
        ResendSecondaryEmailResult resendSecondaryEmailResult = new ResendSecondaryEmailResult();
        resendSecondaryEmailResult._tag = tag;
        resendSecondaryEmailResult.successValue = str;
        return resendSecondaryEmailResult;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ResendSecondaryEmailResult)) {
            ResendSecondaryEmailResult resendSecondaryEmailResult = (ResendSecondaryEmailResult) obj;
            Tag tag = this._tag;
            if (tag == resendSecondaryEmailResult._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$ResendSecondaryEmailResult$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.successValue;
                    String str2 = resendSecondaryEmailResult.successValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    String str3 = this.notPendingValue;
                    String str4 = resendSecondaryEmailResult.notPendingValue;
                    if (str3 == str4 || str3.equals(str4)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    String str5 = this.rateLimitedValue;
                    String str6 = resendSecondaryEmailResult.rateLimitedValue;
                    if (str5 == str6 || str5.equals(str6)) {
                        return true;
                    }
                } else if (i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getNotPendingValue() {
        Tag tag = this._tag;
        if (tag == Tag.NOT_PENDING) {
            return this.notPendingValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.NOT_PENDING, but was Tag.");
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

    public String getSuccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.SUCCESS) {
            return this.successValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SUCCESS, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.successValue, this.notPendingValue, this.rateLimitedValue});
    }

    public boolean isNotPending() {
        return this._tag == Tag.NOT_PENDING;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isRateLimited() {
        return this._tag == Tag.RATE_LIMITED;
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
