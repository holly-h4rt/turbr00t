package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.ab2;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class TemplateFilter {
    private Tag _tag;
    private List<String> filterSomeValue;
    public static final TemplateFilter OTHER = new TemplateFilter().withTag(Tag.OTHER);
    public static final TemplateFilter FILTER_NONE = new TemplateFilter().withTag(Tag.FILTER_NONE);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.fileproperties.TemplateFilter$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilter$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilter$Tag = iArr;
            try {
                iArr[Tag.FILTER_SOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilter$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilter$Tag[Tag.FILTER_NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TemplateFilter> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TemplateFilter deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            TemplateFilter templateFilter;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag != null) {
                if ("filter_some".equals(readTag)) {
                    StoneSerializer.expectField("filter_some", f61Var);
                    templateFilter = TemplateFilter.filterSome((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
                } else if ("other".equals(readTag)) {
                    templateFilter = TemplateFilter.OTHER;
                } else if ("filter_none".equals(readTag)) {
                    templateFilter = TemplateFilter.FILTER_NONE;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return templateFilter;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return templateFilter;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TemplateFilter templateFilter, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilter$Tag[templateFilter.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("filter_some", w51Var);
                w51Var.mo5803("filter_some");
                StoneSerializers.list(StoneSerializers.string()).serialize((StoneSerializer) templateFilter.filterSomeValue, w51Var);
                w51Var.mo5798();
                return;
            }
            if (i2 == 2) {
                str = "other";
            } else {
                if (i2 != 3) {
                    ab2.m3406(templateFilter.tag(), "Unrecognized tag: ");
                    return;
                }
                str = "filter_none";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        FILTER_SOME,
        OTHER,
        FILTER_NONE
    }

    private TemplateFilter() {
    }

    public static TemplateFilter filterSome(List<String> list) {
        String str;
        if (list == null) {
            str = "Value is null";
        } else {
            if (list.size() >= 1) {
                for (String str2 : list) {
                    if (str2 == null) {
                        str = "An item in list is null";
                    } else if (str2.length() < 1) {
                        str = "Stringan item in list is shorter than 1";
                    } else if (!Pattern.matches("(/|ptid:).*", str2)) {
                        str = "Stringan item in list does not match pattern";
                    }
                }
                return new TemplateFilter().withTagAndFilterSome(Tag.FILTER_SOME, list);
            }
            str = "List has fewer than 1 items";
        }
        jk.m6316(str);
        return null;
    }

    private TemplateFilter withTag(Tag tag) {
        TemplateFilter templateFilter = new TemplateFilter();
        templateFilter._tag = tag;
        return templateFilter;
    }

    private TemplateFilter withTagAndFilterSome(Tag tag, List<String> list) {
        TemplateFilter templateFilter = new TemplateFilter();
        templateFilter._tag = tag;
        templateFilter.filterSomeValue = list;
        return templateFilter;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TemplateFilter)) {
            TemplateFilter templateFilter = (TemplateFilter) obj;
            Tag tag = this._tag;
            if (tag == templateFilter._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilter$Tag[tag.ordinal()];
                if (i2 == 1) {
                    List<String> list = this.filterSomeValue;
                    List<String> list2 = templateFilter.filterSomeValue;
                    if (list == list2 || list.equals(list2)) {
                        return true;
                    }
                } else if (i2 == 2 || i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public List<String> getFilterSomeValue() {
        Tag tag = this._tag;
        if (tag == Tag.FILTER_SOME) {
            return this.filterSomeValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FILTER_SOME, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.filterSomeValue});
    }

    public boolean isFilterNone() {
        return this._tag == Tag.FILTER_NONE;
    }

    public boolean isFilterSome() {
        return this._tag == Tag.FILTER_SOME;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public Tag tag() {
        return this._tag;
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
