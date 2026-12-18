package com.dropbox.core.v2.files;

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
public enum UploadSessionStartError {
    CONCURRENT_SESSION_DATA_NOT_ALLOWED,
    CONCURRENT_SESSION_CLOSE_NOT_ALLOWED,
    PAYLOAD_TOO_LARGE,
    CONTENT_HASH_MISMATCH,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.UploadSessionStartError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$UploadSessionStartError;

        static {
            int[] iArr = new int[UploadSessionStartError.values().length];
            $SwitchMap$com$dropbox$core$v2$files$UploadSessionStartError = iArr;
            try {
                iArr[UploadSessionStartError.CONCURRENT_SESSION_DATA_NOT_ALLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionStartError[UploadSessionStartError.CONCURRENT_SESSION_CLOSE_NOT_ALLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionStartError[UploadSessionStartError.PAYLOAD_TOO_LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$UploadSessionStartError[UploadSessionStartError.CONTENT_HASH_MISMATCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<UploadSessionStartError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public UploadSessionStartError deserialize(f61 f61Var) {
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
            UploadSessionStartError uploadSessionStartError = "concurrent_session_data_not_allowed".equals(readTag) ? UploadSessionStartError.CONCURRENT_SESSION_DATA_NOT_ALLOWED : "concurrent_session_close_not_allowed".equals(readTag) ? UploadSessionStartError.CONCURRENT_SESSION_CLOSE_NOT_ALLOWED : "payload_too_large".equals(readTag) ? UploadSessionStartError.PAYLOAD_TOO_LARGE : "content_hash_mismatch".equals(readTag) ? UploadSessionStartError.CONTENT_HASH_MISMATCH : UploadSessionStartError.OTHER;
            if (z) {
                return uploadSessionStartError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return uploadSessionStartError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(UploadSessionStartError uploadSessionStartError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$UploadSessionStartError[uploadSessionStartError.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "content_hash_mismatch" : "payload_too_large" : "concurrent_session_close_not_allowed" : "concurrent_session_data_not_allowed");
        }
    }
}
