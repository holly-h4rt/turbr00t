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
public enum PaperFolderCreateError {
    INSUFFICIENT_PERMISSIONS,
    OTHER,
    FOLDER_NOT_FOUND,
    INVALID_FOLDER_ID;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.PaperFolderCreateError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$PaperFolderCreateError;

        static {
            int[] iArr = new int[PaperFolderCreateError.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$PaperFolderCreateError = iArr;
            try {
                iArr[PaperFolderCreateError.INSUFFICIENT_PERMISSIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperFolderCreateError[PaperFolderCreateError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperFolderCreateError[PaperFolderCreateError.FOLDER_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperFolderCreateError[PaperFolderCreateError.INVALID_FOLDER_ID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PaperFolderCreateError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PaperFolderCreateError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            PaperFolderCreateError paperFolderCreateError;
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
                    paperFolderCreateError = PaperFolderCreateError.INSUFFICIENT_PERMISSIONS;
                } else if ("other".equals(readTag)) {
                    paperFolderCreateError = PaperFolderCreateError.OTHER;
                } else if ("folder_not_found".equals(readTag)) {
                    paperFolderCreateError = PaperFolderCreateError.FOLDER_NOT_FOUND;
                } else if ("invalid_folder_id".equals(readTag)) {
                    paperFolderCreateError = PaperFolderCreateError.INVALID_FOLDER_ID;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return paperFolderCreateError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return paperFolderCreateError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PaperFolderCreateError paperFolderCreateError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$PaperFolderCreateError[paperFolderCreateError.ordinal()];
            if (i2 == 1) {
                str = "insufficient_permissions";
            } else if (i2 == 2) {
                str = "other";
            } else if (i2 == 3) {
                str = "folder_not_found";
            } else {
                if (i2 != 4) {
                    vk0.m9707(paperFolderCreateError, "Unrecognized tag: ");
                    return;
                }
                str = "invalid_folder_id";
            }
            w51Var.mo5811(str);
        }
    }
}
