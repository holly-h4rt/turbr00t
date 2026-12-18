package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.google.android.gms.common.Scopes;
import i.ab2;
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
public final class UserSelectorArg {
    private Tag _tag;
    private String emailValue;
    private String externalIdValue;
    private String teamMemberIdValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.UserSelectorArg$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$UserSelectorArg$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$UserSelectorArg$Tag = iArr;
            try {
                iArr[Tag.TEAM_MEMBER_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UserSelectorArg$Tag[Tag.EXTERNAL_ID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$UserSelectorArg$Tag[Tag.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UserSelectorArg> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UserSelectorArg deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            UserSelectorArg email;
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
                if ("team_member_id".equals(readTag)) {
                    email = UserSelectorArg.teamMemberId((String) f30.m5273("team_member_id", f61Var, f61Var));
                } else if ("external_id".equals(readTag)) {
                    email = UserSelectorArg.externalId((String) f30.m5273("external_id", f61Var, f61Var));
                } else if (Scopes.EMAIL.equals(readTag)) {
                    email = UserSelectorArg.email((String) f30.m5273(Scopes.EMAIL, f61Var, f61Var));
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return email;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return email;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UserSelectorArg userSelectorArg, w51 w51Var) {
            StoneSerializer<String> string;
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$UserSelectorArg$Tag[userSelectorArg.tag().ordinal()];
            if (i2 == 1) {
                w51Var.mo5816();
                writeTag("team_member_id", w51Var);
                w51Var.mo5803("team_member_id");
                string = StoneSerializers.string();
                str = userSelectorArg.teamMemberIdValue;
            } else if (i2 == 2) {
                w51Var.mo5816();
                writeTag("external_id", w51Var);
                w51Var.mo5803("external_id");
                string = StoneSerializers.string();
                str = userSelectorArg.externalIdValue;
            } else {
                if (i2 != 3) {
                    ab2.m3406(userSelectorArg.tag(), "Unrecognized tag: ");
                    return;
                }
                w51Var.mo5816();
                writeTag(Scopes.EMAIL, w51Var);
                w51Var.mo5803(Scopes.EMAIL);
                string = StoneSerializers.string();
                str = userSelectorArg.emailValue;
            }
            string.serialize((StoneSerializer<String>) str, w51Var);
            w51Var.mo5798();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        TEAM_MEMBER_ID,
        EXTERNAL_ID,
        EMAIL
    }

    private UserSelectorArg() {
    }

    public static UserSelectorArg email(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new UserSelectorArg().withTagAndEmail(Tag.EMAIL, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static UserSelectorArg externalId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else {
            if (str.length() <= 64) {
                return new UserSelectorArg().withTagAndExternalId(Tag.EXTERNAL_ID, str);
            }
            str2 = "String is longer than 64";
        }
        jk.m6316(str2);
        return null;
    }

    public static UserSelectorArg teamMemberId(String str) {
        if (str != null) {
            return new UserSelectorArg().withTagAndTeamMemberId(Tag.TEAM_MEMBER_ID, str);
        }
        jk.m6316("Value is null");
        return null;
    }

    private UserSelectorArg withTag(Tag tag) {
        UserSelectorArg userSelectorArg = new UserSelectorArg();
        userSelectorArg._tag = tag;
        return userSelectorArg;
    }

    private UserSelectorArg withTagAndEmail(Tag tag, String str) {
        UserSelectorArg userSelectorArg = new UserSelectorArg();
        userSelectorArg._tag = tag;
        userSelectorArg.emailValue = str;
        return userSelectorArg;
    }

    private UserSelectorArg withTagAndExternalId(Tag tag, String str) {
        UserSelectorArg userSelectorArg = new UserSelectorArg();
        userSelectorArg._tag = tag;
        userSelectorArg.externalIdValue = str;
        return userSelectorArg;
    }

    private UserSelectorArg withTagAndTeamMemberId(Tag tag, String str) {
        UserSelectorArg userSelectorArg = new UserSelectorArg();
        userSelectorArg._tag = tag;
        userSelectorArg.teamMemberIdValue = str;
        return userSelectorArg;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof UserSelectorArg)) {
            UserSelectorArg userSelectorArg = (UserSelectorArg) obj;
            Tag tag = this._tag;
            if (tag == userSelectorArg._tag) {
                int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$UserSelectorArg$Tag[tag.ordinal()];
                if (i2 == 1) {
                    String str3 = this.teamMemberIdValue;
                    String str4 = userSelectorArg.teamMemberIdValue;
                    if (str3 == str4 || str3.equals(str4)) {
                        return true;
                    }
                } else if (i2 == 2) {
                    String str5 = this.externalIdValue;
                    String str6 = userSelectorArg.externalIdValue;
                    if (str5 == str6 || str5.equals(str6)) {
                        return true;
                    }
                } else if (i2 == 3 && ((str = this.emailValue) == (str2 = userSelectorArg.emailValue) || str.equals(str2))) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getEmailValue() {
        Tag tag = this._tag;
        if (tag == Tag.EMAIL) {
            return this.emailValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.EMAIL, but was Tag.");
        return null;
    }

    public String getExternalIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.EXTERNAL_ID) {
            return this.externalIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.EXTERNAL_ID, but was Tag.");
        return null;
    }

    public String getTeamMemberIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEAM_MEMBER_ID) {
            return this.teamMemberIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEAM_MEMBER_ID, but was Tag.");
        return null;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this._tag, this.teamMemberIdValue, this.externalIdValue, this.emailValue});
    }

    public boolean isEmail() {
        return this._tag == Tag.EMAIL;
    }

    public boolean isExternalId() {
        return this._tag == Tag.EXTERNAL_ID;
    }

    public boolean isTeamMemberId() {
        return this._tag == Tag.TEAM_MEMBER_ID;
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
