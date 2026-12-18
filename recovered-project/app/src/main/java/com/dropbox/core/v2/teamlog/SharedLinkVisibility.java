package com.dropbox.core.v2.teamlog;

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
public enum SharedLinkVisibility {
    NO_ONE,
    PASSWORD,
    PUBLIC,
    TEAM_ONLY,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.SharedLinkVisibility$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$SharedLinkVisibility;

        static {
            int[] iArr = new int[SharedLinkVisibility.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$SharedLinkVisibility = iArr;
            try {
                iArr[SharedLinkVisibility.NO_ONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$SharedLinkVisibility[SharedLinkVisibility.PASSWORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$SharedLinkVisibility[SharedLinkVisibility.PUBLIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$SharedLinkVisibility[SharedLinkVisibility.TEAM_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<SharedLinkVisibility> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SharedLinkVisibility deserialize(f61 f61Var) {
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
            SharedLinkVisibility sharedLinkVisibility = "no_one".equals(readTag) ? SharedLinkVisibility.NO_ONE : "password".equals(readTag) ? SharedLinkVisibility.PASSWORD : "public".equals(readTag) ? SharedLinkVisibility.PUBLIC : "team_only".equals(readTag) ? SharedLinkVisibility.TEAM_ONLY : SharedLinkVisibility.OTHER;
            if (z) {
                return sharedLinkVisibility;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return sharedLinkVisibility;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SharedLinkVisibility sharedLinkVisibility, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$SharedLinkVisibility[sharedLinkVisibility.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "team_only" : "public" : "password" : "no_one");
        }
    }
}
