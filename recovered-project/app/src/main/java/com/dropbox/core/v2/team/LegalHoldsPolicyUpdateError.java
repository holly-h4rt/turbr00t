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
public enum LegalHoldsPolicyUpdateError {
    UNKNOWN_LEGAL_HOLD_ERROR,
    INSUFFICIENT_PERMISSIONS,
    OTHER,
    TRANSIENT_ERROR,
    INACTIVE_LEGAL_HOLD,
    LEGAL_HOLD_PERFORMING_ANOTHER_OPERATION,
    INVALID_MEMBERS,
    NUMBER_OF_USERS_ON_HOLD_IS_GREATER_THAN_HOLD_LIMITATION,
    EMPTY_MEMBERS_LIST,
    NAME_MUST_BE_UNIQUE,
    LEGAL_HOLD_POLICY_NOT_FOUND;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.LegalHoldsPolicyUpdateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError;

        static {
            int[] iArr = new int[LegalHoldsPolicyUpdateError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError = iArr;
            try {
                iArr[LegalHoldsPolicyUpdateError.UNKNOWN_LEGAL_HOLD_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.INSUFFICIENT_PERMISSIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.TRANSIENT_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.INACTIVE_LEGAL_HOLD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.LEGAL_HOLD_PERFORMING_ANOTHER_OPERATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.INVALID_MEMBERS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.NUMBER_OF_USERS_ON_HOLD_IS_GREATER_THAN_HOLD_LIMITATION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.EMPTY_MEMBERS_LIST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.NAME_MUST_BE_UNIQUE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[LegalHoldsPolicyUpdateError.LEGAL_HOLD_POLICY_NOT_FOUND.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LegalHoldsPolicyUpdateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LegalHoldsPolicyUpdateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            LegalHoldsPolicyUpdateError legalHoldsPolicyUpdateError;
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
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.UNKNOWN_LEGAL_HOLD_ERROR;
                } else if ("insufficient_permissions".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.INSUFFICIENT_PERMISSIONS;
                } else if ("other".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.OTHER;
                } else if ("transient_error".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.TRANSIENT_ERROR;
                } else if ("inactive_legal_hold".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.INACTIVE_LEGAL_HOLD;
                } else if ("legal_hold_performing_another_operation".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.LEGAL_HOLD_PERFORMING_ANOTHER_OPERATION;
                } else if ("invalid_members".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.INVALID_MEMBERS;
                } else if ("number_of_users_on_hold_is_greater_than_hold_limitation".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.NUMBER_OF_USERS_ON_HOLD_IS_GREATER_THAN_HOLD_LIMITATION;
                } else if ("empty_members_list".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.EMPTY_MEMBERS_LIST;
                } else if ("name_must_be_unique".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.NAME_MUST_BE_UNIQUE;
                } else if ("legal_hold_policy_not_found".equals(readTag)) {
                    legalHoldsPolicyUpdateError = LegalHoldsPolicyUpdateError.LEGAL_HOLD_POLICY_NOT_FOUND;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return legalHoldsPolicyUpdateError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return legalHoldsPolicyUpdateError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LegalHoldsPolicyUpdateError legalHoldsPolicyUpdateError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyUpdateError[legalHoldsPolicyUpdateError.ordinal()]) {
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
                    str = "transient_error";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "inactive_legal_hold";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "legal_hold_performing_another_operation";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "invalid_members";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "number_of_users_on_hold_is_greater_than_hold_limitation";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "empty_members_list";
                    w51Var.mo5811(str);
                    return;
                case 10:
                    str = "name_must_be_unique";
                    w51Var.mo5811(str);
                    return;
                case 11:
                    str = "legal_hold_policy_not_found";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(legalHoldsPolicyUpdateError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
