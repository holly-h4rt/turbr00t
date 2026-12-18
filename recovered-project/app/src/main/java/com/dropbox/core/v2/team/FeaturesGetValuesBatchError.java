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
public enum FeaturesGetValuesBatchError {
    EMPTY_FEATURES_LIST,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.FeaturesGetValuesBatchError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$FeaturesGetValuesBatchError;

        static {
            int[] iArr = new int[FeaturesGetValuesBatchError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$FeaturesGetValuesBatchError = iArr;
            try {
                iArr[FeaturesGetValuesBatchError.EMPTY_FEATURES_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<FeaturesGetValuesBatchError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public FeaturesGetValuesBatchError deserialize(f61 f61Var) {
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
            FeaturesGetValuesBatchError featuresGetValuesBatchError = "empty_features_list".equals(readTag) ? FeaturesGetValuesBatchError.EMPTY_FEATURES_LIST : FeaturesGetValuesBatchError.OTHER;
            if (z) {
                return featuresGetValuesBatchError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return featuresGetValuesBatchError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(FeaturesGetValuesBatchError featuresGetValuesBatchError, w51 w51Var) {
            w51Var.mo5811(AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$FeaturesGetValuesBatchError[featuresGetValuesBatchError.ordinal()] != 1 ? "other" : "empty_features_list");
        }
    }
}
