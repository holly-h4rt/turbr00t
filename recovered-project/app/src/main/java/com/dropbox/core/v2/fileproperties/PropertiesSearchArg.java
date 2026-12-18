package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.fileproperties.PropertiesSearchQuery;
import com.dropbox.core.v2.fileproperties.TemplateFilter;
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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PropertiesSearchArg {
    protected final List<PropertiesSearchQuery> queries;
    protected final TemplateFilter templateFilter;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends StructSerializer<PropertiesSearchArg> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public PropertiesSearchArg deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            PropertiesSearchArg propertiesSearchArg = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                TemplateFilter templateFilter = TemplateFilter.FILTER_NONE;
                List list = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("queries".equals(mo4081)) {
                        list = (List) StoneSerializers.list(PropertiesSearchQuery.Serializer.INSTANCE).deserialize(f61Var);
                    } else if ("template_filter".equals(mo4081)) {
                        templateFilter = TemplateFilter.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    propertiesSearchArg = new PropertiesSearchArg(list, templateFilter);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(propertiesSearchArg, propertiesSearchArg.toStringMultiline());
                    return propertiesSearchArg;
                }
                m5288 = "Required field \"queries\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return propertiesSearchArg;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(PropertiesSearchArg propertiesSearchArg, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("queries");
            StoneSerializers.list(PropertiesSearchQuery.Serializer.INSTANCE).serialize((StoneSerializer) propertiesSearchArg.queries, w51Var);
            w51Var.mo5803("template_filter");
            TemplateFilter.Serializer.INSTANCE.serialize(propertiesSearchArg.templateFilter, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public PropertiesSearchArg(List<PropertiesSearchQuery> list) {
        this(list, TemplateFilter.FILTER_NONE);
    }

    public PropertiesSearchArg(List<PropertiesSearchQuery> list, TemplateFilter templateFilter) {
        if (list == null) {
            jk.m6316("Required value for 'queries' is null");
            throw null;
        }
        if (list.size() < 1) {
            jk.m6316("List 'queries' has fewer than 1 items");
            throw null;
        }
        Iterator<PropertiesSearchQuery> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'queries' is null");
                throw null;
            }
        }
        this.queries = list;
        if (templateFilter != null) {
            this.templateFilter = templateFilter;
        } else {
            jk.m6316("Required value for 'templateFilter' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        PropertiesSearchArg propertiesSearchArg;
        List<PropertiesSearchQuery> list;
        List<PropertiesSearchQuery> list2;
        TemplateFilter templateFilter;
        TemplateFilter templateFilter2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((list = this.queries) == (list2 = (propertiesSearchArg = (PropertiesSearchArg) obj).queries) || list.equals(list2)) && ((templateFilter = this.templateFilter) == (templateFilter2 = propertiesSearchArg.templateFilter) || templateFilter.equals(templateFilter2));
        }
        return true;
    }

    public List<PropertiesSearchQuery> getQueries() {
        return this.queries;
    }

    public TemplateFilter getTemplateFilter() {
        return this.templateFilter;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.queries, this.templateFilter});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
