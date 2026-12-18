package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.PropertyGroupUpdate;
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
public class UpdatePropertiesArg {
    protected final String path;
    protected final List<PropertyGroupUpdate> updatePropertyGroups;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<UpdatePropertiesArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public UpdatePropertiesArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            UpdatePropertiesArg updatePropertiesArg = null;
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
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("update_property_groups".equals(mo4081)) {
                        list = (List) StoneSerializers.list(PropertyGroupUpdate.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"path\" missing.";
                } else {
                    if (list != null) {
                        updatePropertiesArg = new UpdatePropertiesArg(str2, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(updatePropertiesArg, updatePropertiesArg.toStringMultiline());
                        return updatePropertiesArg;
                    }
                    m5288 = "Required field \"update_property_groups\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return updatePropertiesArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(UpdatePropertiesArg updatePropertiesArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) updatePropertiesArg.path, w51Var);
            w51Var.mo5803("update_property_groups");
            StoneSerializers.list(PropertyGroupUpdate.Serializer.INSTANCE).serialize((StoneSerializer) updatePropertiesArg.updatePropertyGroups, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public UpdatePropertiesArg(String str, List<PropertyGroupUpdate> list) {
        if (str == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        if (!Pattern.matches("/(.|[\\r\\n])*|id:.*|(ns:[0-9]+(/.*)?)", str)) {
            jk.m6316("String 'path' does not match pattern");
            throw null;
        }
        this.path = str;
        if (list == null) {
            jk.m6316("Required value for 'updatePropertyGroups' is null");
            throw null;
        }
        Iterator<PropertyGroupUpdate> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'updatePropertyGroups' is null");
                throw null;
            }
        }
        this.updatePropertyGroups = list;
    }

    public boolean equals(Object obj) {
        UpdatePropertiesArg updatePropertiesArg;
        String str;
        String str2;
        List<PropertyGroupUpdate> list;
        List<PropertyGroupUpdate> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (updatePropertiesArg = (UpdatePropertiesArg) obj).path) || str.equals(str2)) && ((list = this.updatePropertyGroups) == (list2 = updatePropertiesArg.updatePropertyGroups) || list.equals(list2));
        }
        return true;
    }

    public String getPath() {
        return this.path;
    }

    public List<PropertyGroupUpdate> getUpdatePropertyGroups() {
        return this.updatePropertyGroups;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.updatePropertyGroups});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
