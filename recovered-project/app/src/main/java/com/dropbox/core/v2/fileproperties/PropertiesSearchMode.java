package com.dropbox.core.v2.fileproperties;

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

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class PropertiesSearchMode {
    public static final PropertiesSearchMode OTHER = new PropertiesSearchMode().withTag(Tag.OTHER);
    private Tag _tag;
    private String fieldNameValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.fileproperties.PropertiesSearchMode$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchMode$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchMode$Tag = iArr;
            try {
                iArr[Tag.FIELD_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchMode$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PropertiesSearchMode> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PropertiesSearchMode deserialize(f61 f61Var) {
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
            PropertiesSearchMode fieldName = "field_name".equals(readTag) ? PropertiesSearchMode.fieldName((String) f30.m5273("field_name", f61Var, f61Var)) : PropertiesSearchMode.OTHER;
            if (z) {
                return fieldName;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return fieldName;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PropertiesSearchMode propertiesSearchMode, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchMode$Tag[propertiesSearchMode.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("field_name", w51Var);
            w51Var.mo5803("field_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) propertiesSearchMode.fieldNameValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        FIELD_NAME,
        OTHER
    }

    private PropertiesSearchMode() {
    }

    public static PropertiesSearchMode fieldName(String str) {
        if (str != null) {
            return new PropertiesSearchMode().withTagAndFieldName(Tag.FIELD_NAME, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private PropertiesSearchMode withTag(Tag tag) {
        PropertiesSearchMode propertiesSearchMode = new PropertiesSearchMode();
        propertiesSearchMode._tag = tag;
        return propertiesSearchMode;
    }

    private PropertiesSearchMode withTagAndFieldName(Tag tag, String str) {
        PropertiesSearchMode propertiesSearchMode = new PropertiesSearchMode();
        propertiesSearchMode._tag = tag;
        propertiesSearchMode.fieldNameValue = str;
        return propertiesSearchMode;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof PropertiesSearchMode)) {
            PropertiesSearchMode propertiesSearchMode = (PropertiesSearchMode) obj;
            Tag tag = this._tag;
            if (tag == propertiesSearchMode._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchMode$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str = this.fieldNameValue;
                    String str2 = propertiesSearchMode.fieldNameValue;
                    if (str == str2 || str.equals(str2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getFieldNameValue() {
        Tag tag = this._tag;
        if (tag == Tag.FIELD_NAME) {
            return this.fieldNameValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FIELD_NAME, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.fieldNameValue});
    }

    public boolean isFieldName() {
        return this._tag == Tag.FIELD_NAME;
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
