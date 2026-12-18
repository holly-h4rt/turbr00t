package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.teamlog.DurationLogInfo;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class WebSessionsIdleLengthPolicy {
    private Tag _tag;
    private DurationLogInfo definedValue;
    public static final WebSessionsIdleLengthPolicy UNDEFINED = new WebSessionsIdleLengthPolicy().withTag(Tag.UNDEFINED);
    public static final WebSessionsIdleLengthPolicy OTHER = new WebSessionsIdleLengthPolicy().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.WebSessionsIdleLengthPolicy$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$WebSessionsIdleLengthPolicy$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$WebSessionsIdleLengthPolicy$Tag = iArr;
            try {
                iArr[Tag.DEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$WebSessionsIdleLengthPolicy$Tag[Tag.UNDEFINED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$WebSessionsIdleLengthPolicy$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<WebSessionsIdleLengthPolicy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public WebSessionsIdleLengthPolicy deserialize(f61 f61Var) {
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
            WebSessionsIdleLengthPolicy defined = "defined".equals(readTag) ? WebSessionsIdleLengthPolicy.defined(DurationLogInfo.Serializer.INSTANCE.deserialize(f61Var, true)) : "undefined".equals(readTag) ? WebSessionsIdleLengthPolicy.UNDEFINED : WebSessionsIdleLengthPolicy.OTHER;
            if (z) {
                return defined;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return defined;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$WebSessionsIdleLengthPolicy$Tag[webSessionsIdleLengthPolicy.tag().ordinal()];
            if (i2 != 1) {
                w51Var.mo5811(i2 != 2 ? "other" : "undefined");
                return;
            }
            w51Var.mo5816();
            writeTag("defined", w51Var);
            DurationLogInfo.Serializer.INSTANCE.serialize(webSessionsIdleLengthPolicy.definedValue, w51Var, true);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        DEFINED,
        UNDEFINED,
        OTHER
    }

    private WebSessionsIdleLengthPolicy() {
    }

    public static WebSessionsIdleLengthPolicy defined(DurationLogInfo durationLogInfo) {
        if (durationLogInfo != null) {
            return new WebSessionsIdleLengthPolicy().withTagAndDefined(Tag.DEFINED, durationLogInfo);
        }
        jk.m6316("Value is null");
        return null;
    }

    private WebSessionsIdleLengthPolicy withTag(Tag tag) {
        WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy = new WebSessionsIdleLengthPolicy();
        webSessionsIdleLengthPolicy._tag = tag;
        return webSessionsIdleLengthPolicy;
    }

    private WebSessionsIdleLengthPolicy withTagAndDefined(Tag tag, DurationLogInfo durationLogInfo) {
        WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy = new WebSessionsIdleLengthPolicy();
        webSessionsIdleLengthPolicy._tag = tag;
        webSessionsIdleLengthPolicy.definedValue = durationLogInfo;
        return webSessionsIdleLengthPolicy;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof WebSessionsIdleLengthPolicy)) {
            WebSessionsIdleLengthPolicy webSessionsIdleLengthPolicy = (WebSessionsIdleLengthPolicy) obj;
            Tag tag = this._tag;
            if (tag == webSessionsIdleLengthPolicy._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$WebSessionsIdleLengthPolicy$Tag[tag.ordinal()];
                if (i2 == 1) {
                    DurationLogInfo durationLogInfo = this.definedValue;
                    DurationLogInfo durationLogInfo2 = webSessionsIdleLengthPolicy.definedValue;
                    if (durationLogInfo == durationLogInfo2 || durationLogInfo.equals(durationLogInfo2)) {
                        return true;
                    }
                } else if (i2 == 2 || i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public DurationLogInfo getDefinedValue() {
        Tag tag = this._tag;
        if (tag == Tag.DEFINED) {
            return this.definedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.DEFINED, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.definedValue});
    }

    public boolean isDefined() {
        return this._tag == Tag.DEFINED;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isUndefined() {
        return this._tag == Tag.UNDEFINED;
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
