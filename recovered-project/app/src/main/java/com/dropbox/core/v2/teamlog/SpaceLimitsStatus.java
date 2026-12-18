package com.dropbox.core.v2.teamlog;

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
public enum SpaceLimitsStatus {
    NEAR_QUOTA,
    OVER_QUOTA,
    WITHIN_QUOTA,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.SpaceLimitsStatus$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$SpaceLimitsStatus;

        static {
            int[] iArr = new int[SpaceLimitsStatus.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$SpaceLimitsStatus = iArr;
            try {
                iArr[SpaceLimitsStatus.NEAR_QUOTA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$SpaceLimitsStatus[SpaceLimitsStatus.OVER_QUOTA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$SpaceLimitsStatus[SpaceLimitsStatus.WITHIN_QUOTA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<SpaceLimitsStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SpaceLimitsStatus deserialize(f61 f61Var) {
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
            SpaceLimitsStatus spaceLimitsStatus = "near_quota".equals(readTag) ? SpaceLimitsStatus.NEAR_QUOTA : "over_quota".equals(readTag) ? SpaceLimitsStatus.OVER_QUOTA : "within_quota".equals(readTag) ? SpaceLimitsStatus.WITHIN_QUOTA : SpaceLimitsStatus.OTHER;
            if (z) {
                return spaceLimitsStatus;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return spaceLimitsStatus;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SpaceLimitsStatus spaceLimitsStatus, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$SpaceLimitsStatus[spaceLimitsStatus.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? "other" : "within_quota" : "over_quota" : "near_quota");
        }
    }
}
