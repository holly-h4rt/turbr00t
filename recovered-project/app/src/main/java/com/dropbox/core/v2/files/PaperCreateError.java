package com.dropbox.core.v2.files;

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
public enum PaperCreateError {
    INSUFFICIENT_PERMISSIONS,
    CONTENT_MALFORMED,
    DOC_LENGTH_EXCEEDED,
    IMAGE_SIZE_EXCEEDED,
    OTHER,
    INVALID_PATH,
    EMAIL_UNVERIFIED,
    INVALID_FILE_EXTENSION,
    PAPER_DISABLED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.PaperCreateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$PaperCreateError;

        static {
            int[] iArr = new int[PaperCreateError.values().length];
            $SwitchMap$com$dropbox$core$v2$files$PaperCreateError = iArr;
            try {
                iArr[PaperCreateError.INSUFFICIENT_PERMISSIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperCreateError[PaperCreateError.CONTENT_MALFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperCreateError[PaperCreateError.DOC_LENGTH_EXCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperCreateError[PaperCreateError.IMAGE_SIZE_EXCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperCreateError[PaperCreateError.OTHER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperCreateError[PaperCreateError.INVALID_PATH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperCreateError[PaperCreateError.EMAIL_UNVERIFIED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperCreateError[PaperCreateError.INVALID_FILE_EXTENSION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$PaperCreateError[PaperCreateError.PAPER_DISABLED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PaperCreateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PaperCreateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            PaperCreateError paperCreateError;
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
                if ("insufficient_permissions".equals(readTag)) {
                    paperCreateError = PaperCreateError.INSUFFICIENT_PERMISSIONS;
                } else if ("content_malformed".equals(readTag)) {
                    paperCreateError = PaperCreateError.CONTENT_MALFORMED;
                } else if ("doc_length_exceeded".equals(readTag)) {
                    paperCreateError = PaperCreateError.DOC_LENGTH_EXCEEDED;
                } else if ("image_size_exceeded".equals(readTag)) {
                    paperCreateError = PaperCreateError.IMAGE_SIZE_EXCEEDED;
                } else if ("other".equals(readTag)) {
                    paperCreateError = PaperCreateError.OTHER;
                } else if ("invalid_path".equals(readTag)) {
                    paperCreateError = PaperCreateError.INVALID_PATH;
                } else if ("email_unverified".equals(readTag)) {
                    paperCreateError = PaperCreateError.EMAIL_UNVERIFIED;
                } else if ("invalid_file_extension".equals(readTag)) {
                    paperCreateError = PaperCreateError.INVALID_FILE_EXTENSION;
                } else if ("paper_disabled".equals(readTag)) {
                    paperCreateError = PaperCreateError.PAPER_DISABLED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return paperCreateError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return paperCreateError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PaperCreateError paperCreateError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$PaperCreateError[paperCreateError.ordinal()]) {
                case 1:
                    str = "insufficient_permissions";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "content_malformed";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "doc_length_exceeded";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "image_size_exceeded";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "invalid_path";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "email_unverified";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "invalid_file_extension";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "paper_disabled";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(paperCreateError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
