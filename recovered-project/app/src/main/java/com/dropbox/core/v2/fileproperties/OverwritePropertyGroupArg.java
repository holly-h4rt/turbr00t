package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.PropertyGroup;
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
public class OverwritePropertyGroupArg {
    protected final String path;
    protected final List<PropertyGroup> propertyGroups;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<OverwritePropertyGroupArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public OverwritePropertyGroupArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            OverwritePropertyGroupArg overwritePropertyGroupArg = null;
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
                    } else if ("property_groups".equals(mo4081)) {
                        list = (List) StoneSerializers.list(PropertyGroup.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"path\" missing.";
                } else {
                    if (list != null) {
                        overwritePropertyGroupArg = new OverwritePropertyGroupArg(str2, list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(overwritePropertyGroupArg, overwritePropertyGroupArg.toStringMultiline());
                        return overwritePropertyGroupArg;
                    }
                    m5288 = "Required field \"property_groups\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return overwritePropertyGroupArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(OverwritePropertyGroupArg overwritePropertyGroupArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            StoneSerializers.string().serialize((StoneSerializer<String>) overwritePropertyGroupArg.path, w51Var);
            w51Var.mo5803("property_groups");
            StoneSerializers.list(PropertyGroup.Serializer.INSTANCE).serialize((StoneSerializer) overwritePropertyGroupArg.propertyGroups, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public OverwritePropertyGroupArg(String str, List<PropertyGroup> list) {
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
            jk.m6316("Required value for 'propertyGroups' is null");
            throw null;
        }
        if (list.size() < 1) {
            jk.m6316("List 'propertyGroups' has fewer than 1 items");
            throw null;
        }
        Iterator<PropertyGroup> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'propertyGroups' is null");
                throw null;
            }
        }
        this.propertyGroups = list;
    }

    public boolean equals(Object obj) {
        OverwritePropertyGroupArg overwritePropertyGroupArg;
        String str;
        String str2;
        List<PropertyGroup> list;
        List<PropertyGroup> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.path) == (str2 = (overwritePropertyGroupArg = (OverwritePropertyGroupArg) obj).path) || str.equals(str2)) && ((list = this.propertyGroups) == (list2 = overwritePropertyGroupArg.propertyGroups) || list.equals(list2));
        }
        return true;
    }

    public String getPath() {
        return this.path;
    }

    public List<PropertyGroup> getPropertyGroups() {
        return this.propertyGroups;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.path, this.propertyGroups});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
