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
public enum SharingAllowlistListContinueError {
    INVALID_CURSOR,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.SharingAllowlistListContinueError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistListContinueError;

        static {
            int[] iArr = new int[SharingAllowlistListContinueError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$SharingAllowlistListContinueError = iArr;
            try {
                iArr[SharingAllowlistListContinueError.INVALID_CURSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SharingAllowlistListContinueError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SharingAllowlistListContinueError deserialize(f61 f61Var) {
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
            SharingAllowlistListContinueError sharingAllowlistListContinueError = "invalid_cursor".equals(readTag) ? SharingAllowlistListContinueError.INVALID_CURSOR : SharingAllowlistListContinueError.OTHER;
            if (z) {
                return sharingAllowlistListContinueError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return sharingAllowlistListContinueError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SharingAllowlistListContinueError sharingAllowlistListContinueError, w51 w51Var) {
            w51Var.mo5811(AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$SharingAllowlistListContinueError[sharingAllowlistListContinueError.ordinal()] != 1 ? "other" : "invalid_cursor");
        }
    }
}
