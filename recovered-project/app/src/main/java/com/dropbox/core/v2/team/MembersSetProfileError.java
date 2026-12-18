package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum MembersSetProfileError {
    USER_NOT_FOUND,
    USER_NOT_IN_TEAM,
    EXTERNAL_ID_AND_NEW_EXTERNAL_ID_UNSAFE,
    NO_NEW_DATA_SPECIFIED,
    EMAIL_RESERVED_FOR_OTHER_USER,
    EXTERNAL_ID_USED_BY_OTHER_USER,
    SET_PROFILE_DISALLOWED,
    PARAM_CANNOT_BE_EMPTY,
    PERSISTENT_ID_DISABLED,
    PERSISTENT_ID_USED_BY_OTHER_USER,
    DIRECTORY_RESTRICTED_OFF,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersSetProfileError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError;

        static {
            int[] iArr = new int[MembersSetProfileError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError = iArr;
            try {
                iArr[MembersSetProfileError.USER_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.USER_NOT_IN_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.EXTERNAL_ID_AND_NEW_EXTERNAL_ID_UNSAFE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.NO_NEW_DATA_SPECIFIED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.EMAIL_RESERVED_FOR_OTHER_USER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.EXTERNAL_ID_USED_BY_OTHER_USER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.SET_PROFILE_DISALLOWED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.PARAM_CANNOT_BE_EMPTY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.PERSISTENT_ID_DISABLED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.PERSISTENT_ID_USED_BY_OTHER_USER.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[MembersSetProfileError.DIRECTORY_RESTRICTED_OFF.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersSetProfileError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersSetProfileError deserialize(f61 f61Var) {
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
            MembersSetProfileError membersSetProfileError = "user_not_found".equals(readTag) ? MembersSetProfileError.USER_NOT_FOUND : "user_not_in_team".equals(readTag) ? MembersSetProfileError.USER_NOT_IN_TEAM : "external_id_and_new_external_id_unsafe".equals(readTag) ? MembersSetProfileError.EXTERNAL_ID_AND_NEW_EXTERNAL_ID_UNSAFE : "no_new_data_specified".equals(readTag) ? MembersSetProfileError.NO_NEW_DATA_SPECIFIED : "email_reserved_for_other_user".equals(readTag) ? MembersSetProfileError.EMAIL_RESERVED_FOR_OTHER_USER : "external_id_used_by_other_user".equals(readTag) ? MembersSetProfileError.EXTERNAL_ID_USED_BY_OTHER_USER : "set_profile_disallowed".equals(readTag) ? MembersSetProfileError.SET_PROFILE_DISALLOWED : "param_cannot_be_empty".equals(readTag) ? MembersSetProfileError.PARAM_CANNOT_BE_EMPTY : "persistent_id_disabled".equals(readTag) ? MembersSetProfileError.PERSISTENT_ID_DISABLED : "persistent_id_used_by_other_user".equals(readTag) ? MembersSetProfileError.PERSISTENT_ID_USED_BY_OTHER_USER : "directory_restricted_off".equals(readTag) ? MembersSetProfileError.DIRECTORY_RESTRICTED_OFF : MembersSetProfileError.OTHER;
            if (z) {
                return membersSetProfileError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return membersSetProfileError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersSetProfileError membersSetProfileError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersSetProfileError[membersSetProfileError.ordinal()]) {
                case 1:
                    str = "user_not_found";
                    break;
                case 2:
                    str = "user_not_in_team";
                    break;
                case 3:
                    str = "external_id_and_new_external_id_unsafe";
                    break;
                case 4:
                    str = "no_new_data_specified";
                    break;
                case 5:
                    str = "email_reserved_for_other_user";
                    break;
                case 6:
                    str = "external_id_used_by_other_user";
                    break;
                case 7:
                    str = "set_profile_disallowed";
                    break;
                case 8:
                    str = "param_cannot_be_empty";
                    break;
                case 9:
                    str = "persistent_id_disabled";
                    break;
                case 10:
                    str = "persistent_id_used_by_other_user";
                    break;
                case 11:
                    str = "directory_restricted_off";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
