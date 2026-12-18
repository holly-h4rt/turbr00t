package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.fileproperties.LookUpPropertiesError;
import com.dropbox.core.v2.fileproperties.LookupError;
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
public final class UpdatePropertiesError {
    private Tag _tag;
    private LookupError pathValue;
    private LookUpPropertiesError propertyGroupLookupValue;
    private String templateNotFoundValue;
    public static final UpdatePropertiesError RESTRICTED_CONTENT = new UpdatePropertiesError().withTag(Tag.RESTRICTED_CONTENT);
    public static final UpdatePropertiesError OTHER = new UpdatePropertiesError().withTag(Tag.OTHER);
    public static final UpdatePropertiesError UNSUPPORTED_FOLDER = new UpdatePropertiesError().withTag(Tag.UNSUPPORTED_FOLDER);
    public static final UpdatePropertiesError PROPERTY_FIELD_TOO_LARGE = new UpdatePropertiesError().withTag(Tag.PROPERTY_FIELD_TOO_LARGE);
    public static final UpdatePropertiesError DOES_NOT_FIT_TEMPLATE = new UpdatePropertiesError().withTag(Tag.DOES_NOT_FIT_TEMPLATE);
    public static final UpdatePropertiesError DUPLICATE_PROPERTY_GROUPS = new UpdatePropertiesError().withTag(Tag.DUPLICATE_PROPERTY_GROUPS);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.fileproperties.UpdatePropertiesError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag = iArr;
            try {
                iArr[Tag.TEMPLATE_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[Tag.RESTRICTED_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[Tag.PATH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[Tag.UNSUPPORTED_FOLDER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[Tag.PROPERTY_FIELD_TOO_LARGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[Tag.DOES_NOT_FIT_TEMPLATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[Tag.DUPLICATE_PROPERTY_GROUPS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[Tag.PROPERTY_GROUP_LOOKUP.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UpdatePropertiesError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UpdatePropertiesError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            UpdatePropertiesError propertyGroupLookup;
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
                    propertyGroupLookup = UpdatePropertiesError.templateNotFound((String) f30.m5273("template_not_found", f61Var, f61Var));
                } else if ("restricted_content".equals(readTag)) {
                    propertyGroupLookup = UpdatePropertiesError.RESTRICTED_CONTENT;
                } else if ("other".equals(readTag)) {
                    propertyGroupLookup = UpdatePropertiesError.OTHER;
                } else if ("path".equals(readTag)) {
                    StoneSerializer.expectField("path", f61Var);
                    propertyGroupLookup = UpdatePropertiesError.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
                } else if ("unsupported_folder".equals(readTag)) {
                    propertyGroupLookup = UpdatePropertiesError.UNSUPPORTED_FOLDER;
                } else if ("property_field_too_large".equals(readTag)) {
                    propertyGroupLookup = UpdatePropertiesError.PROPERTY_FIELD_TOO_LARGE;
                } else if ("does_not_fit_template".equals(readTag)) {
                    propertyGroupLookup = UpdatePropertiesError.DOES_NOT_FIT_TEMPLATE;
                } else if ("duplicate_property_groups".equals(readTag)) {
                    propertyGroupLookup = UpdatePropertiesError.DUPLICATE_PROPERTY_GROUPS;
                } else if ("property_group_lookup".equals(readTag)) {
                    StoneSerializer.expectField("property_group_lookup", f61Var);
                    propertyGroupLookup = UpdatePropertiesError.propertyGroupLookup(LookUpPropertiesError.Serializer.INSTANCE.deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return propertyGroupLookup;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return propertyGroupLookup;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UpdatePropertiesError updatePropertiesError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[updatePropertiesError.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("template_not_found", w51Var);
                    w51Var.mo5803("template_not_found");
                    StoneSerializers.string().serialize((StoneSerializer<String>) updatePropertiesError.templateNotFoundValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    str = "restricted_content";
                    break;
                case 3:
                    str = "other";
                    break;
                case 4:
                    w51Var.mo5816();
                    writeTag("path", w51Var);
                    w51Var.mo5803("path");
                    LookupError.Serializer.INSTANCE.serialize(updatePropertiesError.pathValue, w51Var);
                    w51Var.mo5798();
                    return;
                case 5:
                    str = "unsupported_folder";
                    break;
                case 6:
                    str = "property_field_too_large";
                    break;
                case 7:
                    str = "does_not_fit_template";
                    break;
                case 8:
                    str = "duplicate_property_groups";
                    break;
                case 9:
                    w51Var.mo5816();
                    writeTag("property_group_lookup", w51Var);
                    w51Var.mo5803("property_group_lookup");
                    LookUpPropertiesError.Serializer.INSTANCE.serialize(updatePropertiesError.propertyGroupLookupValue, w51Var);
                    w51Var.mo5798();
                    return;
                default:
                    ab2.m3406(updatePropertiesError.tag(), "Unrecognized tag: ");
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
        PATH,
        UNSUPPORTED_FOLDER,
        PROPERTY_FIELD_TOO_LARGE,
        DOES_NOT_FIT_TEMPLATE,
        DUPLICATE_PROPERTY_GROUPS,
        PROPERTY_GROUP_LOOKUP
    }

    private UpdatePropertiesError() {
    }

    public static UpdatePropertiesError path(LookupError lookupError) {
        if (lookupError != null) {
            return new UpdatePropertiesError().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UpdatePropertiesError propertyGroupLookup(LookUpPropertiesError lookUpPropertiesError) {
        if (lookUpPropertiesError != null) {
            return new UpdatePropertiesError().withTagAndPropertyGroupLookup(Tag.PROPERTY_GROUP_LOOKUP, lookUpPropertiesError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static UpdatePropertiesError templateNotFound(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() < 1) {
            str2 = "String is shorter than 1";
        } else {
            if (Pattern.matches("(/|ptid:).*", str)) {
                return new UpdatePropertiesError().withTagAndTemplateNotFound(Tag.TEMPLATE_NOT_FOUND, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private UpdatePropertiesError withTag(Tag tag) {
        UpdatePropertiesError updatePropertiesError = new UpdatePropertiesError();
        updatePropertiesError._tag = tag;
        return updatePropertiesError;
    }

    private UpdatePropertiesError withTagAndPath(Tag tag, LookupError lookupError) {
        UpdatePropertiesError updatePropertiesError = new UpdatePropertiesError();
        updatePropertiesError._tag = tag;
        updatePropertiesError.pathValue = lookupError;
        return updatePropertiesError;
    }

    private UpdatePropertiesError withTagAndPropertyGroupLookup(Tag tag, LookUpPropertiesError lookUpPropertiesError) {
        UpdatePropertiesError updatePropertiesError = new UpdatePropertiesError();
        updatePropertiesError._tag = tag;
        updatePropertiesError.propertyGroupLookupValue = lookUpPropertiesError;
        return updatePropertiesError;
    }

    private UpdatePropertiesError withTagAndTemplateNotFound(Tag tag, String str) {
        UpdatePropertiesError updatePropertiesError = new UpdatePropertiesError();
        updatePropertiesError._tag = tag;
        updatePropertiesError.templateNotFoundValue = str;
        return updatePropertiesError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UpdatePropertiesError)) {
            UpdatePropertiesError updatePropertiesError = (UpdatePropertiesError) obj;
            Tag tag = this._tag;
            if (tag == updatePropertiesError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$UpdatePropertiesError$Tag[tag.ordinal()]) {
                    case 1:
                        String str = this.templateNotFoundValue;
                        String str2 = updatePropertiesError.templateNotFoundValue;
                        if (str == str2 || str.equals(str2)) {
                            return true;
                        }
                        break;
                    case 2:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        return true;
                    case 4:
                        LookupError lookupError = this.pathValue;
                        LookupError lookupError2 = updatePropertiesError.pathValue;
                        if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                            return true;
                        }
                        break;
                    case 9:
                        LookUpPropertiesError lookUpPropertiesError = this.propertyGroupLookupValue;
                        LookUpPropertiesError lookUpPropertiesError2 = updatePropertiesError.propertyGroupLookupValue;
                        if (lookUpPropertiesError == lookUpPropertiesError2 || lookUpPropertiesError.equals(lookUpPropertiesError2)) {
                            return true;
                        }
                        break;
                }
            }
        }
        return false;
    }

    public LookupError getPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH) {
            return this.pathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public LookUpPropertiesError getPropertyGroupLookupValue() {
        Tag tag = this._tag;
        if (tag == Tag.PROPERTY_GROUP_LOOKUP) {
            return this.propertyGroupLookupValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PROPERTY_GROUP_LOOKUP, but was Tag.");
        return null;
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.templateNotFoundValue, this.pathValue, this.propertyGroupLookupValue});
    }

    public boolean isDoesNotFitTemplate() {
        return this._tag == Tag.DOES_NOT_FIT_TEMPLATE;
    }

    public boolean isDuplicatePropertyGroups() {
        return this._tag == Tag.DUPLICATE_PROPERTY_GROUPS;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isPropertyFieldTooLarge() {
        return this._tag == Tag.PROPERTY_FIELD_TOO_LARGE;
    }

    public boolean isPropertyGroupLookup() {
        return this._tag == Tag.PROPERTY_GROUP_LOOKUP;
    }

    public boolean isRestrictedContent() {
        return this._tag == Tag.RESTRICTED_CONTENT;
    }

    public boolean isTemplateNotFound() {
        return this._tag == Tag.TEMPLATE_NOT_FOUND;
    }

    public boolean isUnsupportedFolder() {
        return this._tag == Tag.UNSUPPORTED_FOLDER;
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
