package com.dropbox.core.v2.filerequests;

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
public enum CountFileRequestsError {
    DISABLED_FOR_TEAM,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.filerequests.CountFileRequestsError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$filerequests$CountFileRequestsError;

        static {
            int[] iArr = new int[CountFileRequestsError.values().length];
            $SwitchMap$com$dropbox$core$v2$filerequests$CountFileRequestsError = iArr;
            try {
                iArr[CountFileRequestsError.DISABLED_FOR_TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$CountFileRequestsError[CountFileRequestsError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<CountFileRequestsError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public CountFileRequestsError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            CountFileRequestsError countFileRequestsError;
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
                if ("disabled_for_team".equals(readTag)) {
                    countFileRequestsError = CountFileRequestsError.DISABLED_FOR_TEAM;
                } else if ("other".equals(readTag)) {
                    countFileRequestsError = CountFileRequestsError.OTHER;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return countFileRequestsError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return countFileRequestsError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(CountFileRequestsError countFileRequestsError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$filerequests$CountFileRequestsError[countFileRequestsError.ordinal()];
            if (i2 == 1) {
                str = "disabled_for_team";
            } else {
                if (i2 != 2) {
                    vk0.m9707(countFileRequestsError, "Unrecognized tag: ");
                    return;
                }
                str = "other";
            }
            w51Var.mo5811(str);
        }
    }
}
