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
public enum AdminAlertSeverityEnum {
    HIGH,
    INFO,
    LOW,
    MEDIUM,
    NA,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.AdminAlertSeverityEnum$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertSeverityEnum;

        static {
            int[] iArr = new int[AdminAlertSeverityEnum.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertSeverityEnum = iArr;
            try {
                iArr[AdminAlertSeverityEnum.HIGH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertSeverityEnum[AdminAlertSeverityEnum.INFO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertSeverityEnum[AdminAlertSeverityEnum.LOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertSeverityEnum[AdminAlertSeverityEnum.MEDIUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertSeverityEnum[AdminAlertSeverityEnum.NA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AdminAlertSeverityEnum> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AdminAlertSeverityEnum deserialize(f61 f61Var) {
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
            AdminAlertSeverityEnum adminAlertSeverityEnum = "high".equals(readTag) ? AdminAlertSeverityEnum.HIGH : "info".equals(readTag) ? AdminAlertSeverityEnum.INFO : "low".equals(readTag) ? AdminAlertSeverityEnum.LOW : Constants.ScionAnalytics.PARAM_MEDIUM.equals(readTag) ? AdminAlertSeverityEnum.MEDIUM : "na".equals(readTag) ? AdminAlertSeverityEnum.NA : AdminAlertSeverityEnum.OTHER;
            if (z) {
                return adminAlertSeverityEnum;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return adminAlertSeverityEnum;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AdminAlertSeverityEnum adminAlertSeverityEnum, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertSeverityEnum[adminAlertSeverityEnum.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "other" : "na" : Constants.ScionAnalytics.PARAM_MEDIUM : "low" : "info" : "high");
        }
    }
}
