package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.fileproperties.LookUpPropertiesError;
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
public final class PropertiesSearchError {
    public static final PropertiesSearchError OTHER = new PropertiesSearchError().withTag(Tag.OTHER);
    private Tag _tag;
    private LookUpPropertiesError propertyGroupLookupValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.fileproperties.PropertiesSearchError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchError$Tag = iArr;
            try {
                iArr[Tag.PROPERTY_GROUP_LOOKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PropertiesSearchError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PropertiesSearchError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            PropertiesSearchError propertiesSearchError;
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
            if ("property_group_lookup".equals(readTag)) {
                StoneSerializer.expectField("property_group_lookup", f61Var);
                propertiesSearchError = PropertiesSearchError.propertyGroupLookup(LookUpPropertiesError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                propertiesSearchError = PropertiesSearchError.OTHER;
            }
            if (z) {
                return propertiesSearchError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return propertiesSearchError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PropertiesSearchError propertiesSearchError, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchError$Tag[propertiesSearchError.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("property_group_lookup", w51Var);
            w51Var.mo5803("property_group_lookup");
            LookUpPropertiesError.Serializer.INSTANCE.serialize(propertiesSearchError.propertyGroupLookupValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PROPERTY_GROUP_LOOKUP,
        OTHER
    }

    private PropertiesSearchError() {
    }

    public static PropertiesSearchError propertyGroupLookup(LookUpPropertiesError lookUpPropertiesError) {
        if (lookUpPropertiesError != null) {
            return new PropertiesSearchError().withTagAndPropertyGroupLookup(Tag.PROPERTY_GROUP_LOOKUP, lookUpPropertiesError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private PropertiesSearchError withTag(Tag tag) {
        PropertiesSearchError propertiesSearchError = new PropertiesSearchError();
        propertiesSearchError._tag = tag;
        return propertiesSearchError;
    }

    private PropertiesSearchError withTagAndPropertyGroupLookup(Tag tag, LookUpPropertiesError lookUpPropertiesError) {
        PropertiesSearchError propertiesSearchError = new PropertiesSearchError();
        propertiesSearchError._tag = tag;
        propertiesSearchError.propertyGroupLookupValue = lookUpPropertiesError;
        return propertiesSearchError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof PropertiesSearchError)) {
            PropertiesSearchError propertiesSearchError = (PropertiesSearchError) obj;
            Tag tag = this._tag;
            if (tag == propertiesSearchError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$PropertiesSearchError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookUpPropertiesError lookUpPropertiesError = this.propertyGroupLookupValue;
                    LookUpPropertiesError lookUpPropertiesError2 = propertiesSearchError.propertyGroupLookupValue;
                    if (lookUpPropertiesError == lookUpPropertiesError2 || lookUpPropertiesError.equals(lookUpPropertiesError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public LookUpPropertiesError getPropertyGroupLookupValue() {
        Tag tag = this._tag;
        if (tag == Tag.PROPERTY_GROUP_LOOKUP) {
            return this.propertyGroupLookupValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PROPERTY_GROUP_LOOKUP, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.propertyGroupLookupValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPropertyGroupLookup() {
        return this._tag == Tag.PROPERTY_GROUP_LOOKUP;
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
