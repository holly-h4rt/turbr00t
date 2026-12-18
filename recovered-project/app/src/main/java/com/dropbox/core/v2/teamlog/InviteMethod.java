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
public enum InviteMethod {
    AUTO_APPROVE,
    INVITE_LINK,
    MEMBER_INVITE,
    MOVED_FROM_ANOTHER_TEAM,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.InviteMethod$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$InviteMethod;

        static {
            int[] iArr = new int[InviteMethod.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$InviteMethod = iArr;
            try {
                iArr[InviteMethod.AUTO_APPROVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$InviteMethod[InviteMethod.INVITE_LINK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$InviteMethod[InviteMethod.MEMBER_INVITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$InviteMethod[InviteMethod.MOVED_FROM_ANOTHER_TEAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<InviteMethod> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public InviteMethod deserialize(f61 f61Var) {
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
            InviteMethod inviteMethod = "auto_approve".equals(readTag) ? InviteMethod.AUTO_APPROVE : "invite_link".equals(readTag) ? InviteMethod.INVITE_LINK : "member_invite".equals(readTag) ? InviteMethod.MEMBER_INVITE : "moved_from_another_team".equals(readTag) ? InviteMethod.MOVED_FROM_ANOTHER_TEAM : InviteMethod.OTHER;
            if (z) {
                return inviteMethod;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return inviteMethod;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(InviteMethod inviteMethod, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$InviteMethod[inviteMethod.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "moved_from_another_team" : "member_invite" : "invite_link" : "auto_approve");
        }
    }
}
