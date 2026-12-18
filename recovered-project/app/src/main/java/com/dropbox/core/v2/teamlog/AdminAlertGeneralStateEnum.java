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
public enum AdminAlertGeneralStateEnum {
    ACTIVE,
    DISMISSED,
    IN_PROGRESS,
    NA,
    RESOLVED,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.AdminAlertGeneralStateEnum$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertGeneralStateEnum;

        static {
            int[] iArr = new int[AdminAlertGeneralStateEnum.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertGeneralStateEnum = iArr;
            try {
                iArr[AdminAlertGeneralStateEnum.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertGeneralStateEnum[AdminAlertGeneralStateEnum.DISMISSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertGeneralStateEnum[AdminAlertGeneralStateEnum.IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertGeneralStateEnum[AdminAlertGeneralStateEnum.NA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertGeneralStateEnum[AdminAlertGeneralStateEnum.RESOLVED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AdminAlertGeneralStateEnum> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AdminAlertGeneralStateEnum deserialize(f61 f61Var) {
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
            AdminAlertGeneralStateEnum adminAlertGeneralStateEnum = "active".equals(readTag) ? AdminAlertGeneralStateEnum.ACTIVE : "dismissed".equals(readTag) ? AdminAlertGeneralStateEnum.DISMISSED : "in_progress".equals(readTag) ? AdminAlertGeneralStateEnum.IN_PROGRESS : "na".equals(readTag) ? AdminAlertGeneralStateEnum.NA : "resolved".equals(readTag) ? AdminAlertGeneralStateEnum.RESOLVED : AdminAlertGeneralStateEnum.OTHER;
            if (z) {
                return adminAlertGeneralStateEnum;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return adminAlertGeneralStateEnum;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AdminAlertGeneralStateEnum adminAlertGeneralStateEnum, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AdminAlertGeneralStateEnum[adminAlertGeneralStateEnum.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "other" : "resolved" : "na" : "in_progress" : "dismissed" : "active");
        }
    }
}
