package com.dropbox.core.v2.fileproperties;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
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
public final class TemplateFilterBase {
    public static final TemplateFilterBase OTHER = new TemplateFilterBase().withTag(Tag.OTHER);
    private Tag _tag;
    private List<String> filterSomeValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.fileproperties.TemplateFilterBase$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilterBase$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilterBase$Tag = iArr;
            try {
                iArr[Tag.FILTER_SOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilterBase$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<TemplateFilterBase> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TemplateFilterBase deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            TemplateFilterBase templateFilterBase;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag == null) {
                hb1.m5791("Required field missing: .tag", f61Var);
                return null;
            }
            if ("filter_some".equals(readTag)) {
                StoneSerializer.expectField("filter_some", f61Var);
                templateFilterBase = TemplateFilterBase.filterSome((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
            } else {
                templateFilterBase = TemplateFilterBase.OTHER;
            }
            if (z) {
                return templateFilterBase;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return templateFilterBase;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TemplateFilterBase templateFilterBase, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilterBase$Tag[templateFilterBase.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("filter_some", w51Var);
            w51Var.mo5803("filter_some");
            StoneSerializers.list(StoneSerializers.string()).serialize((StoneSerializer) templateFilterBase.filterSomeValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        FILTER_SOME,
        OTHER
    }

    private TemplateFilterBase() {
    }

    public static TemplateFilterBase filterSome(List<String> list) {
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
                return new TemplateFilterBase().withTagAndFilterSome(Tag.FILTER_SOME, list);
            }
            str = "List has fewer than 1 items";
        }
        jk.m6316(str);
        return null;
    }

    private TemplateFilterBase withTag(Tag tag) {
        TemplateFilterBase templateFilterBase = new TemplateFilterBase();
        templateFilterBase._tag = tag;
        return templateFilterBase;
    }

    private TemplateFilterBase withTagAndFilterSome(Tag tag, List<String> list) {
        TemplateFilterBase templateFilterBase = new TemplateFilterBase();
        templateFilterBase._tag = tag;
        templateFilterBase.filterSomeValue = list;
        return templateFilterBase;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof TemplateFilterBase)) {
            TemplateFilterBase templateFilterBase = (TemplateFilterBase) obj;
            Tag tag = this._tag;
            if (tag == templateFilterBase._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$fileproperties$TemplateFilterBase$Tag[tag.ordinal()];
                if (i2 == 1) {
                    List<String> list = this.filterSomeValue;
                    List<String> list2 = templateFilterBase.filterSomeValue;
                    if (list == list2 || list.equals(list2)) {
                        return true;
                    }
                } else if (i2 == 2) {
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
        return Arrays.hashCode(new Object[]{this._tag, this.filterSomeValue});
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
