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
public enum ListFileRequestsError {
    DISABLED_FOR_TEAM,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.filerequests.ListFileRequestsError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$filerequests$ListFileRequestsError;

        static {
            int[] iArr = new int[ListFileRequestsError.values().length];
            $SwitchMap$com$dropbox$core$v2$filerequests$ListFileRequestsError = iArr;
            try {
                iArr[ListFileRequestsError.DISABLED_FOR_TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$ListFileRequestsError[ListFileRequestsError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ListFileRequestsError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ListFileRequestsError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            ListFileRequestsError listFileRequestsError;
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
                    listFileRequestsError = ListFileRequestsError.DISABLED_FOR_TEAM;
                } else if ("other".equals(readTag)) {
                    listFileRequestsError = ListFileRequestsError.OTHER;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return listFileRequestsError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return listFileRequestsError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ListFileRequestsError listFileRequestsError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$filerequests$ListFileRequestsError[listFileRequestsError.ordinal()];
            if (i2 == 1) {
                str = "disabled_for_team";
            } else {
                if (i2 != 2) {
                    vk0.m9707(listFileRequestsError, "Unrecognized tag: ");
                    return;
                }
                str = "other";
            }
            w51Var.mo5811(str);
        }
    }
}
