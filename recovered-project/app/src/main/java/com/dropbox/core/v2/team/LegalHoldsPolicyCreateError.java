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
public enum LegalHoldsPolicyCreateError {
    UNKNOWN_LEGAL_HOLD_ERROR,
    INSUFFICIENT_PERMISSIONS,
    OTHER,
    START_DATE_IS_LATER_THAN_END_DATE,
    EMPTY_MEMBERS_LIST,
    INVALID_MEMBERS,
    NUMBER_OF_USERS_ON_HOLD_IS_GREATER_THAN_HOLD_LIMITATION,
    TRANSIENT_ERROR,
    NAME_MUST_BE_UNIQUE,
    TEAM_EXCEEDED_LEGAL_HOLD_QUOTA,
    INVALID_DATE;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.LegalHoldsPolicyCreateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError;

        static {
            int[] iArr = new int[LegalHoldsPolicyCreateError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError = iArr;
            try {
                iArr[LegalHoldsPolicyCreateError.UNKNOWN_LEGAL_HOLD_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.INSUFFICIENT_PERMISSIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.START_DATE_IS_LATER_THAN_END_DATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.EMPTY_MEMBERS_LIST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.INVALID_MEMBERS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.NUMBER_OF_USERS_ON_HOLD_IS_GREATER_THAN_HOLD_LIMITATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.TRANSIENT_ERROR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.NAME_MUST_BE_UNIQUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.TEAM_EXCEEDED_LEGAL_HOLD_QUOTA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[LegalHoldsPolicyCreateError.INVALID_DATE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LegalHoldsPolicyCreateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LegalHoldsPolicyCreateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            LegalHoldsPolicyCreateError legalHoldsPolicyCreateError;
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
                if ("unknown_legal_hold_error".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.UNKNOWN_LEGAL_HOLD_ERROR;
                } else if ("insufficient_permissions".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.INSUFFICIENT_PERMISSIONS;
                } else if ("other".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.OTHER;
                } else if ("start_date_is_later_than_end_date".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.START_DATE_IS_LATER_THAN_END_DATE;
                } else if ("empty_members_list".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.EMPTY_MEMBERS_LIST;
                } else if ("invalid_members".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.INVALID_MEMBERS;
                } else if ("number_of_users_on_hold_is_greater_than_hold_limitation".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.NUMBER_OF_USERS_ON_HOLD_IS_GREATER_THAN_HOLD_LIMITATION;
                } else if ("transient_error".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.TRANSIENT_ERROR;
                } else if ("name_must_be_unique".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.NAME_MUST_BE_UNIQUE;
                } else if ("team_exceeded_legal_hold_quota".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.TEAM_EXCEEDED_LEGAL_HOLD_QUOTA;
                } else if ("invalid_date".equals(readTag)) {
                    legalHoldsPolicyCreateError = LegalHoldsPolicyCreateError.INVALID_DATE;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return legalHoldsPolicyCreateError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return legalHoldsPolicyCreateError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LegalHoldsPolicyCreateError legalHoldsPolicyCreateError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyCreateError[legalHoldsPolicyCreateError.ordinal()]) {
                case 1:
                    str = "unknown_legal_hold_error";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "insufficient_permissions";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "start_date_is_later_than_end_date";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "empty_members_list";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "invalid_members";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "number_of_users_on_hold_is_greater_than_hold_limitation";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "transient_error";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "name_must_be_unique";
                    w51Var.mo5811(str);
                    return;
                case 10:
                    str = "team_exceeded_legal_hold_quota";
                    w51Var.mo5811(str);
                    return;
                case 11:
                    str = "invalid_date";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(legalHoldsPolicyCreateError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
