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
public enum TwoStepVerificationPolicy {
    REQUIRE_TFA_ENABLE,
    REQUIRE_TFA_DISABLE,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teampolicies.TwoStepVerificationPolicy$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teampolicies$TwoStepVerificationPolicy;

        static {
            int[] iArr = new int[TwoStepVerificationPolicy.values().length];
            $SwitchMap$com$dropbox$core$v2$teampolicies$TwoStepVerificationPolicy = iArr;
            try {
                iArr[TwoStepVerificationPolicy.REQUIRE_TFA_ENABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teampolicies$TwoStepVerificationPolicy[TwoStepVerificationPolicy.REQUIRE_TFA_DISABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<TwoStepVerificationPolicy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TwoStepVerificationPolicy deserialize(f61 f61Var) {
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
            TwoStepVerificationPolicy twoStepVerificationPolicy = "require_tfa_enable".equals(readTag) ? TwoStepVerificationPolicy.REQUIRE_TFA_ENABLE : "require_tfa_disable".equals(readTag) ? TwoStepVerificationPolicy.REQUIRE_TFA_DISABLE : TwoStepVerificationPolicy.OTHER;
            if (z) {
                return twoStepVerificationPolicy;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return twoStepVerificationPolicy;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TwoStepVerificationPolicy twoStepVerificationPolicy, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teampolicies$TwoStepVerificationPolicy[twoStepVerificationPolicy.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "require_tfa_disable" : "require_tfa_enable");
        }
    }
}
