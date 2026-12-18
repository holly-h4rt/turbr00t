package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.PropertyFieldTemplate;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;
import i.zw1;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AddTemplateArg extends PropertyGroupTemplate {

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<AddTemplateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AddTemplateArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AddTemplateArg addTemplateArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("description".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("fields".equals(mo4081)) {
                        list = (List) StoneSerializers.list(PropertyFieldTemplate.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"description\" missing.";
                } else {
                    if (list != null) {
                        addTemplateArg = new AddTemplateArg(str2, str3, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(addTemplateArg, addTemplateArg.toStringMultiline());
                        return addTemplateArg;
                    }
                    m5288 = "Required field \"fields\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return addTemplateArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AddTemplateArg addTemplateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("name");
            zw1.m10459(StoneSerializers.string(), addTemplateArg.name, w51Var, "description").serialize((StoneSerializer) addTemplateArg.description, w51Var);
            w51Var.mo5803("fields");
            StoneSerializers.list(PropertyFieldTemplate.Serializer.INSTANCE).serialize((StoneSerializer) addTemplateArg.fields, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AddTemplateArg(String str, String str2, List<PropertyFieldTemplate> list) {
        super(str, str2, list);
    }

    @Override // com.dropbox.core.v2.fileproperties.PropertyGroupTemplate
    public boolean equals(Object obj) {
        AddTemplateArg addTemplateArg;
        String str;
        String str2;
        String str3;
        String str4;
        List<PropertyFieldTemplate> list;
        List<PropertyFieldTemplate> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.name) == (str2 = (addTemplateArg = (AddTemplateArg) obj).name) || str.equals(str2)) && (((str3 = this.description) == (str4 = addTemplateArg.description) || str3.equals(str4)) && ((list = this.fields) == (list2 = addTemplateArg.fields) || list.equals(list2)));
        }
        return true;
    }

    @Override // com.dropbox.core.v2.fileproperties.PropertyGroupTemplate
    public String getDescription() {
        return this.description;
    }

    @Override // com.dropbox.core.v2.fileproperties.PropertyGroupTemplate
    public List<PropertyFieldTemplate> getFields() {
        return this.fields;
    }

    @Override // com.dropbox.core.v2.fileproperties.PropertyGroupTemplate
    public String getName() {
        return this.name;
    }

    @Override // com.dropbox.core.v2.fileproperties.PropertyGroupTemplate
    public int hashCode() {
        return getClass().toString().hashCode();
    }

    @Override // com.dropbox.core.v2.fileproperties.PropertyGroupTemplate
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.fileproperties.PropertyGroupTemplate
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
