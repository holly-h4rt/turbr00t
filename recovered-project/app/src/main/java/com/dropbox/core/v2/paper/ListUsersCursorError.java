package com.dropbox.core.v2.paper;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.paper.PaperApiCursorError;
import i.ab2;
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
public final class ListUsersCursorError {
    private Tag _tag;
    private PaperApiCursorError cursorErrorValue;
    public static final ListUsersCursorError INSUFFICIENT_PERMISSIONS = new ListUsersCursorError().withTag(Tag.INSUFFICIENT_PERMISSIONS);
    public static final ListUsersCursorError OTHER = new ListUsersCursorError().withTag(Tag.OTHER);
    public static final ListUsersCursorError DOC_NOT_FOUND = new ListUsersCursorError().withTag(Tag.DOC_NOT_FOUND);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.ListUsersCursorError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$ListUsersCursorError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$ListUsersCursorError$Tag = iArr;
            try {
                iArr[Tag.INSUFFICIENT_PERMISSIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$ListUsersCursorError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$ListUsersCursorError$Tag[Tag.DOC_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$ListUsersCursorError$Tag[Tag.CURSOR_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ListUsersCursorError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ListUsersCursorError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            ListUsersCursorError cursorError;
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
                if ("insufficient_permissions".equals(readTag)) {
                    cursorError = ListUsersCursorError.INSUFFICIENT_PERMISSIONS;
                } else if ("other".equals(readTag)) {
                    cursorError = ListUsersCursorError.OTHER;
                } else if ("doc_not_found".equals(readTag)) {
                    cursorError = ListUsersCursorError.DOC_NOT_FOUND;
                } else if ("cursor_error".equals(readTag)) {
                    StoneSerializer.expectField("cursor_error", f61Var);
                    cursorError = ListUsersCursorError.cursorError(PaperApiCursorError.Serializer.INSTANCE.deserialize(f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return cursorError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return cursorError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ListUsersCursorError listUsersCursorError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$ListUsersCursorError$Tag[listUsersCursorError.tag().ordinal()];
            if (i2 == 1) {
                str = "insufficient_permissions";
            } else if (i2 == 2) {
                str = "other";
            } else {
                if (i2 != 3) {
                    if (i2 != 4) {
                        ab2.m3406(listUsersCursorError.tag(), "Unrecognized tag: ");
                        return;
                    }
                    w51Var.mo5816();
                    writeTag("cursor_error", w51Var);
                    w51Var.mo5803("cursor_error");
                    PaperApiCursorError.Serializer.INSTANCE.serialize(listUsersCursorError.cursorErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                }
                str = "doc_not_found";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        INSUFFICIENT_PERMISSIONS,
        OTHER,
        DOC_NOT_FOUND,
        CURSOR_ERROR
    }

    private ListUsersCursorError() {
    }

    public static ListUsersCursorError cursorError(PaperApiCursorError paperApiCursorError) {
        if (paperApiCursorError != null) {
            return new ListUsersCursorError().withTagAndCursorError(Tag.CURSOR_ERROR, paperApiCursorError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ListUsersCursorError withTag(Tag tag) {
        ListUsersCursorError listUsersCursorError = new ListUsersCursorError();
        listUsersCursorError._tag = tag;
        return listUsersCursorError;
    }

    private ListUsersCursorError withTagAndCursorError(Tag tag, PaperApiCursorError paperApiCursorError) {
        ListUsersCursorError listUsersCursorError = new ListUsersCursorError();
        listUsersCursorError._tag = tag;
        listUsersCursorError.cursorErrorValue = paperApiCursorError;
        return listUsersCursorError;
    }

    public boolean equals(Object obj) {
        PaperApiCursorError paperApiCursorError;
        PaperApiCursorError paperApiCursorError2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ListUsersCursorError)) {
            ListUsersCursorError listUsersCursorError = (ListUsersCursorError) obj;
            Tag tag = this._tag;
            if (tag == listUsersCursorError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$ListUsersCursorError$Tag[tag.ordinal()];
                if (i2 == 1 || i2 == 2 || i2 == 3) {
                    return true;
                }
                if (i2 == 4 && ((paperApiCursorError = this.cursorErrorValue) == (paperApiCursorError2 = listUsersCursorError.cursorErrorValue) || paperApiCursorError.equals(paperApiCursorError2))) {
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
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.cursorErrorValue});
    }

    public boolean isCursorError() {
        return this._tag == Tag.CURSOR_ERROR;
    }

    public boolean isDocNotFound() {
        return this._tag == Tag.DOC_NOT_FOUND;
    }

    public boolean isInsufficientPermissions() {
        return this._tag == Tag.INSUFFICIENT_PERMISSIONS;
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
