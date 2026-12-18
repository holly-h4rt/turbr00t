package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.UnionSerializer;
import com.dropbox.core.v2.team.TeamMemberInfoV2;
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
public final class MemberAddV2Result {
    public static final MemberAddV2Result OTHER = new MemberAddV2Result().withTag(Tag.OTHER);
    private Tag _tag;
    private String duplicateExternalMemberIdValue;
    private String duplicateMemberPersistentIdValue;
    private String freeTeamMemberLimitReachedValue;
    private String persistentIdDisabledValue;
    private TeamMemberInfoV2 successValue;
    private String teamLicenseLimitValue;
    private String userAlreadyOnTeamValue;
    private String userAlreadyPairedValue;
    private String userCreationFailedValue;
    private String userMigrationFailedValue;
    private String userOnAnotherTeamValue;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MemberAddV2Result$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag;

        static {
            int[] iArr = new int[Tag.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag = iArr;
            try {
                iArr[Tag.TEAM_LICENSE_LIMIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.FREE_TEAM_MEMBER_LIMIT_REACHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.USER_ALREADY_ON_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.USER_ON_ANOTHER_TEAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.USER_ALREADY_PAIRED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.USER_MIGRATION_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.DUPLICATE_EXTERNAL_MEMBER_ID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.DUPLICATE_MEMBER_PERSISTENT_ID.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.PERSISTENT_ID_DISABLED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.USER_CREATION_FAILED.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.SUCCESS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[Tag.OTHER.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MemberAddV2Result> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MemberAddV2Result deserialize(f61 f61Var) {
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
            MemberAddV2Result teamLicenseLimit = "team_license_limit".equals(readTag) ? MemberAddV2Result.teamLicenseLimit((String) f30.m5273("team_license_limit", f61Var, f61Var)) : "free_team_member_limit_reached".equals(readTag) ? MemberAddV2Result.freeTeamMemberLimitReached((String) f30.m5273("free_team_member_limit_reached", f61Var, f61Var)) : "user_already_on_team".equals(readTag) ? MemberAddV2Result.userAlreadyOnTeam((String) f30.m5273("user_already_on_team", f61Var, f61Var)) : "user_on_another_team".equals(readTag) ? MemberAddV2Result.userOnAnotherTeam((String) f30.m5273("user_on_another_team", f61Var, f61Var)) : "user_already_paired".equals(readTag) ? MemberAddV2Result.userAlreadyPaired((String) f30.m5273("user_already_paired", f61Var, f61Var)) : "user_migration_failed".equals(readTag) ? MemberAddV2Result.userMigrationFailed((String) f30.m5273("user_migration_failed", f61Var, f61Var)) : "duplicate_external_member_id".equals(readTag) ? MemberAddV2Result.duplicateExternalMemberId((String) f30.m5273("duplicate_external_member_id", f61Var, f61Var)) : "duplicate_member_persistent_id".equals(readTag) ? MemberAddV2Result.duplicateMemberPersistentId((String) f30.m5273("duplicate_member_persistent_id", f61Var, f61Var)) : "persistent_id_disabled".equals(readTag) ? MemberAddV2Result.persistentIdDisabled((String) f30.m5273("persistent_id_disabled", f61Var, f61Var)) : "user_creation_failed".equals(readTag) ? MemberAddV2Result.userCreationFailed((String) f30.m5273("user_creation_failed", f61Var, f61Var)) : "success".equals(readTag) ? MemberAddV2Result.success(TeamMemberInfoV2.Serializer.INSTANCE.deserialize(f61Var, true)) : MemberAddV2Result.OTHER;
            if (z) {
                return teamLicenseLimit;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return teamLicenseLimit;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000c. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MemberAddV2Result memberAddV2Result, w51 w51Var) {
            StoneSerializer<String> string;
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[memberAddV2Result.tag().ordinal()]) {
                case 1:
                    w51Var.mo5816();
                    writeTag("team_license_limit", w51Var);
                    w51Var.mo5803("team_license_limit");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.teamLicenseLimitValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 2:
                    w51Var.mo5816();
                    writeTag("free_team_member_limit_reached", w51Var);
                    w51Var.mo5803("free_team_member_limit_reached");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.freeTeamMemberLimitReachedValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 3:
                    w51Var.mo5816();
                    writeTag("user_already_on_team", w51Var);
                    w51Var.mo5803("user_already_on_team");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.userAlreadyOnTeamValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 4:
                    w51Var.mo5816();
                    writeTag("user_on_another_team", w51Var);
                    w51Var.mo5803("user_on_another_team");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.userOnAnotherTeamValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 5:
                    w51Var.mo5816();
                    writeTag("user_already_paired", w51Var);
                    w51Var.mo5803("user_already_paired");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.userAlreadyPairedValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 6:
                    w51Var.mo5816();
                    writeTag("user_migration_failed", w51Var);
                    w51Var.mo5803("user_migration_failed");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.userMigrationFailedValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 7:
                    w51Var.mo5816();
                    writeTag("duplicate_external_member_id", w51Var);
                    w51Var.mo5803("duplicate_external_member_id");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.duplicateExternalMemberIdValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 8:
                    w51Var.mo5816();
                    writeTag("duplicate_member_persistent_id", w51Var);
                    w51Var.mo5803("duplicate_member_persistent_id");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.duplicateMemberPersistentIdValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 9:
                    w51Var.mo5816();
                    writeTag("persistent_id_disabled", w51Var);
                    w51Var.mo5803("persistent_id_disabled");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.persistentIdDisabledValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 10:
                    w51Var.mo5816();
                    writeTag("user_creation_failed", w51Var);
                    w51Var.mo5803("user_creation_failed");
                    string = StoneSerializers.string();
                    str = memberAddV2Result.userCreationFailedValue;
                    string.serialize((StoneSerializer<String>) str, w51Var);
                    w51Var.mo5798();
                    return;
                case 11:
                    w51Var.mo5816();
                    writeTag("success", w51Var);
                    TeamMemberInfoV2.Serializer.INSTANCE.serialize(memberAddV2Result.successValue, w51Var, true);
                    w51Var.mo5798();
                    return;
                default:
                    w51Var.mo5811("other");
                    return;
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum Tag {
        TEAM_LICENSE_LIMIT,
        FREE_TEAM_MEMBER_LIMIT_REACHED,
        USER_ALREADY_ON_TEAM,
        USER_ON_ANOTHER_TEAM,
        USER_ALREADY_PAIRED,
        USER_MIGRATION_FAILED,
        DUPLICATE_EXTERNAL_MEMBER_ID,
        DUPLICATE_MEMBER_PERSISTENT_ID,
        PERSISTENT_ID_DISABLED,
        USER_CREATION_FAILED,
        SUCCESS,
        OTHER
    }

    private MemberAddV2Result() {
    }

    public static MemberAddV2Result duplicateExternalMemberId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndDuplicateExternalMemberId(Tag.DUPLICATE_EXTERNAL_MEMBER_ID, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberAddV2Result duplicateMemberPersistentId(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndDuplicateMemberPersistentId(Tag.DUPLICATE_MEMBER_PERSISTENT_ID, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberAddV2Result freeTeamMemberLimitReached(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndFreeTeamMemberLimitReached(Tag.FREE_TEAM_MEMBER_LIMIT_REACHED, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberAddV2Result persistentIdDisabled(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndPersistentIdDisabled(Tag.PERSISTENT_ID_DISABLED, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberAddV2Result success(TeamMemberInfoV2 teamMemberInfoV2) {
        if (teamMemberInfoV2 != null) {
            return new MemberAddV2Result().withTagAndSuccess(Tag.SUCCESS, teamMemberInfoV2);
        }
        jk.m6316("Value is null");
        return null;
    }

    public static MemberAddV2Result teamLicenseLimit(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndTeamLicenseLimit(Tag.TEAM_LICENSE_LIMIT, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberAddV2Result userAlreadyOnTeam(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndUserAlreadyOnTeam(Tag.USER_ALREADY_ON_TEAM, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberAddV2Result userAlreadyPaired(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndUserAlreadyPaired(Tag.USER_ALREADY_PAIRED, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberAddV2Result userCreationFailed(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndUserCreationFailed(Tag.USER_CREATION_FAILED, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberAddV2Result userMigrationFailed(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndUserMigrationFailed(Tag.USER_MIGRATION_FAILED, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    public static MemberAddV2Result userOnAnotherTeam(String str) {
        String str2;
        if (str == null) {
            str2 = "Value is null";
        } else if (str.length() > 255) {
            str2 = "String is longer than 255";
        } else {
            if (Pattern.matches("^['#&A-Za-z0-9._%+-]+@[A-Za-z0-9-][A-Za-z0-9.-]*\\.[A-Za-z]{2,15}$", str)) {
                return new MemberAddV2Result().withTagAndUserOnAnotherTeam(Tag.USER_ON_ANOTHER_TEAM, str);
            }
            str2 = "String does not match pattern";
        }
        jk.m6316(str2);
        return null;
    }

    private MemberAddV2Result withTag(Tag tag) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndDuplicateExternalMemberId(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.duplicateExternalMemberIdValue = str;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndDuplicateMemberPersistentId(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.duplicateMemberPersistentIdValue = str;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndFreeTeamMemberLimitReached(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.freeTeamMemberLimitReachedValue = str;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndPersistentIdDisabled(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.persistentIdDisabledValue = str;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndSuccess(Tag tag, TeamMemberInfoV2 teamMemberInfoV2) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.successValue = teamMemberInfoV2;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndTeamLicenseLimit(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.teamLicenseLimitValue = str;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndUserAlreadyOnTeam(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.userAlreadyOnTeamValue = str;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndUserAlreadyPaired(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.userAlreadyPairedValue = str;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndUserCreationFailed(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.userCreationFailedValue = str;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndUserMigrationFailed(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.userMigrationFailedValue = str;
        return memberAddV2Result;
    }

    private MemberAddV2Result withTagAndUserOnAnotherTeam(Tag tag, String str) {
        MemberAddV2Result memberAddV2Result = new MemberAddV2Result();
        memberAddV2Result._tag = tag;
        memberAddV2Result.userOnAnotherTeamValue = str;
        return memberAddV2Result;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof MemberAddV2Result)) {
            MemberAddV2Result memberAddV2Result = (MemberAddV2Result) obj;
            Tag tag = this._tag;
            if (tag == memberAddV2Result._tag) {
                switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MemberAddV2Result$Tag[tag.ordinal()]) {
                    case 1:
                        String str = this.teamLicenseLimitValue;
                        String str2 = memberAddV2Result.teamLicenseLimitValue;
                        if (str == str2 || str.equals(str2)) {
                            return true;
                        }
                        break;
                    case 2:
                        String str3 = this.freeTeamMemberLimitReachedValue;
                        String str4 = memberAddV2Result.freeTeamMemberLimitReachedValue;
                        if (str3 == str4 || str3.equals(str4)) {
                            return true;
                        }
                        break;
                    case 3:
                        String str5 = this.userAlreadyOnTeamValue;
                        String str6 = memberAddV2Result.userAlreadyOnTeamValue;
                        if (str5 == str6 || str5.equals(str6)) {
                            return true;
                        }
                        break;
                    case 4:
                        String str7 = this.userOnAnotherTeamValue;
                        String str8 = memberAddV2Result.userOnAnotherTeamValue;
                        if (str7 == str8 || str7.equals(str8)) {
                            return true;
                        }
                        break;
                    case 5:
                        String str9 = this.userAlreadyPairedValue;
                        String str10 = memberAddV2Result.userAlreadyPairedValue;
                        if (str9 == str10 || str9.equals(str10)) {
                            return true;
                        }
                        break;
                    case 6:
                        String str11 = this.userMigrationFailedValue;
                        String str12 = memberAddV2Result.userMigrationFailedValue;
                        if (str11 == str12 || str11.equals(str12)) {
                            return true;
                        }
                        break;
                    case 7:
                        String str13 = this.duplicateExternalMemberIdValue;
                        String str14 = memberAddV2Result.duplicateExternalMemberIdValue;
                        if (str13 == str14 || str13.equals(str14)) {
                            return true;
                        }
                        break;
                    case 8:
                        String str15 = this.duplicateMemberPersistentIdValue;
                        String str16 = memberAddV2Result.duplicateMemberPersistentIdValue;
                        if (str15 == str16 || str15.equals(str16)) {
                            return true;
                        }
                        break;
                    case 9:
                        String str17 = this.persistentIdDisabledValue;
                        String str18 = memberAddV2Result.persistentIdDisabledValue;
                        if (str17 == str18 || str17.equals(str18)) {
                            return true;
                        }
                        break;
                    case 10:
                        String str19 = this.userCreationFailedValue;
                        String str20 = memberAddV2Result.userCreationFailedValue;
                        if (str19 == str20 || str19.equals(str20)) {
                            return true;
                        }
                        break;
                    case 11:
                        TeamMemberInfoV2 teamMemberInfoV2 = this.successValue;
                        TeamMemberInfoV2 teamMemberInfoV22 = memberAddV2Result.successValue;
                        if (teamMemberInfoV2 == teamMemberInfoV22 || teamMemberInfoV2.equals(teamMemberInfoV22)) {
                            return true;
                        }
                        break;
                    case 12:
                        return true;
                }
            }
        }
        return false;
    }

    public String getDuplicateExternalMemberIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.DUPLICATE_EXTERNAL_MEMBER_ID) {
            return this.duplicateExternalMemberIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.DUPLICATE_EXTERNAL_MEMBER_ID, but was Tag.");
        return null;
    }

    public String getDuplicateMemberPersistentIdValue() {
        Tag tag = this._tag;
        if (tag == Tag.DUPLICATE_MEMBER_PERSISTENT_ID) {
            return this.duplicateMemberPersistentIdValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.DUPLICATE_MEMBER_PERSISTENT_ID, but was Tag.");
        return null;
    }

    public String getFreeTeamMemberLimitReachedValue() {
        Tag tag = this._tag;
        if (tag == Tag.FREE_TEAM_MEMBER_LIMIT_REACHED) {
            return this.freeTeamMemberLimitReachedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.FREE_TEAM_MEMBER_LIMIT_REACHED, but was Tag.");
        return null;
    }

    public String getPersistentIdDisabledValue() {
        Tag tag = this._tag;
        if (tag == Tag.PERSISTENT_ID_DISABLED) {
            return this.persistentIdDisabledValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.PERSISTENT_ID_DISABLED, but was Tag.");
        return null;
    }

    public TeamMemberInfoV2 getSuccessValue() {
        Tag tag = this._tag;
        if (tag == Tag.SUCCESS) {
            return this.successValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.SUCCESS, but was Tag.");
        return null;
    }

    public String getTeamLicenseLimitValue() {
        Tag tag = this._tag;
        if (tag == Tag.TEAM_LICENSE_LIMIT) {
            return this.teamLicenseLimitValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.TEAM_LICENSE_LIMIT, but was Tag.");
        return null;
    }

    public String getUserAlreadyOnTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER_ALREADY_ON_TEAM) {
            return this.userAlreadyOnTeamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER_ALREADY_ON_TEAM, but was Tag.");
        return null;
    }

    public String getUserAlreadyPairedValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER_ALREADY_PAIRED) {
            return this.userAlreadyPairedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER_ALREADY_PAIRED, but was Tag.");
        return null;
    }

    public String getUserCreationFailedValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER_CREATION_FAILED) {
            return this.userCreationFailedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER_CREATION_FAILED, but was Tag.");
        return null;
    }

    public String getUserMigrationFailedValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER_MIGRATION_FAILED) {
            return this.userMigrationFailedValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER_MIGRATION_FAILED, but was Tag.");
        return null;
    }

    public String getUserOnAnotherTeamValue() {
        Tag tag = this._tag;
        if (tag == Tag.USER_ON_ANOTHER_TEAM) {
            return this.userOnAnotherTeamValue;
        }
        jw0.m6357(tag.name(), "Invalid tag: required Tag.USER_ON_ANOTHER_TEAM, but was Tag.");
        return null;
    }

    public int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this._tag, this.teamLicenseLimitValue, this.freeTeamMemberLimitReachedValue, this.userAlreadyOnTeamValue, this.userOnAnotherTeamValue, this.userAlreadyPairedValue, this.userMigrationFailedValue, this.duplicateExternalMemberIdValue, this.duplicateMemberPersistentIdValue, this.persistentIdDisabledValue, this.userCreationFailedValue, this.successValue});
    }

    public boolean isDuplicateExternalMemberId() {
        return this._tag == Tag.DUPLICATE_EXTERNAL_MEMBER_ID;
    }

    public boolean isDuplicateMemberPersistentId() {
        return this._tag == Tag.DUPLICATE_MEMBER_PERSISTENT_ID;
    }

    public boolean isFreeTeamMemberLimitReached() {
        return this._tag == Tag.FREE_TEAM_MEMBER_LIMIT_REACHED;
    }

    public boolean isOther() {
        return this._tag == Tag.OTHER;
    }

    public boolean isPersistentIdDisabled() {
        return this._tag == Tag.PERSISTENT_ID_DISABLED;
    }

    public boolean isSuccess() {
        return this._tag == Tag.SUCCESS;
    }

    public boolean isTeamLicenseLimit() {
        return this._tag == Tag.TEAM_LICENSE_LIMIT;
    }

    public boolean isUserAlreadyOnTeam() {
        return this._tag == Tag.USER_ALREADY_ON_TEAM;
    }

    public boolean isUserAlreadyPaired() {
        return this._tag == Tag.USER_ALREADY_PAIRED;
    }

    public boolean isUserCreationFailed() {
        return this._tag == Tag.USER_CREATION_FAILED;
    }

    public boolean isUserMigrationFailed() {
        return this._tag == Tag.USER_MIGRATION_FAILED;
    }

    public boolean isUserOnAnotherTeam() {
        return this._tag == Tag.USER_ON_ANOTHER_TEAM;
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
