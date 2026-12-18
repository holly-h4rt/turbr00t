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
public enum RevokeSharedLinkError {
    SHARED_LINK_NOT_FOUND,
    SHARED_LINK_ACCESS_DENIED,
    UNSUPPORTED_LINK_TYPE,
    OTHER,
    SHARED_LINK_MALFORMED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.RevokeSharedLinkError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$RevokeSharedLinkError;

        static {
            int[] iArr = new int[RevokeSharedLinkError.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$RevokeSharedLinkError = iArr;
            try {
                iArr[RevokeSharedLinkError.SHARED_LINK_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RevokeSharedLinkError[RevokeSharedLinkError.SHARED_LINK_ACCESS_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RevokeSharedLinkError[RevokeSharedLinkError.UNSUPPORTED_LINK_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RevokeSharedLinkError[RevokeSharedLinkError.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$RevokeSharedLinkError[RevokeSharedLinkError.SHARED_LINK_MALFORMED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RevokeSharedLinkError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RevokeSharedLinkError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            RevokeSharedLinkError revokeSharedLinkError;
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
                if ("shared_link_not_found".equals(readTag)) {
                    revokeSharedLinkError = RevokeSharedLinkError.SHARED_LINK_NOT_FOUND;
                } else if ("shared_link_access_denied".equals(readTag)) {
                    revokeSharedLinkError = RevokeSharedLinkError.SHARED_LINK_ACCESS_DENIED;
                } else if ("unsupported_link_type".equals(readTag)) {
                    revokeSharedLinkError = RevokeSharedLinkError.UNSUPPORTED_LINK_TYPE;
                } else if ("other".equals(readTag)) {
                    revokeSharedLinkError = RevokeSharedLinkError.OTHER;
                } else if ("shared_link_malformed".equals(readTag)) {
                    revokeSharedLinkError = RevokeSharedLinkError.SHARED_LINK_MALFORMED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return revokeSharedLinkError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return revokeSharedLinkError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RevokeSharedLinkError revokeSharedLinkError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$RevokeSharedLinkError[revokeSharedLinkError.ordinal()];
            if (i2 == 1) {
                str = "shared_link_not_found";
            } else if (i2 == 2) {
                str = "shared_link_access_denied";
            } else if (i2 == 3) {
                str = "unsupported_link_type";
            } else if (i2 == 4) {
                str = "other";
            } else {
                if (i2 != 5) {
                    vk0.m9707(revokeSharedLinkError, "Unrecognized tag: ");
                    return;
                }
                str = "shared_link_malformed";
            }
            w51Var.mo5811(str);
        }
    }
}
