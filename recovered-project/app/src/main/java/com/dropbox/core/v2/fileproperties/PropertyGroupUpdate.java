package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.PropertyField;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertyGroupUpdate {
    protected final List<PropertyField> addOrUpdateFields;
    protected final List<String> removeFields;
    protected final String templateId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected List<PropertyField> addOrUpdateFields;
        protected List<String> removeFields;
        protected final String templateId;

        public Builder(String str) {
            if (str == null) {
                jk.m6316("Required value for 'templateId' is null");
                throw null;
            }
            if (str.length() < 1) {
                jk.m6316("String 'templateId' is shorter than 1");
                throw null;
            }
            if (!Pattern.matches("(/|ptid:).*", str)) {
                jk.m6316("String 'templateId' does not match pattern");
                throw null;
            }
            this.templateId = str;
            this.addOrUpdateFields = null;
            this.removeFields = null;
        }

        public PropertyGroupUpdate build() {
            return new PropertyGroupUpdate(this.templateId, this.addOrUpdateFields, this.removeFields);
        }

        public Builder withAddOrUpdateFields(List<PropertyField> list) {
            if (list != null) {
                Iterator<PropertyField> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'addOrUpdateFields' is null");
                        return null;
                    }
                }
            }
            this.addOrUpdateFields = list;
            return this;
        }

        public Builder withRemoveFields(List<String> list) {
            if (list != null) {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'removeFields' is null");
                        return null;
                    }
                }
            }
            this.removeFields = list;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PropertyGroupUpdate> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PropertyGroupUpdate deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PropertyGroupUpdate propertyGroupUpdate = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                List list = null;
                List list2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("template_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("add_or_update_fields".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(PropertyField.Serializer.INSTANCE)).deserialize(f61Var);
                    } else if ("remove_fields".equals(mo4081)) {
                        list2 = (List) zw1.m10452(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    propertyGroupUpdate = new PropertyGroupUpdate(str2, list, list2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(propertyGroupUpdate, propertyGroupUpdate.toStringMultiline());
                    return propertyGroupUpdate;
                }
                m5288 = "Required field \"template_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return propertyGroupUpdate;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PropertyGroupUpdate propertyGroupUpdate, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("template_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) propertyGroupUpdate.templateId, w51Var);
            if (propertyGroupUpdate.addOrUpdateFields != null) {
                w51Var.mo5803("add_or_update_fields");
                StoneSerializers.nullable(StoneSerializers.list(PropertyField.Serializer.INSTANCE)).serialize((StoneSerializer) propertyGroupUpdate.addOrUpdateFields, w51Var);
            }
            if (propertyGroupUpdate.removeFields != null) {
                zw1.m10454("remove_fields", w51Var).serialize((StoneSerializer) propertyGroupUpdate.removeFields, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PropertyGroupUpdate(String str) {
        this(str, null, null);
    }

    public PropertyGroupUpdate(String str, List<PropertyField> list, List<String> list2) {
        if (str == null) {
            jk.m6316("Required value for 'templateId' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'templateId' is shorter than 1");
            throw null;
        }
        if (!Pattern.matches("(/|ptid:).*", str)) {
            jk.m6316("String 'templateId' does not match pattern");
            throw null;
        }
        this.templateId = str;
        if (list != null) {
            Iterator<PropertyField> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'addOrUpdateFields' is null");
                    throw null;
                }
            }
        }
        this.addOrUpdateFields = list;
        if (list2 != null) {
            Iterator<String> it2 = list2.iterator();
            while (it2.hasNext()) {
                if (it2.next() == null) {
                    jk.m6316("An item in list 'removeFields' is null");
                    throw null;
                }
            }
        }
        this.removeFields = list2;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        PropertyGroupUpdate propertyGroupUpdate;
        String str;
        String str2;
        List<PropertyField> list;
        List<PropertyField> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.templateId) == (str2 = (propertyGroupUpdate = (PropertyGroupUpdate) obj).templateId) || str.equals(str2)) && ((list = this.addOrUpdateFields) == (list2 = propertyGroupUpdate.addOrUpdateFields) || (list != null && list.equals(list2))))) {
            List<String> list3 = this.removeFields;
            List<String> list4 = propertyGroupUpdate.removeFields;
            if (list3 == list4) {
                return true;
            }
            if (list3 != null && list3.equals(list4)) {
                return true;
            }
        }
        return false;
    }

    public List<PropertyField> getAddOrUpdateFields() {
        return this.addOrUpdateFields;
    }

    public List<String> getRemoveFields() {
        return this.removeFields;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.templateId, this.addOrUpdateFields, this.removeFields});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
