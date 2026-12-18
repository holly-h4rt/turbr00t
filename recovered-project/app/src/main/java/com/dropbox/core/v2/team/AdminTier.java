package com.dropbox.core.v2.team;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.vk0;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum AdminTier {
    TEAM_ADMIN,
    USER_MANAGEMENT_ADMIN,
    SUPPORT_ADMIN,
    MEMBER_ONLY;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.AdminTier$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$AdminTier;

        static {
            int[] iArr = new int[AdminTier.values().length];
            $SwitchMap$com$dropbox$core$v2$team$AdminTier = iArr;
            try {
                iArr[AdminTier.TEAM_ADMIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AdminTier[AdminTier.USER_MANAGEMENT_ADMIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AdminTier[AdminTier.SUPPORT_ADMIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$AdminTier[AdminTier.MEMBER_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<AdminTier> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AdminTier deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            AdminTier adminTier;
            if (((cu1) f61Var).f3865 == o61.f10576) {
                readTag = StoneSerializer.getStringValue(f61Var);
                f61Var.mo5318();
                z = true;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                readTag = CompositeSerializer.readTag(f61Var);
                z = false;
            }
            if (readTag != null) {
                if ("team_admin".equals(readTag)) {
                    adminTier = AdminTier.TEAM_ADMIN;
                } else if ("user_management_admin".equals(readTag)) {
                    adminTier = AdminTier.USER_MANAGEMENT_ADMIN;
                } else if ("support_admin".equals(readTag)) {
                    adminTier = AdminTier.SUPPORT_ADMIN;
                } else if ("member_only".equals(readTag)) {
                    adminTier = AdminTier.MEMBER_ONLY;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return adminTier;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return adminTier;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AdminTier adminTier, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$AdminTier[adminTier.ordinal()];
            if (i2 == 1) {
                str = "team_admin";
            } else if (i2 == 2) {
                str = "user_management_admin";
            } else if (i2 == 3) {
                str = "support_admin";
            } else {
                if (i2 != 4) {
                    vk0.m9707(adminTier, "Unrecognized tag: ");
                    return;
                }
                str = "member_only";
            }
            w51Var.mo5811(str);
        }
    }
}
