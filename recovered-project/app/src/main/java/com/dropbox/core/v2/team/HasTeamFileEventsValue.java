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
public final class HasTeamFileEventsValue {
    public static final HasTeamFileEventsValue OTHER = new HasTeamFileEventsValue().withTag(Tag.OTHER);
    private Tag _tag;
    private Boolean enabledValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.HasTeamFileEventsValue$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$HasTeamFileEventsValue$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$HasTeamFileEventsValue$Tag = iArr;
            try {
                iArr[Tag.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$HasTeamFileEventsValue$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<HasTeamFileEventsValue> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public HasTeamFileEventsValue deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            HasTeamFileEventsValue hasTeamFileEventsValue;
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
                hasTeamFileEventsValue = HasTeamFileEventsValue.enabled(StoneSerializers.boolean_().deserialize(f61Var).booleanValue());
            } else {
                hasTeamFileEventsValue = HasTeamFileEventsValue.OTHER;
            }
            if (z) {
                return hasTeamFileEventsValue;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return hasTeamFileEventsValue;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(HasTeamFileEventsValue hasTeamFileEventsValue, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$HasTeamFileEventsValue$Tag[hasTeamFileEventsValue.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("enabled", w51Var);
            w51Var.mo5803("enabled");
            StoneSerializers.boolean_().serialize((StoneSerializer<Boolean>) hasTeamFileEventsValue.enabledValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        ENABLED,
        OTHER
    }

    private HasTeamFileEventsValue() {
    }

    public static HasTeamFileEventsValue enabled(boolean z) {
        return new HasTeamFileEventsValue().withTagAndEnabled(Tag.ENABLED, Boolean.valueOf(z));
    }

    private HasTeamFileEventsValue withTag(Tag tag) {
        HasTeamFileEventsValue hasTeamFileEventsValue = new HasTeamFileEventsValue();
        hasTeamFileEventsValue._tag = tag;
        return hasTeamFileEventsValue;
    }

    private HasTeamFileEventsValue withTagAndEnabled(Tag tag, Boolean bool) {
        HasTeamFileEventsValue hasTeamFileEventsValue = new HasTeamFileEventsValue();
        hasTeamFileEventsValue._tag = tag;
        hasTeamFileEventsValue.enabledValue = bool;
        return hasTeamFileEventsValue;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof HasTeamFileEventsValue)) {
            HasTeamFileEventsValue hasTeamFileEventsValue = (HasTeamFileEventsValue) obj;
            Tag tag = this._tag;
            if (tag == hasTeamFileEventsValue._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$HasTeamFileEventsValue$Tag[tag.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        return true;
                    }
                } else if (this.enabledValue == hasTeamFileEventsValue.enabledValue) {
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
