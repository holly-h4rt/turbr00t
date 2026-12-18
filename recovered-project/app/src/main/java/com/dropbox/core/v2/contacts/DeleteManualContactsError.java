package com.dropbox.core.v2.contacts;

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
public final class DeleteManualContactsError {
    public static final DeleteManualContactsError OTHER = new DeleteManualContactsError().withTag(Tag.OTHER);
    private Tag _tag;
    private List<String> contactsNotFoundValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.contacts.DeleteManualContactsError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$contacts$DeleteManualContactsError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$contacts$DeleteManualContactsError$Tag = iArr;
            try {
                iArr[Tag.CONTACTS_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$contacts$DeleteManualContactsError$Tag[Tag.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DeleteManualContactsError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DeleteManualContactsError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            DeleteManualContactsError deleteManualContactsError;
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
            if ("contacts_not_found".equals(readTag)) {
                StoneSerializer.expectField("contacts_not_found", f61Var);
                deleteManualContactsError = DeleteManualContactsError.contactsNotFound((List) StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var));
            } else {
                deleteManualContactsError = DeleteManualContactsError.OTHER;
            }
            if (z) {
                return deleteManualContactsError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return deleteManualContactsError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DeleteManualContactsError deleteManualContactsError, w51 w51Var) {
            if (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$contacts$DeleteManualContactsError$Tag[deleteManualContactsError.tag().ordinal()] != 1) {
                w51Var.mo5811("other");
                return;
            }
            w51Var.mo5816();
            writeTag("contacts_not_found", w51Var);
            w51Var.mo5803("contacts_not_found");
            StoneSerializers.list(StoneSerializers.string()).serialize((StoneSerializer) deleteManualContactsError.contactsNotFoundValue, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        CONTACTS_NOT_FOUND,
        OTHER
    }

    private DeleteManualContactsError() {
    }

    public static DeleteManualContactsError contactsNotFound(List<String> list) {
        String str;
        if (list != null) {
            for (String str2 : list) {
                if (str2 == null) {
                    str = "An item in list is null";
                } else if (str2.length() > 255) {
                    str = "Stringan item in list is longer than 255";
                } else if (!Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str2)) {
                    str = "Stringan item in list does not match pattern";
                }
            }
            return new DeleteManualContactsError().withTagAndContactsNotFound(Tag.CONTACTS_NOT_FOUND, list);
        }
        str = "Value is null";
        jk.m6316(str);
        return null;
    }

    private DeleteManualContactsError withTag(Tag tag) {
        DeleteManualContactsError deleteManualContactsError = new DeleteManualContactsError();
        deleteManualContactsError._tag = tag;
        return deleteManualContactsError;
    }

    private DeleteManualContactsError withTagAndContactsNotFound(Tag tag, List<String> list) {
        DeleteManualContactsError deleteManualContactsError = new DeleteManualContactsError();
        deleteManualContactsError._tag = tag;
        deleteManualContactsError.contactsNotFoundValue = list;
        return deleteManualContactsError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof DeleteManualContactsError)) {
            DeleteManualContactsError deleteManualContactsError = (DeleteManualContactsError) obj;
            Tag tag = this._tag;
            if (tag == deleteManualContactsError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$contacts$DeleteManualContactsError$Tag[tag.ordinal()];
                if (i2 == 1) {
                    List<String> list = this.contactsNotFoundValue;
                    List<String> list2 = deleteManualContactsError.contactsNotFoundValue;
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

    public List<String> getContactsNotFoundValue() {
        Tag tag = this._tag;
        if (tag == Tag.CONTACTS_NOT_FOUND) {
            return this.contactsNotFoundValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.CONTACTS_NOT_FOUND, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.contactsNotFoundValue});
    }

    public boolean isContactsNotFound() {
        return this._tag == Tag.CONTACTS_NOT_FOUND;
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
