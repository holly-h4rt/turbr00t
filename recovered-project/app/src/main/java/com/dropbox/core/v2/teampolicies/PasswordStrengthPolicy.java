package com.dropbox.core.v2.teampolicies;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public enum PasswordStrengthPolicy {
    MINIMAL_REQUIREMENTS,
    MODERATE_PASSWORD,
    STRONG_PASSWORD,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teampolicies.PasswordStrengthPolicy$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teampolicies$PasswordStrengthPolicy;

        static {
            int[] iArr = new int[PasswordStrengthPolicy.values().length];
            $SwitchMap$com$dropbox$core$v2$teampolicies$PasswordStrengthPolicy = iArr;
            try {
                iArr[PasswordStrengthPolicy.MINIMAL_REQUIREMENTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teampolicies$PasswordStrengthPolicy[PasswordStrengthPolicy.MODERATE_PASSWORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teampolicies$PasswordStrengthPolicy[PasswordStrengthPolicy.STRONG_PASSWORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<PasswordStrengthPolicy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PasswordStrengthPolicy deserialize(f61 f61Var) {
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
            PasswordStrengthPolicy passwordStrengthPolicy = "minimal_requirements".equals(readTag) ? PasswordStrengthPolicy.MINIMAL_REQUIREMENTS : "moderate_password".equals(readTag) ? PasswordStrengthPolicy.MODERATE_PASSWORD : "strong_password".equals(readTag) ? PasswordStrengthPolicy.STRONG_PASSWORD : PasswordStrengthPolicy.OTHER;
            if (z) {
                return passwordStrengthPolicy;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return passwordStrengthPolicy;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PasswordStrengthPolicy passwordStrengthPolicy, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teampolicies$PasswordStrengthPolicy[passwordStrengthPolicy.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? "other" : "strong_password" : "moderate_password" : "minimal_requirements");
        }
    }
}
