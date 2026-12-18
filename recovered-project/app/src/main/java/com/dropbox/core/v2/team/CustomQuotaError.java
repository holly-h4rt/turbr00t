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
public enum CustomQuotaError {
    TOO_MANY_USERS,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.CustomQuotaError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$CustomQuotaError;

        static {
            int[] iArr = new int[CustomQuotaError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$CustomQuotaError = iArr;
            try {
                iArr[CustomQuotaError.TOO_MANY_USERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<CustomQuotaError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public CustomQuotaError deserialize(f61 f61Var) {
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
            CustomQuotaError customQuotaError = "too_many_users".equals(readTag) ? CustomQuotaError.TOO_MANY_USERS : CustomQuotaError.OTHER;
            if (z) {
                return customQuotaError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return customQuotaError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(CustomQuotaError customQuotaError, w51 w51Var) {
            w51Var.mo5811(AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$CustomQuotaError[customQuotaError.ordinal()] != 1 ? "other" : "too_many_users");
        }
    }
}
