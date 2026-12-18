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
public enum LegalHoldsGetPolicyError {
    UNKNOWN_LEGAL_HOLD_ERROR,
    INSUFFICIENT_PERMISSIONS,
    OTHER,
    LEGAL_HOLD_POLICY_NOT_FOUND;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.LegalHoldsGetPolicyError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$LegalHoldsGetPolicyError;

        static {
            int[] iArr = new int[LegalHoldsGetPolicyError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$LegalHoldsGetPolicyError = iArr;
            try {
                iArr[LegalHoldsGetPolicyError.UNKNOWN_LEGAL_HOLD_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsGetPolicyError[LegalHoldsGetPolicyError.INSUFFICIENT_PERMISSIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsGetPolicyError[LegalHoldsGetPolicyError.OTHER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldsGetPolicyError[LegalHoldsGetPolicyError.LEGAL_HOLD_POLICY_NOT_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LegalHoldsGetPolicyError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LegalHoldsGetPolicyError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            LegalHoldsGetPolicyError legalHoldsGetPolicyError;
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
                    legalHoldsGetPolicyError = LegalHoldsGetPolicyError.UNKNOWN_LEGAL_HOLD_ERROR;
                } else if ("insufficient_permissions".equals(readTag)) {
                    legalHoldsGetPolicyError = LegalHoldsGetPolicyError.INSUFFICIENT_PERMISSIONS;
                } else if ("other".equals(readTag)) {
                    legalHoldsGetPolicyError = LegalHoldsGetPolicyError.OTHER;
                } else if ("legal_hold_policy_not_found".equals(readTag)) {
                    legalHoldsGetPolicyError = LegalHoldsGetPolicyError.LEGAL_HOLD_POLICY_NOT_FOUND;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return legalHoldsGetPolicyError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return legalHoldsGetPolicyError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LegalHoldsGetPolicyError legalHoldsGetPolicyError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$LegalHoldsGetPolicyError[legalHoldsGetPolicyError.ordinal()];
            if (i2 == 1) {
                str = "unknown_legal_hold_error";
            } else if (i2 == 2) {
                str = "insufficient_permissions";
            } else if (i2 == 3) {
                str = "other";
            } else {
                if (i2 != 4) {
                    vk0.m9707(legalHoldsGetPolicyError, "Unrecognized tag: ");
                    return;
                }
                str = "legal_hold_policy_not_found";
            }
            w51Var.mo5811(str);
        }
    }
}
