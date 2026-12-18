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
public enum SetCustomQuotaError {
    TOO_MANY_USERS,
    OTHER,
    SOME_USERS_ARE_EXCLUDED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.SetCustomQuotaError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$SetCustomQuotaError;

        static {
            int[] iArr = new int[SetCustomQuotaError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$SetCustomQuotaError = iArr;
            try {
                iArr[SetCustomQuotaError.TOO_MANY_USERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SetCustomQuotaError[SetCustomQuotaError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$SetCustomQuotaError[SetCustomQuotaError.SOME_USERS_ARE_EXCLUDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SetCustomQuotaError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SetCustomQuotaError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            SetCustomQuotaError setCustomQuotaError;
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
                if ("too_many_users".equals(readTag)) {
                    setCustomQuotaError = SetCustomQuotaError.TOO_MANY_USERS;
                } else if ("other".equals(readTag)) {
                    setCustomQuotaError = SetCustomQuotaError.OTHER;
                } else if ("some_users_are_excluded".equals(readTag)) {
                    setCustomQuotaError = SetCustomQuotaError.SOME_USERS_ARE_EXCLUDED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return setCustomQuotaError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return setCustomQuotaError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SetCustomQuotaError setCustomQuotaError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$SetCustomQuotaError[setCustomQuotaError.ordinal()];
            if (i2 == 1) {
                str = "too_many_users";
            } else if (i2 == 2) {
                str = "other";
            } else {
                if (i2 != 3) {
                    vk0.m9707(setCustomQuotaError, "Unrecognized tag: ");
                    return;
                }
                str = "some_users_are_excluded";
            }
            w51Var.mo5811(str);
        }
    }
}
