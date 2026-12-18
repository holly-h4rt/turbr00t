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
public enum RevokeDeviceSessionError {
    DEVICE_SESSION_NOT_FOUND,
    MEMBER_NOT_FOUND,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.team.RevokeDeviceSessionError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionError;

        static {
            int[] iArr = new int[RevokeDeviceSessionError.values().length];
            $SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionError = iArr;
            try {
                iArr[RevokeDeviceSessionError.DEVICE_SESSION_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionError[RevokeDeviceSessionError.MEMBER_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<RevokeDeviceSessionError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public RevokeDeviceSessionError deserialize(f61 f61Var) {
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
            RevokeDeviceSessionError revokeDeviceSessionError = "device_session_not_found".equals(readTag) ? RevokeDeviceSessionError.DEVICE_SESSION_NOT_FOUND : "member_not_found".equals(readTag) ? RevokeDeviceSessionError.MEMBER_NOT_FOUND : RevokeDeviceSessionError.OTHER;
            if (z) {
                return revokeDeviceSessionError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return revokeDeviceSessionError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(RevokeDeviceSessionError revokeDeviceSessionError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$team$RevokeDeviceSessionError[revokeDeviceSessionError.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "member_not_found" : "device_session_not_found");
        }
    }
}
