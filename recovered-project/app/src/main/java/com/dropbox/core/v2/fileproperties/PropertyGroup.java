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
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertyGroup {
    protected final List<PropertyField> fields;
    protected final String templateId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PropertyGroup> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PropertyGroup deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PropertyGroup propertyGroup = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("template_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("fields".equals(mo4081)) {
                        list = (List) StoneSerializers.list(PropertyField.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"template_id\" missing.";
                } else {
                    if (list != null) {
                        propertyGroup = new PropertyGroup(str2, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(propertyGroup, propertyGroup.toStringMultiline());
                        return propertyGroup;
                    }
                    m5288 = "Required field \"fields\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return propertyGroup;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PropertyGroup propertyGroup, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("template_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) propertyGroup.templateId, w51Var);
            w51Var.mo5803("fields");
            StoneSerializers.list(PropertyField.Serializer.INSTANCE).serialize((StoneSerializer) propertyGroup.fields, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PropertyGroup(String str, List<PropertyField> list) {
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
        if (list == null) {
            jk.m6316("Required value for 'fields' is null");
            throw null;
        }
        Iterator<PropertyField> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'fields' is null");
                throw null;
            }
        }
        this.fields = list;
    }

    public boolean equals(Object obj) {
        PropertyGroup propertyGroup;
        String str;
        String str2;
        List<PropertyField> list;
        List<PropertyField> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.templateId) == (str2 = (propertyGroup = (PropertyGroup) obj).templateId) || str.equals(str2)) && ((list = this.fields) == (list2 = propertyGroup.fields) || list.equals(list2));
        }
        return true;
    }

    public List<PropertyField> getFields() {
        return this.fields;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.templateId, this.fields});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
