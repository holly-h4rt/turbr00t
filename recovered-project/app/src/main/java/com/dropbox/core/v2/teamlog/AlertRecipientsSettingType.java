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
public enum AlertRecipientsSettingType {
    CUSTOM_LIST,
    INVALID,
    NONE,
    TEAM_ADMINS,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.AlertRecipientsSettingType$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$AlertRecipientsSettingType;

        static {
            int[] iArr = new int[AlertRecipientsSettingType.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$AlertRecipientsSettingType = iArr;
            try {
                iArr[AlertRecipientsSettingType.CUSTOM_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AlertRecipientsSettingType[AlertRecipientsSettingType.INVALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AlertRecipientsSettingType[AlertRecipientsSettingType.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AlertRecipientsSettingType[AlertRecipientsSettingType.TEAM_ADMINS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AlertRecipientsSettingType> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AlertRecipientsSettingType deserialize(f61 f61Var) {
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
            AlertRecipientsSettingType alertRecipientsSettingType = "custom_list".equals(readTag) ? AlertRecipientsSettingType.CUSTOM_LIST : "invalid".equals(readTag) ? AlertRecipientsSettingType.INVALID : "none".equals(readTag) ? AlertRecipientsSettingType.NONE : "team_admins".equals(readTag) ? AlertRecipientsSettingType.TEAM_ADMINS : AlertRecipientsSettingType.OTHER;
            if (z) {
                return alertRecipientsSettingType;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return alertRecipientsSettingType;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AlertRecipientsSettingType alertRecipientsSettingType, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AlertRecipientsSettingType[alertRecipientsSettingType.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "team_admins" : "none" : "invalid" : "custom_list");
        }
    }
}
