package com.dropbox.core.v2.files;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.fileproperties.TemplateError;
import com.dropbox.core.v2.files.LookupError;
import i.cu1;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ListFolderError {
    public static final ListFolderError OTHER = new ListFolderError().withTag(Tag.OTHER);
    private Tag _tag;
    private LookupError pathValue;
    private TemplateError templateErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.ListFolderError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$ListFolderError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$files$ListFolderError$Tag = iArr;
            try {
                iArr[Tag.PATH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ListFolderError$Tag[Tag.TEMPLATE_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ListFolderError$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ListFolderError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ListFolderError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            ListFolderError listFolderError;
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
            if ("path".equals(readTag)) {
                StoneSerializer.expectField("path", f61Var);
                listFolderError = ListFolderError.path(LookupError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("template_error".equals(readTag)) {
                StoneSerializer.expectField("template_error", f61Var);
                listFolderError = ListFolderError.templateError(TemplateError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                listFolderError = ListFolderError.OTHER;
            }
            if (z) {
                return listFolderError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return listFolderError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ListFolderError listFolderError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$ListFolderError$Tag[listFolderError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("path", w51Var);
                w51Var.mo5803("path");
                LookupError.Serializer.INSTANCE.serialize(listFolderError.pathValue, w51Var);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811("other");
                    return;
                }
                w51Var.mo5816();
                writeTag("template_error", w51Var);
                w51Var.mo5803("template_error");
                TemplateError.Serializer.INSTANCE.serialize(listFolderError.templateErrorValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        PATH,
        TEMPLATE_ERROR,
        OTHER
    }

    private ListFolderError() {
    }

    public static ListFolderError path(LookupError lookupError) {
        if (lookupError != null) {
            return new ListFolderError().withTagAndPath(Tag.PATH, lookupError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ListFolderError templateError(TemplateError templateError) {
        if (templateError != null) {
            return new ListFolderError().withTagAndTemplateError(Tag.TEMPLATE_ERROR, templateError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ListFolderError withTag(Tag tag) {
        ListFolderError listFolderError = new ListFolderError();
        listFolderError._tag = tag;
        return listFolderError;
    }

    private ListFolderError withTagAndPath(Tag tag, LookupError lookupError) {
        ListFolderError listFolderError = new ListFolderError();
        listFolderError._tag = tag;
        listFolderError.pathValue = lookupError;
        return listFolderError;
    }

    private ListFolderError withTagAndTemplateError(Tag tag, TemplateError templateError) {
        ListFolderError listFolderError = new ListFolderError();
        listFolderError._tag = tag;
        listFolderError.templateErrorValue = templateError;
        return listFolderError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ListFolderError)) {
            ListFolderError listFolderError = (ListFolderError) obj;
            Tag tag = this._tag;
            if (tag == listFolderError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$ListFolderError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    LookupError lookupError = this.pathValue;
                    LookupError lookupError2 = listFolderError.pathValue;
                    if (lookupError == lookupError2 || lookupError.equals(lookupError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    TemplateError templateError = this.templateErrorValue;
                    TemplateError templateError2 = listFolderError.templateErrorValue;
                    if (templateError == templateError2 || templateError.equals(templateError2)) {
                        return true;
                    }
                } else if (i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public LookupError getPathValue() {
        Tag tag = this._tag;
        if (tag == Tag.PATH) {
            return this.pathValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PATH, but was Tag.");
        return null;
    }

    public TemplateError getTemplateErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEMPLATE_ERROR) {
            return this.templateErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEMPLATE_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.pathValue, this.templateErrorValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPath() {
        return this._tag == Tag.PATH;
    }

    public boolean isTemplateError() {
        return this._tag == Tag.TEMPLATE_ERROR;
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
