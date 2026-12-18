package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.paper.PaperApiCursorError;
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
public final class ListDocsCursorError {
    public static final ListDocsCursorError OTHER = new ListDocsCursorError().withTag(Tag.OTHER);
    private Tag _tag;
    private PaperApiCursorError cursorErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.ListDocsCursorError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$ListDocsCursorError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$ListDocsCursorError$Tag = iArr;
            try {
                iArr[Tag.CURSOR_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$ListDocsCursorError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ListDocsCursorError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ListDocsCursorError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            ListDocsCursorError listDocsCursorError;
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
            if ("cursor_error".equals(readTag)) {
                StoneSerializer.expectField("cursor_error", f61Var);
                listDocsCursorError = ListDocsCursorError.cursorError(PaperApiCursorError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                listDocsCursorError = ListDocsCursorError.OTHER;
            }
            if (z) {
                return listDocsCursorError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return listDocsCursorError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ListDocsCursorError listDocsCursorError, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$ListDocsCursorError$Tag[listDocsCursorError.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("cursor_error", w51Var);
            w51Var.mo5803("cursor_error");
            PaperApiCursorError.Serializer.INSTANCE.serialize(listDocsCursorError.cursorErrorValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        CURSOR_ERROR,
        OTHER
    }

    private ListDocsCursorError() {
    }

    public static ListDocsCursorError cursorError(PaperApiCursorError paperApiCursorError) {
        if (paperApiCursorError != null) {
            return new ListDocsCursorError().withTagAndCursorError(Tag.CURSOR_ERROR, paperApiCursorError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ListDocsCursorError withTag(Tag tag) {
        ListDocsCursorError listDocsCursorError = new ListDocsCursorError();
        listDocsCursorError._tag = tag;
        return listDocsCursorError;
    }

    private ListDocsCursorError withTagAndCursorError(Tag tag, PaperApiCursorError paperApiCursorError) {
        ListDocsCursorError listDocsCursorError = new ListDocsCursorError();
        listDocsCursorError._tag = tag;
        listDocsCursorError.cursorErrorValue = paperApiCursorError;
        return listDocsCursorError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ListDocsCursorError)) {
            ListDocsCursorError listDocsCursorError = (ListDocsCursorError) obj;
            Tag tag = this._tag;
            if (tag == listDocsCursorError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$ListDocsCursorError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    PaperApiCursorError paperApiCursorError = this.cursorErrorValue;
                    PaperApiCursorError paperApiCursorError2 = listDocsCursorError.cursorErrorValue;
                    if (paperApiCursorError == paperApiCursorError2 || paperApiCursorError.equals(paperApiCursorError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public PaperApiCursorError getCursorErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.CURSOR_ERROR) {
            return this.cursorErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.CURSOR_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.cursorErrorValue});
    }

    public boolean isCursorError() {
        return this._tag == Tag.CURSOR_ERROR;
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
