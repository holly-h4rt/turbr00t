package com.dropbox.core.v2.sharing;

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
public enum RequestedVisibility {
    PUBLIC,
    TEAM_ONLY,
    PASSWORD;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.RequestedVisibility$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$RequestedVisibility;

        static {
            int[] iArr = new int[RequestedVisibility.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$RequestedVisibility = iArr;
            try {
                iArr[RequestedVisibility.PUBLIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RequestedVisibility[RequestedVisibility.TEAM_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RequestedVisibility[RequestedVisibility.PASSWORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RequestedVisibility> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RequestedVisibility deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            RequestedVisibility requestedVisibility;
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
                if ("public".equals(readTag)) {
                    requestedVisibility = RequestedVisibility.PUBLIC;
                } else if ("team_only".equals(readTag)) {
                    requestedVisibility = RequestedVisibility.TEAM_ONLY;
                } else if ("password".equals(readTag)) {
                    requestedVisibility = RequestedVisibility.PASSWORD;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return requestedVisibility;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return requestedVisibility;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RequestedVisibility requestedVisibility, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$RequestedVisibility[requestedVisibility.ordinal()];
            if (i2 == 1) {
                str = "public";
            } else if (i2 == 2) {
                str = "team_only";
            } else {
                if (i2 != 3) {
                    vk0.m9707(requestedVisibility, "Unrecognized tag: ");
                    return;
                }
                str = "password";
            }
            w51Var.mo5811(str);
        }
    }
}
