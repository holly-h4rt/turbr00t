package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.TemplateFilterBase;
import com.dropbox.core.v2.files.GetMetadataArg;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AlphaGetMetadataArg extends GetMetadataArg {
    protected final List<String> includePropertyTemplates;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Builder extends GetMetadataArg.Builder {
        protected List<String> includePropertyTemplates;

        public Builder(String str) {
            super(str);
            this.includePropertyTemplates = null;
        }

        @Override // com.dropbox.core.v2.files.GetMetadataArg.Builder
        public AlphaGetMetadataArg build() {
            return new AlphaGetMetadataArg(this.path, this.includeMediaInfo, this.includeDeleted, this.includeHasExplicitSharedMembers, this.includePropertyGroups, this.includePropertyTemplates);
        }

        @Override // com.dropbox.core.v2.files.GetMetadataArg.Builder
        public Builder withIncludeDeleted(Boolean bool) {
            super.withIncludeDeleted(bool);
            return this;
        }

        @Override // com.dropbox.core.v2.files.GetMetadataArg.Builder
        public Builder withIncludeHasExplicitSharedMembers(Boolean bool) {
            super.withIncludeHasExplicitSharedMembers(bool);
            return this;
        }

        @Override // com.dropbox.core.v2.files.GetMetadataArg.Builder
        public Builder withIncludeMediaInfo(Boolean bool) {
            super.withIncludeMediaInfo(bool);
            return this;
        }

        @Override // com.dropbox.core.v2.files.GetMetadataArg.Builder
        public Builder withIncludePropertyGroups(TemplateFilterBase templateFilterBase) {
            super.withIncludePropertyGroups(templateFilterBase);
            return this;
        }

        public Builder withIncludePropertyTemplates(List<String> list) {
            String str;
            if (list != null) {
                for (String str2 : list) {
                    if (str2 == null) {
                        str = "An item in list 'includePropertyTemplates' is null";
                    } else if (str2.length() < 1) {
                        str = "Stringan item in list 'includePropertyTemplates' is shorter than 1";
                    } else if (!Pattern.matches("(/|ptid:).*", str2)) {
                        str = "Stringan item in list 'includePropertyTemplates' does not match pattern";
                    }
                    jk.m6316(str);
                    return null;
                }
            }
            this.includePropertyTemplates = list;
            return this;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<AlphaGetMetadataArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AlphaGetMetadataArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Boolean bool = Boolean.FALSE;
                String str2 = null;
                TemplateFilterBase templateFilterBase = null;
                List list = null;
                Boolean bool2 = bool;
                Boolean bool3 = bool2;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("path".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("include_media_info".equals(mo4081)) {
                        bool = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("include_deleted".equals(mo4081)) {
                        bool2 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("include_has_explicit_shared_members".equals(mo4081)) {
                        bool3 = StoneSerializers.boolean_().deserialize(f61Var);
                    } else if ("include_property_groups".equals(mo4081)) {
                        templateFilterBase = (TemplateFilterBase) StoneSerializers.nullable(TemplateFilterBase.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("include_property_templates".equals(mo4081)) {
                        list = (List) zw1.m10452(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    AlphaGetMetadataArg alphaGetMetadataArg = new AlphaGetMetadataArg(str2, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), templateFilterBase, list);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(alphaGetMetadataArg, alphaGetMetadataArg.toStringMultiline());
                    return alphaGetMetadataArg;
                }
                m5288 = "Required field \"path\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AlphaGetMetadataArg alphaGetMetadataArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("path");
            vs1.m9744(alphaGetMetadataArg.includeDeleted, vs1.m9744(alphaGetMetadataArg.includeMediaInfo, zw1.m10443(StoneSerializers.string(), alphaGetMetadataArg.path, w51Var, "include_media_info"), w51Var, "include_deleted"), w51Var, "include_has_explicit_shared_members").serialize((StoneSerializer) Boolean.valueOf(alphaGetMetadataArg.includeHasExplicitSharedMembers), w51Var);
            if (alphaGetMetadataArg.includePropertyGroups != null) {
                w51Var.mo5803("include_property_groups");
                StoneSerializers.nullable(TemplateFilterBase.Serializer.INSTANCE).serialize((StoneSerializer) alphaGetMetadataArg.includePropertyGroups, w51Var);
            }
            if (alphaGetMetadataArg.includePropertyTemplates != null) {
                zw1.m10454("include_property_templates", w51Var).serialize((StoneSerializer) alphaGetMetadataArg.includePropertyTemplates, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AlphaGetMetadataArg(String str) {
        this(str, false, false, false, null, null);
    }

    public AlphaGetMetadataArg(String str, boolean z, boolean z2, boolean z3, TemplateFilterBase templateFilterBase, List<String> list) {
        super(str, z, z2, z3, templateFilterBase);
        if (list != null) {
            for (String str2 : list) {
                if (str2 == null) {
                    jk.m6316("An item in list 'includePropertyTemplates' is null");
                    throw null;
                }
                if (str2.length() < 1) {
                    jk.m6316("Stringan item in list 'includePropertyTemplates' is shorter than 1");
                    throw null;
                }
                if (!Pattern.matches("(/|ptid:).*", str2)) {
                    jk.m6316("Stringan item in list 'includePropertyTemplates' does not match pattern");
                    throw null;
                }
            }
        }
        this.includePropertyTemplates = list;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    @Override // com.dropbox.core.v2.files.GetMetadataArg
    public boolean equals(Object obj) {
        AlphaGetMetadataArg alphaGetMetadataArg;
        String str;
        String str2;
        TemplateFilterBase templateFilterBase;
        TemplateFilterBase templateFilterBase2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.path) == (str2 = (alphaGetMetadataArg = (AlphaGetMetadataArg) obj).path) || str.equals(str2)) && this.includeMediaInfo == alphaGetMetadataArg.includeMediaInfo && this.includeDeleted == alphaGetMetadataArg.includeDeleted && this.includeHasExplicitSharedMembers == alphaGetMetadataArg.includeHasExplicitSharedMembers && ((templateFilterBase = this.includePropertyGroups) == (templateFilterBase2 = alphaGetMetadataArg.includePropertyGroups) || (templateFilterBase != null && templateFilterBase.equals(templateFilterBase2))))) {
            List<String> list = this.includePropertyTemplates;
            List<String> list2 = alphaGetMetadataArg.includePropertyTemplates;
            if (list == list2) {
                return true;
            }
            if (list != null && list.equals(list2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.dropbox.core.v2.files.GetMetadataArg
    public boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    @Override // com.dropbox.core.v2.files.GetMetadataArg
    public boolean getIncludeHasExplicitSharedMembers() {
        return this.includeHasExplicitSharedMembers;
    }

    @Override // com.dropbox.core.v2.files.GetMetadataArg
    public boolean getIncludeMediaInfo() {
        return this.includeMediaInfo;
    }

    @Override // com.dropbox.core.v2.files.GetMetadataArg
    public TemplateFilterBase getIncludePropertyGroups() {
        return this.includePropertyGroups;
    }

    public List<String> getIncludePropertyTemplates() {
        return this.includePropertyTemplates;
    }

    @Override // com.dropbox.core.v2.files.GetMetadataArg
    public String getPath() {
        return this.path;
    }

    @Override // com.dropbox.core.v2.files.GetMetadataArg
    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.includePropertyTemplates});
    }

    @Override // com.dropbox.core.v2.files.GetMetadataArg
    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    @Override // com.dropbox.core.v2.files.GetMetadataArg
    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
