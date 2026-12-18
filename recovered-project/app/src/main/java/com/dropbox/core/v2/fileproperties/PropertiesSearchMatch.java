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
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertiesSearchMatch {
    protected final String id;
    protected final boolean isDeleted;
    protected final String path;
    protected final List<PropertyGroup> propertyGroups;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PropertiesSearchMatch> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PropertiesSearchMatch deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PropertiesSearchMatch propertiesSearchMatch = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                Boolean bool = null;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("id".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("path".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("is_deleted".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("property_groups".equals(mo4081)) {
                        list = (List) StoneSerializers.list(PropertyGroup.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"id\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"path\" missing.";
                } else if (bool == null) {
                    m5288 = "Required field \"is_deleted\" missing.";
                } else {
                    if (list != null) {
                        propertiesSearchMatch = new PropertiesSearchMatch(str2, str3, bool.booleanValue(), list);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(propertiesSearchMatch, propertiesSearchMatch.toStringMultiline());
                        return propertiesSearchMatch;
                    }
                    m5288 = "Required field \"property_groups\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return propertiesSearchMatch;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PropertiesSearchMatch propertiesSearchMatch, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("id");
            zw1.m10443(zw1.m10459(StoneSerializers.string(), propertiesSearchMatch.id, w51Var, "path"), propertiesSearchMatch.path, w51Var, "is_deleted").serialize((StoneSerializer) Boolean.valueOf(propertiesSearchMatch.isDeleted), w51Var);
            w51Var.mo5803("property_groups");
            StoneSerializers.list(PropertyGroup.Serializer.INSTANCE).serialize((StoneSerializer) propertiesSearchMatch.propertyGroups, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PropertiesSearchMatch(String str, String str2, boolean z, List<PropertyGroup> list) {
        if (str == null) {
            jk.m6316("Required value for 'id' is null");
            throw null;
        }
        if (str.length() < 1) {
            jk.m6316("String 'id' is shorter than 1");
            throw null;
        }
        this.id = str;
        if (str2 == null) {
            jk.m6316("Required value for 'path' is null");
            throw null;
        }
        this.path = str2;
        this.isDeleted = z;
        if (list == null) {
            jk.m6316("Required value for 'propertyGroups' is null");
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
        PropertiesSearchMatch propertiesSearchMatch;
        String str;
        String str2;
        String str3;
        String str4;
        List<PropertyGroup> list;
        List<PropertyGroup> list2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.id) == (str2 = (propertiesSearchMatch = (PropertiesSearchMatch) obj).id) || str.equals(str2)) && (((str3 = this.path) == (str4 = propertiesSearchMatch.path) || str3.equals(str4)) && this.isDeleted == propertiesSearchMatch.isDeleted && ((list = this.propertyGroups) == (list2 = propertiesSearchMatch.propertyGroups) || list.equals(list2)));
        }
        return true;
    }

    public String getId() {
        return this.id;
    }

    public boolean getIsDeleted() {
        return this.isDeleted;
    }

    public String getPath() {
        return this.path;
    }

    public List<PropertyGroup> getPropertyGroups() {
        return this.propertyGroups;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.id, this.path, Boolean.valueOf(this.isDeleted), this.propertyGroups});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
