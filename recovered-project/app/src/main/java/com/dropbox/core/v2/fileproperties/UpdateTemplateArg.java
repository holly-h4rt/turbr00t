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
public class UpdateTemplateArg {
    protected final List<PropertyFieldTemplate> addFields;
    protected final String description;
    protected final String name;
    protected final String templateId;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder {
        protected List<PropertyFieldTemplate> addFields;
        protected String description;
        protected String name;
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
            this.name = null;
            this.description = null;
            this.addFields = null;
        }

        public UpdateTemplateArg build() {
            return new UpdateTemplateArg(this.templateId, this.name, this.description, this.addFields);
        }

        public Builder withAddFields(List<PropertyFieldTemplate> list) {
            if (list != null) {
                Iterator<PropertyFieldTemplate> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        jk.m6316("An item in list 'addFields' is null");
                        return null;
                    }
                }
            }
            this.addFields = list;
            return this;
        }

        public Builder withDescription(String str) {
            this.description = str;
            return this;
        }

        public Builder withName(String str) {
            this.name = str;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UpdateTemplateArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UpdateTemplateArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UpdateTemplateArg updateTemplateArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("template_id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("name".equals(mo4081)) {
                        str3 = (String) zw1.m10448(f61Var);
                    } else if ("description".equals(mo4081)) {
                        str4 = (String) zw1.m10448(f61Var);
                    } else if ("add_fields".equals(mo4081)) {
                        list = (List) StoneSerializers.nullable(StoneSerializers.list(PropertyFieldTemplate.Serializer.INSTANCE)).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    updateTemplateArg = new UpdateTemplateArg(str2, str3, str4, list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(updateTemplateArg, updateTemplateArg.toStringMultiline());
                    return updateTemplateArg;
                }
                m5288 = "Required field \"template_id\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return updateTemplateArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UpdateTemplateArg updateTemplateArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("template_id");
            StoneSerializers.string().serialize((StoneSerializer<String>) updateTemplateArg.templateId, w51Var);
            if (updateTemplateArg.name != null) {
                zw1.m10447("name", w51Var).serialize((StoneSerializer) updateTemplateArg.name, w51Var);
            }
            if (updateTemplateArg.description != null) {
                zw1.m10447("description", w51Var).serialize((StoneSerializer) updateTemplateArg.description, w51Var);
            }
            if (updateTemplateArg.addFields != null) {
                w51Var.mo5803("add_fields");
                StoneSerializers.nullable(StoneSerializers.list(PropertyFieldTemplate.Serializer.INSTANCE)).serialize((StoneSerializer) updateTemplateArg.addFields, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UpdateTemplateArg(String str) {
        this(str, null, null, null);
    }

    public UpdateTemplateArg(String str, String str2, String str3, List<PropertyFieldTemplate> list) {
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
        this.name = str2;
        this.description = str3;
        if (list != null) {
            Iterator<PropertyFieldTemplate> it = list.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    jk.m6316("An item in list 'addFields' is null");
                    throw null;
                }
            }
        }
        this.addFields = list;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public boolean equals(Object obj) {
        UpdateTemplateArg updateTemplateArg;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.templateId) == (str2 = (updateTemplateArg = (UpdateTemplateArg) obj).templateId) || str.equals(str2)) && (((str3 = this.name) == (str4 = updateTemplateArg.name) || (str3 != null && str3.equals(str4))) && ((str5 = this.description) == (str6 = updateTemplateArg.description) || (str5 != null && str5.equals(str6)))))) {
            List<PropertyFieldTemplate> list = this.addFields;
            List<PropertyFieldTemplate> list2 = updateTemplateArg.addFields;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    public List<PropertyFieldTemplate> getAddFields() {
        return this.addFields;
    }

    public String getDescription() {
        return this.description;
    }

    public String getName() {
        return this.name;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.templateId, this.name, this.description, this.addFields});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
