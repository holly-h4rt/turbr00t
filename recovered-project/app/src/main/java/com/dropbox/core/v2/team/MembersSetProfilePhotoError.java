package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.account.SetProfilePhotoError;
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
public final class MembersSetProfilePhotoError {
    private Tag _tag;
    private SetProfilePhotoError photoErrorValue;
    public static final MembersSetProfilePhotoError USER_NOT_FOUND = new MembersSetProfilePhotoError().withTag(Tag.USER_NOT_FOUND);
    public static final MembersSetProfilePhotoError USER_NOT_IN_TEAM = new MembersSetProfilePhotoError().withTag(Tag.USER_NOT_IN_TEAM);
    public static final MembersSetProfilePhotoError SET_PROFILE_DISALLOWED = new MembersSetProfilePhotoError().withTag(Tag.SET_PROFILE_DISALLOWED);
    public static final MembersSetProfilePhotoError OTHER = new MembersSetProfilePhotoError().withTag(Tag.OTHER);

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersSetProfilePhotoError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersSetProfilePhotoError$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersSetProfilePhotoError$Tag = iArr;
            try {
                iArr[Tag.USER_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfilePhotoError$Tag[Tag.USER_NOT_IN_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfilePhotoError$Tag[Tag.SET_PROFILE_DISALLOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfilePhotoError$Tag[Tag.PHOTO_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfilePhotoError$Tag[Tag.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersSetProfilePhotoError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersSetProfilePhotoError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            MembersSetProfilePhotoError membersSetProfilePhotoError;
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
            if ("user_not_found".equals(readTag)) {
                membersSetProfilePhotoError = MembersSetProfilePhotoError.USER_NOT_FOUND;
            } else if ("user_not_in_team".equals(readTag)) {
                membersSetProfilePhotoError = MembersSetProfilePhotoError.USER_NOT_IN_TEAM;
            } else if ("set_profile_disallowed".equals(readTag)) {
                membersSetProfilePhotoError = MembersSetProfilePhotoError.SET_PROFILE_DISALLOWED;
            } else if ("photo_error".equals(readTag)) {
                StoneSerializer.expectField("photo_error", f61Var);
                membersSetProfilePhotoError = MembersSetProfilePhotoError.photoError(SetProfilePhotoError.Serializer.INSTANCE.deserialize(f61Var));
            } else {
                membersSetProfilePhotoError = MembersSetProfilePhotoError.OTHER;
            }
            if (z) {
                return membersSetProfilePhotoError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return membersSetProfilePhotoError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersSetProfilePhotoError membersSetProfilePhotoError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersSetProfilePhotoError$Tag[membersSetProfilePhotoError.tag().ordinal()];
            if (i2 == 1) {
                str = "user_not_found";
            } else if (i2 == 2) {
                str = "user_not_in_team";
            } else if (i2 == 3) {
                str = "set_profile_disallowed";
            } else {
                if (i2 == 4) {
                    w51Var.mo5816();
                    writeTag("photo_error", w51Var);
                    w51Var.mo5803("photo_error");
                    SetProfilePhotoError.Serializer.INSTANCE.serialize(membersSetProfilePhotoError.photoErrorValue, w51Var);
                    w51Var.mo5798();
                    return;
                }
                str = "other";
            }
            w51Var.mo5811(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        USER_NOT_FOUND,
        USER_NOT_IN_TEAM,
        SET_PROFILE_DISALLOWED,
        PHOTO_ERROR,
        OTHER
    }

    private MembersSetProfilePhotoError() {
    }

    public static MembersSetProfilePhotoError photoError(SetProfilePhotoError setProfilePhotoError) {
        if (setProfilePhotoError != null) {
            return new MembersSetProfilePhotoError().withTagAndPhotoError(Tag.PHOTO_ERROR, setProfilePhotoError);
        }
        jk.m6316("Value is null");
        return null;
    }

    private MembersSetProfilePhotoError withTag(Tag tag) {
        MembersSetProfilePhotoError membersSetProfilePhotoError = new MembersSetProfilePhotoError();
        membersSetProfilePhotoError._tag = tag;
        return membersSetProfilePhotoError;
    }

    private MembersSetProfilePhotoError withTagAndPhotoError(Tag tag, SetProfilePhotoError setProfilePhotoError) {
        MembersSetProfilePhotoError membersSetProfilePhotoError = new MembersSetProfilePhotoError();
        membersSetProfilePhotoError._tag = tag;
        membersSetProfilePhotoError.photoErrorValue = setProfilePhotoError;
        return membersSetProfilePhotoError;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MembersSetProfilePhotoError)) {
            MembersSetProfilePhotoError membersSetProfilePhotoError = (MembersSetProfilePhotoError) obj;
            Tag tag = this._tag;
            if (tag == membersSetProfilePhotoError._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersSetProfilePhotoError$Tag[tag.ordinal()];
                if (i2 == 1 || i2 == 2 || i2 == 3) {
                    return true;
                }
                if (i2 == 4) {
                    SetProfilePhotoError setProfilePhotoError = this.photoErrorValue;
                    SetProfilePhotoError setProfilePhotoError2 = membersSetProfilePhotoError.photoErrorValue;
                    if (setProfilePhotoError == setProfilePhotoError2 || setProfilePhotoError.equals(setProfilePhotoError2)) {
                        return true;
                    }
                } else if (i2 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public SetProfilePhotoError getPhotoErrorValue() {
        Tag tag = this._tag;
        if (tag == Tag.PHOTO_ERROR) {
            return this.photoErrorValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PHOTO_ERROR, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.photoErrorValue});
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPhotoError() {
        return this._tag == Tag.PHOTO_ERROR;
    }

    public boolean isSetProfileDisallowed() {
        return this._tag == Tag.SET_PROFILE_DISALLOWED;
    }

    public boolean isUserNotFound() {
        return this._tag == Tag.USER_NOT_FOUND;
    }

    public boolean isUserNotInTeam() {
        return this._tag == Tag.USER_NOT_IN_TEAM;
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
