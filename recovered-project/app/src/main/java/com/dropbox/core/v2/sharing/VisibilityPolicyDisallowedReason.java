package com.dropbox.core.v2.sharing;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public enum VisibilityPolicyDisallowedReason {
    DELETE_AND_RECREATE,
    RESTRICTED_BY_SHARED_FOLDER,
    RESTRICTED_BY_TEAM,
    USER_NOT_ON_TEAM,
    USER_ACCOUNT_TYPE,
    PERMISSION_DENIED,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.VisibilityPolicyDisallowedReason$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$VisibilityPolicyDisallowedReason;

        static {
            int[] iArr = new int[VisibilityPolicyDisallowedReason.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$VisibilityPolicyDisallowedReason = iArr;
            try {
                iArr[VisibilityPolicyDisallowedReason.DELETE_AND_RECREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$VisibilityPolicyDisallowedReason[VisibilityPolicyDisallowedReason.RESTRICTED_BY_SHARED_FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$VisibilityPolicyDisallowedReason[VisibilityPolicyDisallowedReason.RESTRICTED_BY_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$VisibilityPolicyDisallowedReason[VisibilityPolicyDisallowedReason.USER_NOT_ON_TEAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$VisibilityPolicyDisallowedReason[VisibilityPolicyDisallowedReason.USER_ACCOUNT_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$VisibilityPolicyDisallowedReason[VisibilityPolicyDisallowedReason.PERMISSION_DENIED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<VisibilityPolicyDisallowedReason> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public VisibilityPolicyDisallowedReason deserialize(f61 f61Var) {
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
            VisibilityPolicyDisallowedReason visibilityPolicyDisallowedReason = "delete_and_recreate".equals(readTag) ? VisibilityPolicyDisallowedReason.DELETE_AND_RECREATE : "restricted_by_shared_folder".equals(readTag) ? VisibilityPolicyDisallowedReason.RESTRICTED_BY_SHARED_FOLDER : "restricted_by_team".equals(readTag) ? VisibilityPolicyDisallowedReason.RESTRICTED_BY_TEAM : "user_not_on_team".equals(readTag) ? VisibilityPolicyDisallowedReason.USER_NOT_ON_TEAM : "user_account_type".equals(readTag) ? VisibilityPolicyDisallowedReason.USER_ACCOUNT_TYPE : "permission_denied".equals(readTag) ? VisibilityPolicyDisallowedReason.PERMISSION_DENIED : VisibilityPolicyDisallowedReason.OTHER;
            if (z) {
                return visibilityPolicyDisallowedReason;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return visibilityPolicyDisallowedReason;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(VisibilityPolicyDisallowedReason visibilityPolicyDisallowedReason, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$VisibilityPolicyDisallowedReason[visibilityPolicyDisallowedReason.ordinal()]) {
                case 1:
                    str = "delete_and_recreate";
                    break;
                case 2:
                    str = "restricted_by_shared_folder";
                    break;
                case 3:
                    str = "restricted_by_team";
                    break;
                case 4:
                    str = "user_not_on_team";
                    break;
                case 5:
                    str = "user_account_type";
                    break;
                case 6:
                    str = "permission_denied";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
