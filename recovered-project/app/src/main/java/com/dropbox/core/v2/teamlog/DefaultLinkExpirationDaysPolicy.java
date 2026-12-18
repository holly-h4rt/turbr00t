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
public enum DefaultLinkExpirationDaysPolicy {
    DAY_1,
    DAY_180,
    DAY_3,
    DAY_30,
    DAY_7,
    DAY_90,
    NONE,
    YEAR_1,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.DefaultLinkExpirationDaysPolicy$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy;

        static {
            int[] iArr = new int[DefaultLinkExpirationDaysPolicy.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy = iArr;
            try {
                iArr[DefaultLinkExpirationDaysPolicy.DAY_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy[DefaultLinkExpirationDaysPolicy.DAY_180.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy[DefaultLinkExpirationDaysPolicy.DAY_3.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy[DefaultLinkExpirationDaysPolicy.DAY_30.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy[DefaultLinkExpirationDaysPolicy.DAY_7.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy[DefaultLinkExpirationDaysPolicy.DAY_90.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy[DefaultLinkExpirationDaysPolicy.NONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy[DefaultLinkExpirationDaysPolicy.YEAR_1.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<DefaultLinkExpirationDaysPolicy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DefaultLinkExpirationDaysPolicy deserialize(f61 f61Var) {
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
            DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy = "day_1".equals(readTag) ? DefaultLinkExpirationDaysPolicy.DAY_1 : "day_180".equals(readTag) ? DefaultLinkExpirationDaysPolicy.DAY_180 : "day_3".equals(readTag) ? DefaultLinkExpirationDaysPolicy.DAY_3 : "day_30".equals(readTag) ? DefaultLinkExpirationDaysPolicy.DAY_30 : "day_7".equals(readTag) ? DefaultLinkExpirationDaysPolicy.DAY_7 : "day_90".equals(readTag) ? DefaultLinkExpirationDaysPolicy.DAY_90 : "none".equals(readTag) ? DefaultLinkExpirationDaysPolicy.NONE : "year_1".equals(readTag) ? DefaultLinkExpirationDaysPolicy.YEAR_1 : DefaultLinkExpirationDaysPolicy.OTHER;
            if (z) {
                return defaultLinkExpirationDaysPolicy;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return defaultLinkExpirationDaysPolicy;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DefaultLinkExpirationDaysPolicy defaultLinkExpirationDaysPolicy, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$DefaultLinkExpirationDaysPolicy[defaultLinkExpirationDaysPolicy.ordinal()]) {
                case 1:
                    str = "day_1";
                    break;
                case 2:
                    str = "day_180";
                    break;
                case 3:
                    str = "day_3";
                    break;
                case 4:
                    str = "day_30";
                    break;
                case 5:
                    str = "day_7";
                    break;
                case 6:
                    str = "day_90";
                    break;
                case 7:
                    str = "none";
                    break;
                case 8:
                    str = "year_1";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
