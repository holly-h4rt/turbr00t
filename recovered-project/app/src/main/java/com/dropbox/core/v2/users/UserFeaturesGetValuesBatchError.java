package com.dropbox.core.v2.users;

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
public enum UserFeaturesGetValuesBatchError {
    EMPTY_FEATURES_LIST,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.users.UserFeaturesGetValuesBatchError$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$users$UserFeaturesGetValuesBatchError;

        static {
            int[] iArr = new int[UserFeaturesGetValuesBatchError.values().length];
            $SwitchMap$com$dropbox$core$v2$users$UserFeaturesGetValuesBatchError = iArr;
            try {
                iArr[UserFeaturesGetValuesBatchError.EMPTY_FEATURES_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<UserFeaturesGetValuesBatchError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UserFeaturesGetValuesBatchError deserialize(f61 f61Var) {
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
            UserFeaturesGetValuesBatchError userFeaturesGetValuesBatchError = "empty_features_list".equals(readTag) ? UserFeaturesGetValuesBatchError.EMPTY_FEATURES_LIST : UserFeaturesGetValuesBatchError.OTHER;
            if (z) {
                return userFeaturesGetValuesBatchError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return userFeaturesGetValuesBatchError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UserFeaturesGetValuesBatchError userFeaturesGetValuesBatchError, w51 w51Var) {
            w51Var.mo5811(AnonymousClass1.$SwitchMap$com$dropbox$core$v2$users$UserFeaturesGetValuesBatchError[userFeaturesGetValuesBatchError.ordinal()] != 1 ? "other" : "empty_features_list");
        }
    }
}
