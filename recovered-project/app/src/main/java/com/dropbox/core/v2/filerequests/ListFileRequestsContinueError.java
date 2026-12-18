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
public enum ListFileRequestsContinueError {
    DISABLED_FOR_TEAM,
    OTHER,
    INVALID_CURSOR;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.filerequests.ListFileRequestsContinueError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$filerequests$ListFileRequestsContinueError;

        static {
            int[] iArr = new int[ListFileRequestsContinueError.values().length];
            $SwitchMap$com$dropbox$core$v2$filerequests$ListFileRequestsContinueError = iArr;
            try {
                iArr[ListFileRequestsContinueError.DISABLED_FOR_TEAM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$ListFileRequestsContinueError[ListFileRequestsContinueError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$filerequests$ListFileRequestsContinueError[ListFileRequestsContinueError.INVALID_CURSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ListFileRequestsContinueError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ListFileRequestsContinueError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            ListFileRequestsContinueError listFileRequestsContinueError;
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
                    listFileRequestsContinueError = ListFileRequestsContinueError.DISABLED_FOR_TEAM;
                } else if ("other".equals(readTag)) {
                    listFileRequestsContinueError = ListFileRequestsContinueError.OTHER;
                } else if ("invalid_cursor".equals(readTag)) {
                    listFileRequestsContinueError = ListFileRequestsContinueError.INVALID_CURSOR;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return listFileRequestsContinueError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return listFileRequestsContinueError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ListFileRequestsContinueError listFileRequestsContinueError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$filerequests$ListFileRequestsContinueError[listFileRequestsContinueError.ordinal()];
            if (i2 == 1) {
                str = "disabled_for_team";
            } else if (i2 == 2) {
                str = "other";
            } else {
                if (i2 != 3) {
                    vk0.m9707(listFileRequestsContinueError, "Unrecognized tag: ");
                    return;
                }
                str = "invalid_cursor";
            }
            w51Var.mo5811(str);
        }
    }
}
