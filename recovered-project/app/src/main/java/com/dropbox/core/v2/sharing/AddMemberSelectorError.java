package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.jw0;
import i.o61;
import i.w51;
import java.util.Arrays;
import java.util.regex.Pattern;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AddMemberSelectorError {
    public static final AddMemberSelectorError AUTOMATIC_GROUP = new AddMemberSelectorError().withTag(Tag.AUTOMATIC_GROUP);
    public static final AddMemberSelectorError GROUP_DELETED = new AddMemberSelectorError().withTag(Tag.GROUP_DELETED);
    public static final AddMemberSelectorError GROUP_NOT_ON_TEAM = new AddMemberSelectorError().withTag(Tag.GROUP_NOT_ON_TEAM);
    public static final AddMemberSelectorError OTHER = new AddMemberSelectorError().withTag(Tag.OTHER);
    private Tag _tag;
    private String invalidDropboxIdValue;
    private String invalidEmailValue;
    private String unverifiedDropboxIdValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.AddMemberSelectorError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag = iArr;
            try {
                iArr[Tag.AUTOMATIC_GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag[Tag.INVALID_DROPBOX_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag[Tag.INVALID_EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag[Tag.UNVERIFIED_DROPBOX_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag[Tag.GROUP_DELETED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag[Tag.GROUP_NOT_ON_TEAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag[Tag.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<AddMemberSelectorError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AddMemberSelectorError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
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
            AddMemberSelectorError invalidDropboxId = "automatic_group".equals(readTag) ? AddMemberSelectorError.AUTOMATIC_GROUP : "invalid_dropbox_id".equals(readTag) ? AddMemberSelectorError.invalidDropboxId((String) f30.m5273("invalid_dropbox_id", f61Var, f61Var)) : "invalid_email".equals(readTag) ? AddMemberSelectorError.invalidEmail((String) f30.m5273("invalid_email", f61Var, f61Var)) : "unverified_dropbox_id".equals(readTag) ? AddMemberSelectorError.unverifiedDropboxId((String) f30.m5273("unverified_dropbox_id", f61Var, f61Var)) : "group_deleted".equals(readTag) ? AddMemberSelectorError.GROUP_DELETED : "group_not_on_team".equals(readTag) ? AddMemberSelectorError.GROUP_NOT_ON_TEAM : AddMemberSelectorError.OTHER;
            if (z) {
                return invalidDropboxId;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return invalidDropboxId;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AddMemberSelectorError addMemberSelectorError, w51 w51Var) {
            String str;
            StoneSerializer<String> string;
            String str2;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag[addMemberSelectorError.tag().ordinal()]) {
                case 1:
                    str = "automatic_group";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("invalid_dropbox_id", w51Var);
                    w51Var.mo5803("invalid_dropbox_id");
                    string = StoneSerializers.string();
                    str2 = addMemberSelectorError.invalidDropboxIdValue;
                    break;
                case 3:
                    w51Var.mo5816();
                    writeTag("invalid_email", w51Var);
                    w51Var.mo5803("invalid_email");
                    string = StoneSerializers.string();
                    str2 = addMemberSelectorError.invalidEmailValue;
                    break;
                case 4:
                    w51Var.mo5816();
                    writeTag("unverified_dropbox_id", w51Var);
                    w51Var.mo5803("unverified_dropbox_id");
                    string = StoneSerializers.string();
                    str2 = addMemberSelectorError.unverifiedDropboxIdValue;
                    break;
                case 5:
                    str = "group_deleted";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "group_not_on_team";
                    w51Var.mo5811(str);
                    return;
                default:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
            }
            string.serialize((StoneSerializer<String>) str2, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        AUTOMATIC_GROUP,
        INVALID_DROPBOX_ID,
        INVALID_EMAIL,
        UNVERIFIED_DROPBOX_ID,
        GROUP_DELETED,
        GROUP_NOT_ON_TEAM,
        OTHER
    }

    private AddMemberSelectorError() {
    }

    public static AddMemberSelectorError invalidDropboxId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (str.length() >= 1) {
                return new AddMemberSelectorError().withTagAndInvalidDropboxId(Tag.INVALID_DROPBOX_ID, str);
            }
            str2 = "String is shorter than 1";
        }
        jk.m6316(str2);
        return null;
    }

    public static AddMemberSelectorError invalidEmail(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new AddMemberSelectorError().withTagAndInvalidEmail(Tag.INVALID_EMAIL, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static AddMemberSelectorError unverifiedDropboxId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (str.length() >= 1) {
                return new AddMemberSelectorError().withTagAndUnverifiedDropboxId(Tag.UNVERIFIED_DROPBOX_ID, str);
            }
            str2 = "String is shorter than 1";
        }
        jk.m6316(str2);
        return null;
    }

    private AddMemberSelectorError withTag(Tag tag) {
        AddMemberSelectorError addMemberSelectorError = new AddMemberSelectorError();
        addMemberSelectorError._tag = tag;
        return addMemberSelectorError;
    }

    private AddMemberSelectorError withTagAndInvalidDropboxId(Tag tag, String str) {
        AddMemberSelectorError addMemberSelectorError = new AddMemberSelectorError();
        addMemberSelectorError._tag = tag;
        addMemberSelectorError.invalidDropboxIdValue = str;
        return addMemberSelectorError;
    }

    private AddMemberSelectorError withTagAndInvalidEmail(Tag tag, String str) {
        AddMemberSelectorError addMemberSelectorError = new AddMemberSelectorError();
        addMemberSelectorError._tag = tag;
        addMemberSelectorError.invalidEmailValue = str;
        return addMemberSelectorError;
    }

    private AddMemberSelectorError withTagAndUnverifiedDropboxId(Tag tag, String str) {
        AddMemberSelectorError addMemberSelectorError = new AddMemberSelectorError();
        addMemberSelectorError._tag = tag;
        addMemberSelectorError.unverifiedDropboxIdValue = str;
        return addMemberSelectorError;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x001a. Please report as an issue. */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof AddMemberSelectorError)) {
            AddMemberSelectorError addMemberSelectorError = (AddMemberSelectorError) obj;
            Tag tag = this._tag;
            if (tag == addMemberSelectorError._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$AddMemberSelectorError$Tag[tag.ordinal()]) {
                    case 1:
                    case 5:
                    case 6:
                    case 7:
                        return true;
                    case 2:
                        String str = this.invalidDropboxIdValue;
                        String str2 = addMemberSelectorError.invalidDropboxIdValue;
                        if (str == str2 || str.equals(str2)) {
                            return true;
                        }
                        break;
                    case 3:
                        String str3 = this.invalidEmailValue;
                        String str4 = addMemberSelectorError.invalidEmailValue;
                        if (str3 == str4 || str3.equals(str4)) {
                            return true;
                        }
                        break;
                    case 4:
                        String str5 = this.unverifiedDropboxIdValue;
                        String str6 = addMemberSelectorError.unverifiedDropboxIdValue;
                        if (str5 == str6 || str5.equals(str6)) {
                            return true;
                        }
                        break;
                }
            }
        }
        return false;
    }

    public String getInvalidDropboxIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.INVALID_DROPBOX_ID) {
            return this.invalidDropboxIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.INVALID_DROPBOX_ID, but was Tag.");
        return null;
    }

    public String getInvalidEmailValue() {
        Tag tag = this._tag;
        if (tag == Tag.INVALID_EMAIL) {
            return this.invalidEmailValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.INVALID_EMAIL, but was Tag.");
        return null;
    }

    public String getUnverifiedDropboxIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.UNVERIFIED_DROPBOX_ID) {
            return this.unverifiedDropboxIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.UNVERIFIED_DROPBOX_ID, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.invalidDropboxIdValue, this.invalidEmailValue, this.unverifiedDropboxIdValue});
    }

    public boolean isAutomaticGroup() {
        return this._tag == Tag.AUTOMATIC_GROUP;
    }

    public boolean isGroupDeleted() {
        return this._tag == Tag.GROUP_DELETED;
    }

    public boolean isGroupNotOnTeam() {
        return this._tag == Tag.GROUP_NOT_ON_TEAM;
    }

    public boolean isInvalidDropboxId() {
        return this._tag == Tag.INVALID_DROPBOX_ID;
    }

    public boolean isInvalidEmail() {
        return this._tag == Tag.INVALID_EMAIL;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isUnverifiedDropboxId() {
        return this._tag == Tag.UNVERIFIED_DROPBOX_ID;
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
