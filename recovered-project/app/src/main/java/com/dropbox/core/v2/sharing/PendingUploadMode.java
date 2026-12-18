package com.dropbox.core.v2.sharing;

import acr.browser.lightning.view.BookmarksWriter;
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
public enum PendingUploadMode {
    FILE,
    FOLDER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.sharing.PendingUploadMode$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$sharing$PendingUploadMode;

        static {
            int[] iArr = new int[PendingUploadMode.values().length];
            $SwitchMap$com$dropbox$core$v2$sharing$PendingUploadMode = iArr;
            try {
                iArr[PendingUploadMode.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$sharing$PendingUploadMode[PendingUploadMode.FOLDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PendingUploadMode> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PendingUploadMode deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            PendingUploadMode pendingUploadMode;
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
                if ("file".equals(readTag)) {
                    pendingUploadMode = PendingUploadMode.FILE;
                } else if (BookmarksWriter.FOLDER.equals(readTag)) {
                    pendingUploadMode = PendingUploadMode.FOLDER;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return pendingUploadMode;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return pendingUploadMode;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PendingUploadMode pendingUploadMode, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$sharing$PendingUploadMode[pendingUploadMode.ordinal()];
            if (i2 == 1) {
                str = "file";
            } else {
                if (i2 != 2) {
                    vk0.m9707(pendingUploadMode, "Unrecognized tag: ");
                    return;
                }
                str = BookmarksWriter.FOLDER;
            }
            w51Var.mo5811(str);
        }
    }
}
