package com.dropbox.core.v2.teampolicies;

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
/* loaded from: classes2.dex */
public enum RolloutMethod {
    UNLINK_ALL,
    UNLINK_MOST_INACTIVE,
    ADD_MEMBER_TO_EXCEPTIONS;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teampolicies.RolloutMethod$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teampolicies$RolloutMethod;

        static {
            int[] iArr = new int[RolloutMethod.values().length];
            $SwitchMap$com$dropbox$core$v2$teampolicies$RolloutMethod = iArr;
            try {
                iArr[RolloutMethod.UNLINK_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teampolicies$RolloutMethod[RolloutMethod.UNLINK_MOST_INACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teampolicies$RolloutMethod[RolloutMethod.ADD_MEMBER_TO_EXCEPTIONS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<RolloutMethod> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RolloutMethod deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            RolloutMethod rolloutMethod;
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
                if ("unlink_all".equals(readTag)) {
                    rolloutMethod = RolloutMethod.UNLINK_ALL;
                } else if ("unlink_most_inactive".equals(readTag)) {
                    rolloutMethod = RolloutMethod.UNLINK_MOST_INACTIVE;
                } else if ("add_member_to_exceptions".equals(readTag)) {
                    rolloutMethod = RolloutMethod.ADD_MEMBER_TO_EXCEPTIONS;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return rolloutMethod;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return rolloutMethod;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RolloutMethod rolloutMethod, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teampolicies$RolloutMethod[rolloutMethod.ordinal()];
            if (i2 == 1) {
                str = "unlink_all";
            } else if (i2 == 2) {
                str = "unlink_most_inactive";
            } else {
                if (i2 != 3) {
                    vk0.m9707(rolloutMethod, "Unrecognized tag: ");
                    return;
                }
                str = "add_member_to_exceptions";
            }
            w51Var.mo5811(str);
        }
    }
}
