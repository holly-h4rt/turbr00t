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
public enum TrustedTeamsRequestAction {
    ACCEPTED,
    DECLINED,
    EXPIRED,
    INVITED,
    REVOKED,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.TrustedTeamsRequestAction$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$TrustedTeamsRequestAction;

        static {
            int[] iArr = new int[TrustedTeamsRequestAction.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$TrustedTeamsRequestAction = iArr;
            try {
                iArr[TrustedTeamsRequestAction.ACCEPTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TrustedTeamsRequestAction[TrustedTeamsRequestAction.DECLINED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TrustedTeamsRequestAction[TrustedTeamsRequestAction.EXPIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TrustedTeamsRequestAction[TrustedTeamsRequestAction.INVITED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TrustedTeamsRequestAction[TrustedTeamsRequestAction.REVOKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<TrustedTeamsRequestAction> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TrustedTeamsRequestAction deserialize(f61 f61Var) {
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
            TrustedTeamsRequestAction trustedTeamsRequestAction = "accepted".equals(readTag) ? TrustedTeamsRequestAction.ACCEPTED : "declined".equals(readTag) ? TrustedTeamsRequestAction.DECLINED : "expired".equals(readTag) ? TrustedTeamsRequestAction.EXPIRED : "invited".equals(readTag) ? TrustedTeamsRequestAction.INVITED : "revoked".equals(readTag) ? TrustedTeamsRequestAction.REVOKED : TrustedTeamsRequestAction.OTHER;
            if (z) {
                return trustedTeamsRequestAction;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return trustedTeamsRequestAction;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TrustedTeamsRequestAction trustedTeamsRequestAction, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TrustedTeamsRequestAction[trustedTeamsRequestAction.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "other" : "revoked" : "invited" : "expired" : "declined" : "accepted");
        }
    }
}
