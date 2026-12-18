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
public enum FedHandshakeAction {
    ACCEPTED_INVITE,
    CANCELED_INVITE,
    INVITE_EXPIRED,
    INVITED,
    REJECTED_INVITE,
    REMOVED_TEAM,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.FedHandshakeAction$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$FedHandshakeAction;

        static {
            int[] iArr = new int[FedHandshakeAction.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$FedHandshakeAction = iArr;
            try {
                iArr[FedHandshakeAction.ACCEPTED_INVITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FedHandshakeAction[FedHandshakeAction.CANCELED_INVITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FedHandshakeAction[FedHandshakeAction.INVITE_EXPIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FedHandshakeAction[FedHandshakeAction.INVITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FedHandshakeAction[FedHandshakeAction.REJECTED_INVITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$FedHandshakeAction[FedHandshakeAction.REMOVED_TEAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<FedHandshakeAction> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FedHandshakeAction deserialize(f61 f61Var) {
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
            FedHandshakeAction fedHandshakeAction = "accepted_invite".equals(readTag) ? FedHandshakeAction.ACCEPTED_INVITE : "canceled_invite".equals(readTag) ? FedHandshakeAction.CANCELED_INVITE : "invite_expired".equals(readTag) ? FedHandshakeAction.INVITE_EXPIRED : "invited".equals(readTag) ? FedHandshakeAction.INVITED : "rejected_invite".equals(readTag) ? FedHandshakeAction.REJECTED_INVITE : "removed_team".equals(readTag) ? FedHandshakeAction.REMOVED_TEAM : FedHandshakeAction.OTHER;
            if (z) {
                return fedHandshakeAction;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return fedHandshakeAction;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FedHandshakeAction fedHandshakeAction, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$FedHandshakeAction[fedHandshakeAction.ordinal()]) {
                case 1:
                    str = "accepted_invite";
                    break;
                case 2:
                    str = "canceled_invite";
                    break;
                case 3:
                    str = "invite_expired";
                    break;
                case 4:
                    str = "invited";
                    break;
                case 5:
                    str = "rejected_invite";
                    break;
                case 6:
                    str = "removed_team";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
