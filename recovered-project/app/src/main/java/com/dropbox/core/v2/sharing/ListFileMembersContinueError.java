package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.sharing.SharingFileAccessError;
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
public final class ListFileMembersContinueError {
    public static final ListFileMembersContinueError INVALID_CURSOR = new ListFileMembersContinueError().withTag(Tag.INVALID_CURSOR);
    public static final ListFileMembersContinueError OTHER = new ListFileMembersContinueError().withTag(Tag.OTHER);
    private Tag _tag;
    private SharingFileAccessError accessErrorValue;
    private SharingUserError userErrorValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.ListFileMembersContinueError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$ListFileMembersContinueError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$ListFileMembersContinueError$Tag = iArr;
            try {
                iArr[Tag.USER_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ListFileMembersContinueError$Tag[Tag.ACCESS_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ListFileMembersContinueError$Tag[Tag.INVALID_CURSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$ListFileMembersContinueError$Tag[Tag.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ListFileMembersContinueError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ListFileMembersContinueError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            ListFileMembersContinueError listFileMembersContinueError;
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
                listFileMembersContinueError = ListFileMembersContinueError.userError(SharingUserError.Serializer.INSTANCE.deserialize(f61Var));
            } else if ("access_error".equals(readTag)) {
                StoneSerializer.expectField("access_error", f61Var);
                listFileMembersContinueError = ListFileMembersContinueError.accessError(SharingFileAccessError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                listFileMembersContinueError = "invalid_cursor".equals(readTag) ? ListFileMembersContinueError.INVALID_CURSOR : ListFileMembersContinueError.OTHER;
            }
            if (z) {
                return listFileMembersContinueError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return listFileMembersContinueError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ListFileMembersContinueError listFileMembersContinueError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$ListFileMembersContinueError$Tag[listFileMembersContinueError.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("user_error", w51Var);
                w51Var.mo5803("user_error");
                SharingUserError.Serializer.INSTANCE.serialize(listFileMembersContinueError.userErrorValue, w51Var);
            } else {
                if (i2 != 2) {
                    w51Var.mo5811(i2 != 3 ? "other" : "invalid_cursor");
                    return;
                }
                w51Var.mo5816();
                writeTag("access_error", w51Var);
                w51Var.mo5803("access_error");
                SharingFileAccessError.Serializer.INSTANCE.serialize(listFileMembersContinueError.accessErrorValue, w51Var);
            }
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        USER_ERROR,
        ACCESS_ERROR,
        INVALID_CURSOR,
        OTHER
    }

    private ListFileMembersContinueError() {
    }

    public static ListFileMembersContinueError accessError(SharingFileAccessError sharingFileAccessError) {
        if (sharingFileAccessError != null) {
            return new ListFileMembersContinueError().withTagAndAccessError(Tag.ACCESS_ERROR, sharingFileAccessError);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static ListFileMembersContinueError userError(SharingUserError sharingUserError) {
        if (sharingUserError != null) {
            return new ListFileMembersContinueError().withTagAndUserError(Tag.USER_ERROR, sharingUserError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private ListFileMembersContinueError withTag(Tag tag) {
        ListFileMembersContinueError listFileMembersContinueError = new ListFileMembersContinueError();
        listFileMembersContinueError._tag = tag;
        return listFileMembersContinueError;
    }

    private ListFileMembersContinueError withTagAndAccessError(Tag tag, SharingFileAccessError sharingFileAccessError) {
        ListFileMembersContinueError listFileMembersContinueError = new ListFileMembersContinueError();
        listFileMembersContinueError._tag = tag;
        listFileMembersContinueError.accessErrorValue = sharingFileAccessError;
        return listFileMembersContinueError;
    }

    private ListFileMembersContinueError withTagAndUserError(Tag tag, SharingUserError sharingUserError) {
        ListFileMembersContinueError listFileMembersContinueError = new ListFileMembersContinueError();
        listFileMembersContinueError._tag = tag;
        listFileMembersContinueError.userErrorValue = sharingUserError;
        return listFileMembersContinueError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ListFileMembersContinueError)) {
            ListFileMembersContinueError listFileMembersContinueError = (ListFileMembersContinueError) obj;
            Tag tag = this._tag;
            if (tag == listFileMembersContinueError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$ListFileMembersContinueError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    SharingUserError sharingUserError = this.userErrorValue;
                    SharingUserError sharingUserError2 = listFileMembersContinueError.userErrorValue;
                    if (sharingUserError == sharingUserError2 || sharingUserError.equals(sharingUserError2)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    SharingFileAccessError sharingFileAccessError = this.accessErrorValue;
                    SharingFileAccessError sharingFileAccessError2 = listFileMembersContinueError.accessErrorValue;
                    if (sharingFileAccessError == sharingFileAccessError2 || sharingFileAccessError.equals(sharingFileAccessError2)) {
                        return true;
                    }
                } else if (i2 == 3 || i2 == 4) {
                    return true;
                }
            }
        }
        return false;
    }

    public SharingFileAccessError getAccessErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.ACCESS_ERROR) {
            return this.accessErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.ACCESS_ERROR, but was Tag.");
        return null;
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
        return Arrays.hashCode(new Object[]{this._tag, this.userErrorValue, this.accessErrorValue});
    }

    public boolean isAccessError() {
        return this._tag == Tag.ACCESS_ERROR;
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
