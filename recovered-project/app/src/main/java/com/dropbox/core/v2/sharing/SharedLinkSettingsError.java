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
public enum SharedLinkSettingsError {
    INVALID_SETTINGS,
    NOT_AUTHORIZED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.SharedLinkSettingsError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$SharedLinkSettingsError;

        static {
            int[] iArr = new int[SharedLinkSettingsError.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$SharedLinkSettingsError = iArr;
            try {
                iArr[SharedLinkSettingsError.INVALID_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$SharedLinkSettingsError[SharedLinkSettingsError.NOT_AUTHORIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SharedLinkSettingsError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SharedLinkSettingsError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            SharedLinkSettingsError sharedLinkSettingsError;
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
                if ("invalid_settings".equals(readTag)) {
                    sharedLinkSettingsError = SharedLinkSettingsError.INVALID_SETTINGS;
                } else if ("not_authorized".equals(readTag)) {
                    sharedLinkSettingsError = SharedLinkSettingsError.NOT_AUTHORIZED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return sharedLinkSettingsError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return sharedLinkSettingsError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SharedLinkSettingsError sharedLinkSettingsError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$SharedLinkSettingsError[sharedLinkSettingsError.ordinal()];
            if (i2 == 1) {
                str = "invalid_settings";
            } else {
                if (i2 != 2) {
                    vk0.m9707(sharedLinkSettingsError, "Unrecognized tag: ");
                    return;
                }
                str = "not_authorized";
            }
            w51Var.mo5811(str);
        }
    }
}
