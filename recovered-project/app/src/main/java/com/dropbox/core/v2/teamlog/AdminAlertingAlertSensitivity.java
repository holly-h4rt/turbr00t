package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import com.google.firebase.messaging.Constants;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public enum AdminAlertingAlertSensitivity {
    HIGH,
    HIGHEST,
    INVALID,
    LOW,
    LOWEST,
    MEDIUM,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.AdminAlertingAlertSensitivity$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertingAlertSensitivity;

        static {
            int[] iArr = new int[AdminAlertingAlertSensitivity.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertingAlertSensitivity = iArr;
            try {
                iArr[AdminAlertingAlertSensitivity.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertingAlertSensitivity[AdminAlertingAlertSensitivity.HIGHEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertingAlertSensitivity[AdminAlertingAlertSensitivity.INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertingAlertSensitivity[AdminAlertingAlertSensitivity.LOW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertingAlertSensitivity[AdminAlertingAlertSensitivity.LOWEST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertingAlertSensitivity[AdminAlertingAlertSensitivity.MEDIUM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AdminAlertingAlertSensitivity> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AdminAlertingAlertSensitivity deserialize(f61 f61Var) {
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
            AdminAlertingAlertSensitivity adminAlertingAlertSensitivity = "high".equals(readTag) ? AdminAlertingAlertSensitivity.HIGH : "highest".equals(readTag) ? AdminAlertingAlertSensitivity.HIGHEST : "invalid".equals(readTag) ? AdminAlertingAlertSensitivity.INVALID : "low".equals(readTag) ? AdminAlertingAlertSensitivity.LOW : "lowest".equals(readTag) ? AdminAlertingAlertSensitivity.LOWEST : Constants.ScionAnalytics.PARAM_MEDIUM.equals(readTag) ? AdminAlertingAlertSensitivity.MEDIUM : AdminAlertingAlertSensitivity.OTHER;
            if (z) {
                return adminAlertingAlertSensitivity;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return adminAlertingAlertSensitivity;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AdminAlertingAlertSensitivity adminAlertingAlertSensitivity, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertingAlertSensitivity[adminAlertingAlertSensitivity.ordinal()]) {
                case 1:
                    str = "high";
                    break;
                case 2:
                    str = "highest";
                    break;
                case 3:
                    str = "invalid";
                    break;
                case 4:
                    str = "low";
                    break;
                case 5:
                    str = "lowest";
                    break;
                case 6:
                    str = Constants.ScionAnalytics.PARAM_MEDIUM;
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
