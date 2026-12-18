package com.dropbox.core.v2.account;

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
public enum SetProfilePhotoError {
    FILE_TYPE_ERROR,
    FILE_SIZE_ERROR,
    DIMENSION_ERROR,
    THUMBNAIL_ERROR,
    TRANSIENT_ERROR,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.account.SetProfilePhotoError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$account$SetProfilePhotoError;

        static {
            int[] iArr = new int[SetProfilePhotoError.values().length];
            $SwitchMap$com$dropbox$core$v2$account$SetProfilePhotoError = iArr;
            try {
                iArr[SetProfilePhotoError.FILE_TYPE_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$account$SetProfilePhotoError[SetProfilePhotoError.FILE_SIZE_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$account$SetProfilePhotoError[SetProfilePhotoError.DIMENSION_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$account$SetProfilePhotoError[SetProfilePhotoError.THUMBNAIL_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$account$SetProfilePhotoError[SetProfilePhotoError.TRANSIENT_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SetProfilePhotoError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SetProfilePhotoError deserialize(f61 f61Var) {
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
            SetProfilePhotoError setProfilePhotoError = "file_type_error".equals(readTag) ? SetProfilePhotoError.FILE_TYPE_ERROR : "file_size_error".equals(readTag) ? SetProfilePhotoError.FILE_SIZE_ERROR : "dimension_error".equals(readTag) ? SetProfilePhotoError.DIMENSION_ERROR : "thumbnail_error".equals(readTag) ? SetProfilePhotoError.THUMBNAIL_ERROR : "transient_error".equals(readTag) ? SetProfilePhotoError.TRANSIENT_ERROR : SetProfilePhotoError.OTHER;
            if (z) {
                return setProfilePhotoError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return setProfilePhotoError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SetProfilePhotoError setProfilePhotoError, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$account$SetProfilePhotoError[setProfilePhotoError.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? "other" : "transient_error" : "thumbnail_error" : "dimension_error" : "file_size_error" : "file_type_error");
        }
    }
}
