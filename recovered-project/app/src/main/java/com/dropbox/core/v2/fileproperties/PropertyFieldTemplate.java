package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.PropertyType;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertyFieldTemplate {
    protected final String description;
    protected final String name;
    protected final PropertyType type;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PropertyFieldTemplate> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PropertyFieldTemplate deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PropertyFieldTemplate propertyFieldTemplate = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                PropertyType propertyType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("description".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("type".equals(mo4081)) {
                        propertyType = PropertyType.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"name\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"description\" missing.";
                } else {
                    if (propertyType != null) {
                        propertyFieldTemplate = new PropertyFieldTemplate(str2, str3, propertyType);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(propertyFieldTemplate, propertyFieldTemplate.toStringMultiline());
                        return propertyFieldTemplate;
                    }
                    m5288 = "Required field \"type\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return propertyFieldTemplate;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PropertyFieldTemplate propertyFieldTemplate, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("name");
            zw1.m10459(StoneSerializers.string(), propertyFieldTemplate.name, w51Var, "description").serialize((StoneSerializer) propertyFieldTemplate.description, w51Var);
            w51Var.mo5803("type");
            PropertyType.Serializer.INSTANCE.serialize(propertyFieldTemplate.type, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PropertyFieldTemplate(String str, String str2, PropertyType propertyType) {
        if (str == null) {
            jk.m6316("Required value for 'name' is null");
            throw null;
        }
        this.name = str;
        if (str2 == null) {
            jk.m6316("Required value for 'description' is null");
            throw null;
        }
        this.description = str2;
        if (propertyType != null) {
            this.type = propertyType;
        } else {
            jk.m6316("Required value for 'type' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PropertyFieldTemplate propertyFieldTemplate;
        String str;
        String str2;
        String str3;
        String str4;
        PropertyType propertyType;
        PropertyType propertyType2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.name) == (str2 = (propertyFieldTemplate = (PropertyFieldTemplate) obj).name) || str.equals(str2)) && (((str3 = this.description) == (str4 = propertyFieldTemplate.description) || str3.equals(str4)) && ((propertyType = this.type) == (propertyType2 = propertyFieldTemplate.type) || propertyType.equals(propertyType2)));
        }
        return true;
    }

    public String getDescription() {
        return this.description;
    }

    public String getName() {
        return this.name;
    }

    public PropertyType getType() {
        return this.type;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, this.description, this.type});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
