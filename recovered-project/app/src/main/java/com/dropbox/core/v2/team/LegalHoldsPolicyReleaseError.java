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
public enum LegalHoldsPolicyReleaseError {
    UNKNOWN_LEGAL_HOLD_ERROR,
    INSUFFICIENT_PERMISSIONS,
    OTHER,
    LEGAL_HOLD_PERFORMING_ANOTHER_OPERATION,
    LEGAL_HOLD_ALREADY_RELEASING,
    LEGAL_HOLD_POLICY_NOT_FOUND;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.LegalHoldsPolicyReleaseError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyReleaseError;

        static {
            int[] iArr = new int[LegalHoldsPolicyReleaseError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyReleaseError = iArr;
            try {
                iArr[LegalHoldsPolicyReleaseError.UNKNOWN_LEGAL_HOLD_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyReleaseError[LegalHoldsPolicyReleaseError.INSUFFICIENT_PERMISSIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyReleaseError[LegalHoldsPolicyReleaseError.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyReleaseError[LegalHoldsPolicyReleaseError.LEGAL_HOLD_PERFORMING_ANOTHER_OPERATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyReleaseError[LegalHoldsPolicyReleaseError.LEGAL_HOLD_ALREADY_RELEASING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyReleaseError[LegalHoldsPolicyReleaseError.LEGAL_HOLD_POLICY_NOT_FOUND.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LegalHoldsPolicyReleaseError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LegalHoldsPolicyReleaseError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            LegalHoldsPolicyReleaseError legalHoldsPolicyReleaseError;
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
                    legalHoldsPolicyReleaseError = LegalHoldsPolicyReleaseError.UNKNOWN_LEGAL_HOLD_ERROR;
                } else if ("insufficient_permissions".equals(readTag)) {
                    legalHoldsPolicyReleaseError = LegalHoldsPolicyReleaseError.INSUFFICIENT_PERMISSIONS;
                } else if ("other".equals(readTag)) {
                    legalHoldsPolicyReleaseError = LegalHoldsPolicyReleaseError.OTHER;
                } else if ("legal_hold_performing_another_operation".equals(readTag)) {
                    legalHoldsPolicyReleaseError = LegalHoldsPolicyReleaseError.LEGAL_HOLD_PERFORMING_ANOTHER_OPERATION;
                } else if ("legal_hold_already_releasing".equals(readTag)) {
                    legalHoldsPolicyReleaseError = LegalHoldsPolicyReleaseError.LEGAL_HOLD_ALREADY_RELEASING;
                } else if ("legal_hold_policy_not_found".equals(readTag)) {
                    legalHoldsPolicyReleaseError = LegalHoldsPolicyReleaseError.LEGAL_HOLD_POLICY_NOT_FOUND;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return legalHoldsPolicyReleaseError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return legalHoldsPolicyReleaseError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LegalHoldsPolicyReleaseError legalHoldsPolicyReleaseError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$LegalHoldsPolicyReleaseError[legalHoldsPolicyReleaseError.ordinal()]) {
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
                    str = "legal_hold_performing_another_operation";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "legal_hold_already_releasing";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "legal_hold_policy_not_found";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(legalHoldsPolicyReleaseError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
