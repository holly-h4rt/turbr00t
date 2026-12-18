package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharingUserError;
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
public final class ListFilesContinueError {
    public static final ListFilesContinueError INVALID_CURSOR = new ListFilesContinueError().withTag(Tag.INVALID_CURSOR);
    public static final ListFilesContinueError OTHER = new ListFilesContinueError().withTag(Tag.OTHER);
    private Tag _tag;
    private SharingUserError userErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.ListFilesContinueError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$ListFilesContinueError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$ListFilesContinueError$Tag = iArr;
            try {
                iArr[Tag.USER_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ListFilesContinueError$Tag[Tag.INVALID_CURSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ListFilesContinueError$Tag[Tag.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ListFilesContinueError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ListFilesContinueError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            ListFilesContinueError listFilesContinueError;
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
            if ("user_error".equals(readTag)) {
                StoneSerializer.expectField("user_error", f61Var);
                listFilesContinueError = ListFilesContinueError.userError(SharingUserError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                listFilesContinueError = "invalid_cursor".equals(readTag) ? ListFilesContinueError.INVALID_CURSOR : ListFilesContinueError.OTHER;
            }
            if (z) {
                return listFilesContinueError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return listFilesContinueError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ListFilesContinueError listFilesContinueError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$ListFilesContinueError$Tag[listFilesContinueError.tag().ordinal()];
            if (i2 != 1) {
                w51Var.mo5811(i2 != 2 ? "other" : "invalid_cursor");
                return;
            }
            w51Var.mo5816();
            writeTag("user_error", w51Var);
            w51Var.mo5803("user_error");
            SharingUserError.Serializer.INSTANCE.serialize(listFilesContinueError.userErrorValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        USER_ERROR,
        INVALID_CURSOR,
        OTHER
    }

    private ListFilesContinueError() {
    }

    public static ListFilesContinueError userError(SharingUserError sharingUserError) {
        if (sharingUserError != null) {
            return new ListFilesContinueError().withTagAndUserError(Tag.USER_ERROR, sharingUserError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ListFilesContinueError withTag(Tag tag) {
        ListFilesContinueError listFilesContinueError = new ListFilesContinueError();
        listFilesContinueError._tag = tag;
        return listFilesContinueError;
    }

    private ListFilesContinueError withTagAndUserError(Tag tag, SharingUserError sharingUserError) {
        ListFilesContinueError listFilesContinueError = new ListFilesContinueError();
        listFilesContinueError._tag = tag;
        listFilesContinueError.userErrorValue = sharingUserError;
        return listFilesContinueError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ListFilesContinueError)) {
            ListFilesContinueError listFilesContinueError = (ListFilesContinueError) obj;
            Tag tag = this._tag;
            if (tag == listFilesContinueError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$ListFilesContinueError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    SharingUserError sharingUserError = this.userErrorValue;
                    SharingUserError sharingUserError2 = listFilesContinueError.userErrorValue;
                    if (sharingUserError == sharingUserError2 || sharingUserError.equals(sharingUserError2)) {
                        return true;
                    }
                } else if (i2 == 2 || i2 == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public SharingUserError getUserErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER_ERROR) {
            return this.userErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.userErrorValue});
    }

    public boolean isInvalidCursor() {
        return this._tag == Tag.INVALID_CURSOR;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isUserError() {
        return this._tag == Tag.USER_ERROR;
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
