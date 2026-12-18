package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.vk0;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum MembersRemoveError {
    USER_NOT_FOUND,
    USER_NOT_IN_TEAM,
    OTHER,
    REMOVED_AND_TRANSFER_DEST_SHOULD_DIFFER,
    REMOVED_AND_TRANSFER_ADMIN_SHOULD_DIFFER,
    TRANSFER_DEST_USER_NOT_FOUND,
    TRANSFER_DEST_USER_NOT_IN_TEAM,
    TRANSFER_ADMIN_USER_NOT_IN_TEAM,
    TRANSFER_ADMIN_USER_NOT_FOUND,
    UNSPECIFIED_TRANSFER_ADMIN_ID,
    TRANSFER_ADMIN_IS_NOT_ADMIN,
    RECIPIENT_NOT_VERIFIED,
    REMOVE_LAST_ADMIN,
    CANNOT_KEEP_ACCOUNT_AND_TRANSFER,
    CANNOT_KEEP_ACCOUNT_AND_DELETE_DATA,
    EMAIL_ADDRESS_TOO_LONG_TO_BE_DISABLED,
    CANNOT_KEEP_INVITED_USER_ACCOUNT,
    CANNOT_RETAIN_SHARES_WHEN_DATA_WIPED,
    CANNOT_RETAIN_SHARES_WHEN_NO_ACCOUNT_KEPT,
    CANNOT_RETAIN_SHARES_WHEN_TEAM_EXTERNAL_SHARING_OFF,
    CANNOT_KEEP_ACCOUNT,
    CANNOT_KEEP_ACCOUNT_UNDER_LEGAL_HOLD,
    CANNOT_KEEP_ACCOUNT_REQUIRED_TO_SIGN_TOS;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersRemoveError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError;

        static {
            int[] iArr = new int[MembersRemoveError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError = iArr;
            try {
                iArr[MembersRemoveError.USER_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.USER_NOT_IN_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.REMOVED_AND_TRANSFER_DEST_SHOULD_DIFFER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.REMOVED_AND_TRANSFER_ADMIN_SHOULD_DIFFER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.TRANSFER_DEST_USER_NOT_FOUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.TRANSFER_DEST_USER_NOT_IN_TEAM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.TRANSFER_ADMIN_USER_NOT_IN_TEAM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.TRANSFER_ADMIN_USER_NOT_FOUND.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.UNSPECIFIED_TRANSFER_ADMIN_ID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.TRANSFER_ADMIN_IS_NOT_ADMIN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.RECIPIENT_NOT_VERIFIED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.REMOVE_LAST_ADMIN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.CANNOT_KEEP_ACCOUNT_AND_TRANSFER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.CANNOT_KEEP_ACCOUNT_AND_DELETE_DATA.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.EMAIL_ADDRESS_TOO_LONG_TO_BE_DISABLED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.CANNOT_KEEP_INVITED_USER_ACCOUNT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.CANNOT_RETAIN_SHARES_WHEN_DATA_WIPED.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.CANNOT_RETAIN_SHARES_WHEN_NO_ACCOUNT_KEPT.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.CANNOT_RETAIN_SHARES_WHEN_TEAM_EXTERNAL_SHARING_OFF.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.CANNOT_KEEP_ACCOUNT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.CANNOT_KEEP_ACCOUNT_UNDER_LEGAL_HOLD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[MembersRemoveError.CANNOT_KEEP_ACCOUNT_REQUIRED_TO_SIGN_TOS.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersRemoveError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersRemoveError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            MembersRemoveError membersRemoveError;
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
                if ("user_not_found".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.USER_NOT_FOUND;
                } else if ("user_not_in_team".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.USER_NOT_IN_TEAM;
                } else if ("other".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.OTHER;
                } else if ("removed_and_transfer_dest_should_differ".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.REMOVED_AND_TRANSFER_DEST_SHOULD_DIFFER;
                } else if ("removed_and_transfer_admin_should_differ".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.REMOVED_AND_TRANSFER_ADMIN_SHOULD_DIFFER;
                } else if ("transfer_dest_user_not_found".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.TRANSFER_DEST_USER_NOT_FOUND;
                } else if ("transfer_dest_user_not_in_team".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.TRANSFER_DEST_USER_NOT_IN_TEAM;
                } else if ("transfer_admin_user_not_in_team".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.TRANSFER_ADMIN_USER_NOT_IN_TEAM;
                } else if ("transfer_admin_user_not_found".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.TRANSFER_ADMIN_USER_NOT_FOUND;
                } else if ("unspecified_transfer_admin_id".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.UNSPECIFIED_TRANSFER_ADMIN_ID;
                } else if ("transfer_admin_is_not_admin".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.TRANSFER_ADMIN_IS_NOT_ADMIN;
                } else if ("recipient_not_verified".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.RECIPIENT_NOT_VERIFIED;
                } else if ("remove_last_admin".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.REMOVE_LAST_ADMIN;
                } else if ("cannot_keep_account_and_transfer".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.CANNOT_KEEP_ACCOUNT_AND_TRANSFER;
                } else if ("cannot_keep_account_and_delete_data".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.CANNOT_KEEP_ACCOUNT_AND_DELETE_DATA;
                } else if ("email_address_too_long_to_be_disabled".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.EMAIL_ADDRESS_TOO_LONG_TO_BE_DISABLED;
                } else if ("cannot_keep_invited_user_account".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.CANNOT_KEEP_INVITED_USER_ACCOUNT;
                } else if ("cannot_retain_shares_when_data_wiped".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.CANNOT_RETAIN_SHARES_WHEN_DATA_WIPED;
                } else if ("cannot_retain_shares_when_no_account_kept".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.CANNOT_RETAIN_SHARES_WHEN_NO_ACCOUNT_KEPT;
                } else if ("cannot_retain_shares_when_team_external_sharing_off".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.CANNOT_RETAIN_SHARES_WHEN_TEAM_EXTERNAL_SHARING_OFF;
                } else if ("cannot_keep_account".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.CANNOT_KEEP_ACCOUNT;
                } else if ("cannot_keep_account_under_legal_hold".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.CANNOT_KEEP_ACCOUNT_UNDER_LEGAL_HOLD;
                } else if ("cannot_keep_account_required_to_sign_tos".equals(readTag)) {
                    membersRemoveError = MembersRemoveError.CANNOT_KEEP_ACCOUNT_REQUIRED_TO_SIGN_TOS;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return membersRemoveError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return membersRemoveError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersRemoveError membersRemoveError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersRemoveError[membersRemoveError.ordinal()]) {
                case 1:
                    str = "user_not_found";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "user_not_in_team";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "removed_and_transfer_dest_should_differ";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "removed_and_transfer_admin_should_differ";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "transfer_dest_user_not_found";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "transfer_dest_user_not_in_team";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "transfer_admin_user_not_in_team";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "transfer_admin_user_not_found";
                    w51Var.mo5811(str);
                    return;
                case 10:
                    str = "unspecified_transfer_admin_id";
                    w51Var.mo5811(str);
                    return;
                case 11:
                    str = "transfer_admin_is_not_admin";
                    w51Var.mo5811(str);
                    return;
                case 12:
                    str = "recipient_not_verified";
                    w51Var.mo5811(str);
                    return;
                case 13:
                    str = "remove_last_admin";
                    w51Var.mo5811(str);
                    return;
                case 14:
                    str = "cannot_keep_account_and_transfer";
                    w51Var.mo5811(str);
                    return;
                case 15:
                    str = "cannot_keep_account_and_delete_data";
                    w51Var.mo5811(str);
                    return;
                case 16:
                    str = "email_address_too_long_to_be_disabled";
                    w51Var.mo5811(str);
                    return;
                case 17:
                    str = "cannot_keep_invited_user_account";
                    w51Var.mo5811(str);
                    return;
                case 18:
                    str = "cannot_retain_shares_when_data_wiped";
                    w51Var.mo5811(str);
                    return;
                case 19:
                    str = "cannot_retain_shares_when_no_account_kept";
                    w51Var.mo5811(str);
                    return;
                case 20:
                    str = "cannot_retain_shares_when_team_external_sharing_off";
                    w51Var.mo5811(str);
                    return;
                case 21:
                    str = "cannot_keep_account";
                    w51Var.mo5811(str);
                    return;
                case 22:
                    str = "cannot_keep_account_under_legal_hold";
                    w51Var.mo5811(str);
                    return;
                case 23:
                    str = "cannot_keep_account_required_to_sign_tos";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(membersRemoveError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
