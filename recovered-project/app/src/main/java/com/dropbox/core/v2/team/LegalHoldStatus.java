package com.dropbox.core.v2.team;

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
public enum LegalHoldStatus {
    ACTIVE,
    RELEASED,
    ACTIVATING,
    UPDATING,
    EXPORTING,
    RELEASING,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.LegalHoldStatus$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$LegalHoldStatus;

        static {
            int[] iArr = new int[LegalHoldStatus.values().length];
            $SwitchMap$com$dropbox$core$v2$team$LegalHoldStatus = iArr;
            try {
                iArr[LegalHoldStatus.ACTIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldStatus[LegalHoldStatus.RELEASED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldStatus[LegalHoldStatus.ACTIVATING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldStatus[LegalHoldStatus.UPDATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldStatus[LegalHoldStatus.EXPORTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$LegalHoldStatus[LegalHoldStatus.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<LegalHoldStatus> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public LegalHoldStatus deserialize(f61 f61Var) {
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
            LegalHoldStatus legalHoldStatus = "active".equals(readTag) ? LegalHoldStatus.ACTIVE : "released".equals(readTag) ? LegalHoldStatus.RELEASED : "activating".equals(readTag) ? LegalHoldStatus.ACTIVATING : "updating".equals(readTag) ? LegalHoldStatus.UPDATING : "exporting".equals(readTag) ? LegalHoldStatus.EXPORTING : "releasing".equals(readTag) ? LegalHoldStatus.RELEASING : LegalHoldStatus.OTHER;
            if (z) {
                return legalHoldStatus;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return legalHoldStatus;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(LegalHoldStatus legalHoldStatus, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$LegalHoldStatus[legalHoldStatus.ordinal()]) {
                case 1:
                    str = "active";
                    break;
                case 2:
                    str = "released";
                    break;
                case 3:
                    str = "activating";
                    break;
                case 4:
                    str = "updating";
                    break;
                case 5:
                    str = "exporting";
                    break;
                case 6:
                    str = "releasing";
                    break;
                default:
                    str = "other";
                    break;
            }
            w51Var.mo5811(str);
        }
    }
}
