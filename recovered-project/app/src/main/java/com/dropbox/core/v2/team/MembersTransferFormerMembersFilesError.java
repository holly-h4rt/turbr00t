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
public enum MembersTransferFormerMembersFilesError {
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
    USER_DATA_IS_BEING_TRANSFERRED,
    USER_NOT_REMOVED,
    USER_DATA_CANNOT_BE_TRANSFERRED,
    USER_DATA_ALREADY_TRANSFERRED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.MembersTransferFormerMembersFilesError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError;

        static {
            int[] iArr = new int[MembersTransferFormerMembersFilesError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError = iArr;
            try {
                iArr[MembersTransferFormerMembersFilesError.USER_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.USER_NOT_IN_TEAM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.REMOVED_AND_TRANSFER_DEST_SHOULD_DIFFER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.REMOVED_AND_TRANSFER_ADMIN_SHOULD_DIFFER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.TRANSFER_DEST_USER_NOT_FOUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.TRANSFER_DEST_USER_NOT_IN_TEAM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.TRANSFER_ADMIN_USER_NOT_IN_TEAM.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.TRANSFER_ADMIN_USER_NOT_FOUND.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.UNSPECIFIED_TRANSFER_ADMIN_ID.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.TRANSFER_ADMIN_IS_NOT_ADMIN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.RECIPIENT_NOT_VERIFIED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.USER_DATA_IS_BEING_TRANSFERRED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.USER_NOT_REMOVED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.USER_DATA_CANNOT_BE_TRANSFERRED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[MembersTransferFormerMembersFilesError.USER_DATA_ALREADY_TRANSFERRED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<MembersTransferFormerMembersFilesError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public MembersTransferFormerMembersFilesError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            MembersTransferFormerMembersFilesError membersTransferFormerMembersFilesError;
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
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.USER_NOT_FOUND;
                } else if ("user_not_in_team".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.USER_NOT_IN_TEAM;
                } else if ("other".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.OTHER;
                } else if ("removed_and_transfer_dest_should_differ".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.REMOVED_AND_TRANSFER_DEST_SHOULD_DIFFER;
                } else if ("removed_and_transfer_admin_should_differ".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.REMOVED_AND_TRANSFER_ADMIN_SHOULD_DIFFER;
                } else if ("transfer_dest_user_not_found".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.TRANSFER_DEST_USER_NOT_FOUND;
                } else if ("transfer_dest_user_not_in_team".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.TRANSFER_DEST_USER_NOT_IN_TEAM;
                } else if ("transfer_admin_user_not_in_team".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.TRANSFER_ADMIN_USER_NOT_IN_TEAM;
                } else if ("transfer_admin_user_not_found".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.TRANSFER_ADMIN_USER_NOT_FOUND;
                } else if ("unspecified_transfer_admin_id".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.UNSPECIFIED_TRANSFER_ADMIN_ID;
                } else if ("transfer_admin_is_not_admin".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.TRANSFER_ADMIN_IS_NOT_ADMIN;
                } else if ("recipient_not_verified".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.RECIPIENT_NOT_VERIFIED;
                } else if ("user_data_is_being_transferred".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.USER_DATA_IS_BEING_TRANSFERRED;
                } else if ("user_not_removed".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.USER_NOT_REMOVED;
                } else if ("user_data_cannot_be_transferred".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.USER_DATA_CANNOT_BE_TRANSFERRED;
                } else if ("user_data_already_transferred".equals(readTag)) {
                    membersTransferFormerMembersFilesError = MembersTransferFormerMembersFilesError.USER_DATA_ALREADY_TRANSFERRED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return membersTransferFormerMembersFilesError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return membersTransferFormerMembersFilesError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(MembersTransferFormerMembersFilesError membersTransferFormerMembersFilesError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$MembersTransferFormerMembersFilesError[membersTransferFormerMembersFilesError.ordinal()]) {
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
                    str = "user_data_is_being_transferred";
                    w51Var.mo5811(str);
                    return;
                case 14:
                    str = "user_not_removed";
                    w51Var.mo5811(str);
                    return;
                case 15:
                    str = "user_data_cannot_be_transferred";
                    w51Var.mo5811(str);
                    return;
                case 16:
                    str = "user_data_already_transferred";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(membersTransferFormerMembersFilesError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
