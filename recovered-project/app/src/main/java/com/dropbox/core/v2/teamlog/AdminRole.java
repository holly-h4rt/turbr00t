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
public enum AdminRole {
    BILLING_ADMIN,
    COMPLIANCE_ADMIN,
    CONTENT_ADMIN,
    LIMITED_ADMIN,
    MEMBER_ONLY,
    REPORTING_ADMIN,
    SECURITY_ADMIN,
    SUPPORT_ADMIN,
    TEAM_ADMIN,
    USER_MANAGEMENT_ADMIN,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.AdminRole$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole;

        static {
            int[] iArr = new int[AdminRole.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole = iArr;
            try {
                iArr[AdminRole.BILLING_ADMIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[AdminRole.COMPLIANCE_ADMIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[AdminRole.CONTENT_ADMIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[AdminRole.LIMITED_ADMIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[AdminRole.MEMBER_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[AdminRole.REPORTING_ADMIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[AdminRole.SECURITY_ADMIN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[AdminRole.SUPPORT_ADMIN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[AdminRole.TEAM_ADMIN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[AdminRole.USER_MANAGEMENT_ADMIN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AdminRole> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AdminRole deserialize(f61 f61Var) {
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
            AdminRole adminRole = "billing_admin".equals(readTag) ? AdminRole.BILLING_ADMIN : "compliance_admin".equals(readTag) ? AdminRole.COMPLIANCE_ADMIN : "content_admin".equals(readTag) ? AdminRole.CONTENT_ADMIN : "limited_admin".equals(readTag) ? AdminRole.LIMITED_ADMIN : "member_only".equals(readTag) ? AdminRole.MEMBER_ONLY : "reporting_admin".equals(readTag) ? AdminRole.REPORTING_ADMIN : "security_admin".equals(readTag) ? AdminRole.SECURITY_ADMIN : "support_admin".equals(readTag) ? AdminRole.SUPPORT_ADMIN : "team_admin".equals(readTag) ? AdminRole.TEAM_ADMIN : "user_management_admin".equals(readTag) ? AdminRole.USER_MANAGEMENT_ADMIN : AdminRole.OTHER;
            if (z) {
                return adminRole;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return adminRole;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AdminRole adminRole, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AdminRole[adminRole.ordinal()]) {
                case 1:
                    str = "billing_admin";
                    break;
                case 2:
                    str = "compliance_admin";
                    break;
                case 3:
                    str = "content_admin";
                    break;
                case 4:
                    str = "limited_admin";
                    break;
                case 5:
                    str = "member_only";
                    break;
                case 6:
                    str = "reporting_admin";
                    break;
                case 7:
                    str = "security_admin";
                    break;
                case 8:
                    str = "support_admin";
                    break;
                case 9:
                    str = "team_admin";
                    break;
                case 10:
                    str = "user_management_admin";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
