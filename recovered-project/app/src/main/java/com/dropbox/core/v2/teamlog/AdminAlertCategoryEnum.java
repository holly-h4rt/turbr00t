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
public enum AdminAlertCategoryEnum {
    ACCOUNT_TAKEOVER,
    DATA_LOSS_PROTECTION,
    INFORMATION_GOVERNANCE,
    MALWARE_SHARING,
    MASSIVE_FILE_OPERATION,
    NA,
    THREAT_MANAGEMENT,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.AdminAlertCategoryEnum$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertCategoryEnum;

        static {
            int[] iArr = new int[AdminAlertCategoryEnum.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertCategoryEnum = iArr;
            try {
                iArr[AdminAlertCategoryEnum.ACCOUNT_TAKEOVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertCategoryEnum[AdminAlertCategoryEnum.DATA_LOSS_PROTECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertCategoryEnum[AdminAlertCategoryEnum.INFORMATION_GOVERNANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertCategoryEnum[AdminAlertCategoryEnum.MALWARE_SHARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertCategoryEnum[AdminAlertCategoryEnum.MASSIVE_FILE_OPERATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertCategoryEnum[AdminAlertCategoryEnum.NA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertCategoryEnum[AdminAlertCategoryEnum.THREAT_MANAGEMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AdminAlertCategoryEnum> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AdminAlertCategoryEnum deserialize(f61 f61Var) {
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
            AdminAlertCategoryEnum adminAlertCategoryEnum = "account_takeover".equals(readTag) ? AdminAlertCategoryEnum.ACCOUNT_TAKEOVER : "data_loss_protection".equals(readTag) ? AdminAlertCategoryEnum.DATA_LOSS_PROTECTION : "information_governance".equals(readTag) ? AdminAlertCategoryEnum.INFORMATION_GOVERNANCE : "malware_sharing".equals(readTag) ? AdminAlertCategoryEnum.MALWARE_SHARING : "massive_file_operation".equals(readTag) ? AdminAlertCategoryEnum.MASSIVE_FILE_OPERATION : "na".equals(readTag) ? AdminAlertCategoryEnum.NA : "threat_management".equals(readTag) ? AdminAlertCategoryEnum.THREAT_MANAGEMENT : AdminAlertCategoryEnum.OTHER;
            if (z) {
                return adminAlertCategoryEnum;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return adminAlertCategoryEnum;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AdminAlertCategoryEnum adminAlertCategoryEnum, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertCategoryEnum[adminAlertCategoryEnum.ordinal()]) {
                case 1:
                    str = "account_takeover";
                    break;
                case 2:
                    str = "data_loss_protection";
                    break;
                case 3:
                    str = "information_governance";
                    break;
                case 4:
                    str = "malware_sharing";
                    break;
                case 5:
                    str = "massive_file_operation";
                    break;
                case 6:
                    str = "na";
                    break;
                case 7:
                    str = "threat_management";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
