package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.ab2;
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
public final class ModifyTemplateError {
    private Tag _tag;
    private String templateNotFoundValue;
    public static final ModifyTemplateError RESTRICTED_CONTENT = new ModifyTemplateError().withTag(Tag.RESTRICTED_CONTENT);
    public static final ModifyTemplateError OTHER = new ModifyTemplateError().withTag(Tag.OTHER);
    public static final ModifyTemplateError CONFLICTING_PROPERTY_NAMES = new ModifyTemplateError().withTag(Tag.CONFLICTING_PROPERTY_NAMES);
    public static final ModifyTemplateError TOO_MANY_PROPERTIES = new ModifyTemplateError().withTag(Tag.TOO_MANY_PROPERTIES);
    public static final ModifyTemplateError TOO_MANY_TEMPLATES = new ModifyTemplateError().withTag(Tag.TOO_MANY_TEMPLATES);
    public static final ModifyTemplateError TEMPLATE_ATTRIBUTE_TOO_LARGE = new ModifyTemplateError().withTag(Tag.TEMPLATE_ATTRIBUTE_TOO_LARGE);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.fileproperties.ModifyTemplateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag = iArr;
            try {
                iArr[Tag.TEMPLATE_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag[Tag.RESTRICTED_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag[Tag.CONFLICTING_PROPERTY_NAMES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag[Tag.TOO_MANY_PROPERTIES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag[Tag.TOO_MANY_TEMPLATES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag[Tag.TEMPLATE_ATTRIBUTE_TOO_LARGE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ModifyTemplateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ModifyTemplateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            ModifyTemplateError modifyTemplateError;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag != null) {
                if ("template_not_found".equals(readTag)) {
                    modifyTemplateError = ModifyTemplateError.templateNotFound((String) f30.m5273("template_not_found", f61Var, f61Var));
                } else if ("restricted_content".equals(readTag)) {
                    modifyTemplateError = ModifyTemplateError.RESTRICTED_CONTENT;
                } else if ("other".equals(readTag)) {
                    modifyTemplateError = ModifyTemplateError.OTHER;
                } else if ("conflicting_property_names".equals(readTag)) {
                    modifyTemplateError = ModifyTemplateError.CONFLICTING_PROPERTY_NAMES;
                } else if ("too_many_properties".equals(readTag)) {
                    modifyTemplateError = ModifyTemplateError.TOO_MANY_PROPERTIES;
                } else if ("too_many_templates".equals(readTag)) {
                    modifyTemplateError = ModifyTemplateError.TOO_MANY_TEMPLATES;
                } else if ("template_attribute_too_large".equals(readTag)) {
                    modifyTemplateError = ModifyTemplateError.TEMPLATE_ATTRIBUTE_TOO_LARGE;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return modifyTemplateError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return modifyTemplateError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ModifyTemplateError modifyTemplateError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag[modifyTemplateError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("template_not_found", w51Var);
                    w51Var.mo5803("template_not_found");
                    StoneSerializers.string().serialize((StoneSerializer<String>) modifyTemplateError.templateNotFoundValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    str = "restricted_content";
                    break;
                case 3:
                    str = "other";
                    break;
                case 4:
                    str = "conflicting_property_names";
                    break;
                case 5:
                    str = "too_many_properties";
                    break;
                case 6:
                    str = "too_many_templates";
                    break;
                case 7:
                    str = "template_attribute_too_large";
                    break;
                default:
                    ab2.m3406(modifyTemplateError.tag(), "Unrecognized tag: ");
                    return;
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        TEMPLATE_NOT_FOUND,
        RESTRICTED_CONTENT,
        OTHER,
        CONFLICTING_PROPERTY_NAMES,
        TOO_MANY_PROPERTIES,
        TOO_MANY_TEMPLATES,
        TEMPLATE_ATTRIBUTE_TOO_LARGE
    }

    private ModifyTemplateError() {
    }

    public static ModifyTemplateError templateNotFound(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() < 1) {
            str2 = "String is shorter than 1";
        } else {
            if (Pattern.matches("(/|ptid:).*", str)) {
                return new ModifyTemplateError().withTagAndTemplateNotFound(Tag.TEMPLATE_NOT_FOUND, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private ModifyTemplateError withTag(Tag tag) {
        ModifyTemplateError modifyTemplateError = new ModifyTemplateError();
        modifyTemplateError._tag = tag;
        return modifyTemplateError;
    }

    private ModifyTemplateError withTagAndTemplateNotFound(Tag tag, String str) {
        ModifyTemplateError modifyTemplateError = new ModifyTemplateError();
        modifyTemplateError._tag = tag;
        modifyTemplateError.templateNotFoundValue = str;
        return modifyTemplateError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ModifyTemplateError)) {
            ModifyTemplateError modifyTemplateError = (ModifyTemplateError) obj;
            Tag tag = this._tag;
            if (tag == modifyTemplateError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$ModifyTemplateError$Tag[tag.ordinal()]) {
                    case 1:
                        String str = this.templateNotFoundValue;
                        String str2 = modifyTemplateError.templateNotFoundValue;
                        if (str == str2 || str.equals(str2)) {
                            return true;
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                }
            }
        }
        return false;
    }

    public String getTemplateNotFoundValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEMPLATE_NOT_FOUND) {
            return this.templateNotFoundValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEMPLATE_NOT_FOUND, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.templateNotFoundValue});
    }

    public boolean isConflictingPropertyNames() {
        return this._tag == Tag.CONFLICTING_PROPERTY_NAMES;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isRestrictedContent() {
        return this._tag == Tag.RESTRICTED_CONTENT;
    }

    public boolean isTemplateAttributeTooLarge() {
        return this._tag == Tag.TEMPLATE_ATTRIBUTE_TOO_LARGE;
    }

    public boolean isTemplateNotFound() {
        return this._tag == Tag.TEMPLATE_NOT_FOUND;
    }

    public boolean isTooManyProperties() {
        return this._tag == Tag.TOO_MANY_PROPERTIES;
    }

    public boolean isTooManyTemplates() {
        return this._tag == Tag.TOO_MANY_TEMPLATES;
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
