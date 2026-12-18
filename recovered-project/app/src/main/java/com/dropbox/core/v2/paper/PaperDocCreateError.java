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
public enum PaperDocCreateError {
    INSUFFICIENT_PERMISSIONS,
    OTHER,
    CONTENT_MALFORMED,
    FOLDER_NOT_FOUND,
    DOC_LENGTH_EXCEEDED,
    IMAGE_SIZE_EXCEEDED;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.PaperDocCreateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$PaperDocCreateError;

        static {
            int[] iArr = new int[PaperDocCreateError.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$PaperDocCreateError = iArr;
            try {
                iArr[PaperDocCreateError.INSUFFICIENT_PERMISSIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocCreateError[PaperDocCreateError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocCreateError[PaperDocCreateError.CONTENT_MALFORMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocCreateError[PaperDocCreateError.FOLDER_NOT_FOUND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocCreateError[PaperDocCreateError.DOC_LENGTH_EXCEEDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocCreateError[PaperDocCreateError.IMAGE_SIZE_EXCEEDED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PaperDocCreateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PaperDocCreateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            PaperDocCreateError paperDocCreateError;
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
                    paperDocCreateError = PaperDocCreateError.INSUFFICIENT_PERMISSIONS;
                } else if ("other".equals(readTag)) {
                    paperDocCreateError = PaperDocCreateError.OTHER;
                } else if ("content_malformed".equals(readTag)) {
                    paperDocCreateError = PaperDocCreateError.CONTENT_MALFORMED;
                } else if ("folder_not_found".equals(readTag)) {
                    paperDocCreateError = PaperDocCreateError.FOLDER_NOT_FOUND;
                } else if ("doc_length_exceeded".equals(readTag)) {
                    paperDocCreateError = PaperDocCreateError.DOC_LENGTH_EXCEEDED;
                } else if ("image_size_exceeded".equals(readTag)) {
                    paperDocCreateError = PaperDocCreateError.IMAGE_SIZE_EXCEEDED;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return paperDocCreateError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return paperDocCreateError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PaperDocCreateError paperDocCreateError, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$PaperDocCreateError[paperDocCreateError.ordinal()]) {
                case 1:
                    str = "insufficient_permissions";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "other";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "content_malformed";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "folder_not_found";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "doc_length_exceeded";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "image_size_exceeded";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(paperDocCreateError, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
