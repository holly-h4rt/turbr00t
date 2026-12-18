package com.dropbox.core.v2.paper;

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
public enum PaperDocUpdateError {
    INSUFFICIENT_PERMISSIONS,
    OTHER,
    DOC_NOT_FOUND,
    CONTENT_MALFORMED,
    REVISION_MISMATCH,
    DOC_LENGTH_EXCEEDED,
    IMAGE_SIZE_EXCEEDED,
    DOC_ARCHIVED,
    DOC_DELETED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.PaperDocUpdateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError;

        static {
            int[] iArr = new int[PaperDocUpdateError.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError = iArr;
            try {
                iArr[PaperDocUpdateError.INSUFFICIENT_PERMISSIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError[PaperDocUpdateError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError[PaperDocUpdateError.DOC_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError[PaperDocUpdateError.CONTENT_MALFORMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError[PaperDocUpdateError.REVISION_MISMATCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError[PaperDocUpdateError.DOC_LENGTH_EXCEEDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError[PaperDocUpdateError.IMAGE_SIZE_EXCEEDED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError[PaperDocUpdateError.DOC_ARCHIVED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError[PaperDocUpdateError.DOC_DELETED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PaperDocUpdateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PaperDocUpdateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            PaperDocUpdateError paperDocUpdateError;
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
                    paperDocUpdateError = PaperDocUpdateError.INSUFFICIENT_PERMISSIONS;
                } else if ("other".equals(readTag)) {
                    paperDocUpdateError = PaperDocUpdateError.OTHER;
                } else if ("doc_not_found".equals(readTag)) {
                    paperDocUpdateError = PaperDocUpdateError.DOC_NOT_FOUND;
                } else if ("content_malformed".equals(readTag)) {
                    paperDocUpdateError = PaperDocUpdateError.CONTENT_MALFORMED;
                } else if ("revision_mismatch".equals(readTag)) {
                    paperDocUpdateError = PaperDocUpdateError.REVISION_MISMATCH;
                } else if ("doc_length_exceeded".equals(readTag)) {
                    paperDocUpdateError = PaperDocUpdateError.DOC_LENGTH_EXCEEDED;
                } else if ("image_size_exceeded".equals(readTag)) {
                    paperDocUpdateError = PaperDocUpdateError.IMAGE_SIZE_EXCEEDED;
                } else if ("doc_archived".equals(readTag)) {
                    paperDocUpdateError = PaperDocUpdateError.DOC_ARCHIVED;
                } else if ("doc_deleted".equals(readTag)) {
                    paperDocUpdateError = PaperDocUpdateError.DOC_DELETED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return paperDocUpdateError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return paperDocUpdateError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PaperDocUpdateError paperDocUpdateError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdateError[paperDocUpdateError.ordinal()]) {
                case 1:
                    str = "insufficient_permissions";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "doc_not_found";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "content_malformed";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "revision_mismatch";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "doc_length_exceeded";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "image_size_exceeded";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "doc_archived";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "doc_deleted";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(paperDocUpdateError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
