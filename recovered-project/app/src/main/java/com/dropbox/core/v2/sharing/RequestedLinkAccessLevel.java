package com.dropbox.core.v2.sharing;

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
public enum RequestedLinkAccessLevel {
    VIEWER,
    EDITOR,
    MAX,
    DEFAULT,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.RequestedLinkAccessLevel$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$RequestedLinkAccessLevel;

        static {
            int[] iArr = new int[RequestedLinkAccessLevel.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$RequestedLinkAccessLevel = iArr;
            try {
                iArr[RequestedLinkAccessLevel.VIEWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RequestedLinkAccessLevel[RequestedLinkAccessLevel.EDITOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RequestedLinkAccessLevel[RequestedLinkAccessLevel.MAX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RequestedLinkAccessLevel[RequestedLinkAccessLevel.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RequestedLinkAccessLevel> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RequestedLinkAccessLevel deserialize(f61 f61Var) {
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
            RequestedLinkAccessLevel requestedLinkAccessLevel = "viewer".equals(readTag) ? RequestedLinkAccessLevel.VIEWER : "editor".equals(readTag) ? RequestedLinkAccessLevel.EDITOR : "max".equals(readTag) ? RequestedLinkAccessLevel.MAX : "default".equals(readTag) ? RequestedLinkAccessLevel.DEFAULT : RequestedLinkAccessLevel.OTHER;
            if (z) {
                return requestedLinkAccessLevel;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return requestedLinkAccessLevel;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RequestedLinkAccessLevel requestedLinkAccessLevel, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$RequestedLinkAccessLevel[requestedLinkAccessLevel.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "default" : "max" : "editor" : "viewer");
        }
    }
}
