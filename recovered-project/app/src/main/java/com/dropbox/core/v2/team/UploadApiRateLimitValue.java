package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class UploadApiRateLimitValue {
    private Tag _tag;
    private Long limitValue;
    public static final UploadApiRateLimitValue UNLIMITED = new UploadApiRateLimitValue().withTag(Tag.UNLIMITED);
    public static final UploadApiRateLimitValue OTHER = new UploadApiRateLimitValue().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.UploadApiRateLimitValue$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$UploadApiRateLimitValue$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$UploadApiRateLimitValue$Tag = iArr;
            try {
                iArr[Tag.UNLIMITED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UploadApiRateLimitValue$Tag[Tag.LIMIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UploadApiRateLimitValue$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UploadApiRateLimitValue> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UploadApiRateLimitValue deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            UploadApiRateLimitValue uploadApiRateLimitValue;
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
            if ("unlimited".equals(readTag)) {
                uploadApiRateLimitValue = UploadApiRateLimitValue.UNLIMITED;
            } else if ("limit".equals(readTag)) {
                StoneSerializer.expectField("limit", f61Var);
                uploadApiRateLimitValue = UploadApiRateLimitValue.limit(StoneSerializers.uInt32().deserialize(f61Var).longValue());
            } else {
                uploadApiRateLimitValue = UploadApiRateLimitValue.OTHER;
            }
            if (z) {
                return uploadApiRateLimitValue;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return uploadApiRateLimitValue;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UploadApiRateLimitValue uploadApiRateLimitValue, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$UploadApiRateLimitValue$Tag[uploadApiRateLimitValue.tag().ordinal()];
            if (i2 == 1) {
                str = "unlimited";
            } else {
                if (i2 == 2) {
                    w51Var.mo5816();
                    writeTag("limit", w51Var);
                    w51Var.mo5803("limit");
                    StoneSerializers.uInt32().serialize((StoneSerializer<Long>) uploadApiRateLimitValue.limitValue, w51Var);
                    w51Var.mo5798();
                    return;
                }
                str = "other";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        UNLIMITED,
        LIMIT,
        OTHER
    }

    private UploadApiRateLimitValue() {
    }

    public static UploadApiRateLimitValue limit(long j) {
        return new UploadApiRateLimitValue().withTagAndLimit(Tag.LIMIT, Long.valueOf(j));
    }

    private UploadApiRateLimitValue withTag(Tag tag) {
        UploadApiRateLimitValue uploadApiRateLimitValue = new UploadApiRateLimitValue();
        uploadApiRateLimitValue._tag = tag;
        return uploadApiRateLimitValue;
    }

    private UploadApiRateLimitValue withTagAndLimit(Tag tag, Long l) {
        UploadApiRateLimitValue uploadApiRateLimitValue = new UploadApiRateLimitValue();
        uploadApiRateLimitValue._tag = tag;
        uploadApiRateLimitValue.limitValue = l;
        return uploadApiRateLimitValue;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UploadApiRateLimitValue)) {
            UploadApiRateLimitValue uploadApiRateLimitValue = (UploadApiRateLimitValue) obj;
            Tag tag = this._tag;
            if (tag == uploadApiRateLimitValue._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$UploadApiRateLimitValue$Tag[tag.ordinal()];
                if (i2 == 1) {
                    return true;
                }
                if (i2 != 2) {
                    if (i2 == 3) {
                        return true;
                    }
                } else if (this.limitValue == uploadApiRateLimitValue.limitValue) {
                    return true;
                }
            }
        }
        return false;
    }

    public long getLimitValue() {
        Tag tag = this._tag;
        if (tag == Tag.LIMIT) {
            return this.limitValue.longValue();
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.LIMIT, but was Tag.");
        return 0L;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.limitValue});
    }

    public boolean isLimit() {
        return this._tag == Tag.LIMIT;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isUnlimited() {
        return this._tag == Tag.UNLIMITED;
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
