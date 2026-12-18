package com.dropbox.core.v2.users;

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
/* loaded from: classes2.dex */
public final class PaperAsFilesValue {
    public static final PaperAsFilesValue OTHER = new PaperAsFilesValue().withTag(Tag.OTHER);
    private Tag _tag;
    private Boolean enabledValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.users.PaperAsFilesValue$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$users$PaperAsFilesValue$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$users$PaperAsFilesValue$Tag = iArr;
            try {
                iArr[Tag.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$users$PaperAsFilesValue$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<PaperAsFilesValue> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PaperAsFilesValue deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            PaperAsFilesValue paperAsFilesValue;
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
            if ("enabled".equals(readTag)) {
                StoneSerializer.expectField("enabled", f61Var);
                paperAsFilesValue = PaperAsFilesValue.enabled(StoneSerializers.boolean_().deserialize(f61Var).booleanValue());
            } else {
                paperAsFilesValue = PaperAsFilesValue.OTHER;
            }
            if (z) {
                return paperAsFilesValue;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return paperAsFilesValue;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PaperAsFilesValue paperAsFilesValue, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$users$PaperAsFilesValue$Tag[paperAsFilesValue.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("enabled", w51Var);
            w51Var.mo5803("enabled");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) paperAsFilesValue.enabledValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum Tag {
        ENABLED,
        OTHER
    }

    private PaperAsFilesValue() {
    }

    public static PaperAsFilesValue enabled(boolean z) {
        return new PaperAsFilesValue().withTagAndEnabled(Tag.ENABLED, Boolean.valueOf(z));
    }

    private PaperAsFilesValue withTag(Tag tag) {
        PaperAsFilesValue paperAsFilesValue = new PaperAsFilesValue();
        paperAsFilesValue._tag = tag;
        return paperAsFilesValue;
    }

    private PaperAsFilesValue withTagAndEnabled(Tag tag, Boolean bool) {
        PaperAsFilesValue paperAsFilesValue = new PaperAsFilesValue();
        paperAsFilesValue._tag = tag;
        paperAsFilesValue.enabledValue = bool;
        return paperAsFilesValue;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof PaperAsFilesValue)) {
            PaperAsFilesValue paperAsFilesValue = (PaperAsFilesValue) obj;
            Tag tag = this._tag;
            if (tag == paperAsFilesValue._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$users$PaperAsFilesValue$Tag[tag.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        return true;
                    }
                } else if (this.enabledValue == paperAsFilesValue.enabledValue) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean getEnabledValue() {
        Tag tag = this._tag;
        if (tag == Tag.ENABLED) {
            return this.enabledValue.booleanValue();
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ENABLED, but was Tag.");
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.enabledValue});
    }

    public boolean isEnabled() {
        return this._tag == Tag.ENABLED;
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
