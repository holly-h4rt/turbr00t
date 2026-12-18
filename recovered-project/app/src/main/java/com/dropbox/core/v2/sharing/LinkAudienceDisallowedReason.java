package com.dropbox.core.v2.sharing;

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
public enum LinkAudienceDisallowedReason {
    DELETE_AND_RECREATE,
    RESTRICTED_BY_SHARED_FOLDER,
    RESTRICTED_BY_TEAM,
    USER_NOT_ON_TEAM,
    USER_ACCOUNT_TYPE,
    PERMISSION_DENIED,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.LinkAudienceDisallowedReason$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$LinkAudienceDisallowedReason;

        static {
            int[] iArr = new int[LinkAudienceDisallowedReason.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$LinkAudienceDisallowedReason = iArr;
            try {
                iArr[LinkAudienceDisallowedReason.DELETE_AND_RECREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$LinkAudienceDisallowedReason[LinkAudienceDisallowedReason.RESTRICTED_BY_SHARED_FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$LinkAudienceDisallowedReason[LinkAudienceDisallowedReason.RESTRICTED_BY_TEAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$LinkAudienceDisallowedReason[LinkAudienceDisallowedReason.USER_NOT_ON_TEAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$LinkAudienceDisallowedReason[LinkAudienceDisallowedReason.USER_ACCOUNT_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$LinkAudienceDisallowedReason[LinkAudienceDisallowedReason.PERMISSION_DENIED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$LinkAudienceDisallowedReason[LinkAudienceDisallowedReason.OTHER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LinkAudienceDisallowedReason> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LinkAudienceDisallowedReason deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            LinkAudienceDisallowedReason linkAudienceDisallowedReason;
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
                if ("delete_and_recreate".equals(readTag)) {
                    linkAudienceDisallowedReason = LinkAudienceDisallowedReason.DELETE_AND_RECREATE;
                } else if ("restricted_by_shared_folder".equals(readTag)) {
                    linkAudienceDisallowedReason = LinkAudienceDisallowedReason.RESTRICTED_BY_SHARED_FOLDER;
                } else if ("restricted_by_team".equals(readTag)) {
                    linkAudienceDisallowedReason = LinkAudienceDisallowedReason.RESTRICTED_BY_TEAM;
                } else if ("user_not_on_team".equals(readTag)) {
                    linkAudienceDisallowedReason = LinkAudienceDisallowedReason.USER_NOT_ON_TEAM;
                } else if ("user_account_type".equals(readTag)) {
                    linkAudienceDisallowedReason = LinkAudienceDisallowedReason.USER_ACCOUNT_TYPE;
                } else if ("permission_denied".equals(readTag)) {
                    linkAudienceDisallowedReason = LinkAudienceDisallowedReason.PERMISSION_DENIED;
                } else if ("other".equals(readTag)) {
                    linkAudienceDisallowedReason = LinkAudienceDisallowedReason.OTHER;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return linkAudienceDisallowedReason;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return linkAudienceDisallowedReason;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LinkAudienceDisallowedReason linkAudienceDisallowedReason, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$LinkAudienceDisallowedReason[linkAudienceDisallowedReason.ordinal()]) {
                case 1:
                    str = "delete_and_recreate";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "restricted_by_shared_folder";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "restricted_by_team";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "user_not_on_team";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "user_account_type";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "permission_denied";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(linkAudienceDisallowedReason, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
