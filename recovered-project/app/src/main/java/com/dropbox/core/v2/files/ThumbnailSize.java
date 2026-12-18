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
public enum ThumbnailSize {
    W32H32,
    W64H64,
    W128H128,
    W256H256,
    W480H320,
    W640H480,
    W960H640,
    W1024H768,
    W2048H1536;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.ThumbnailSize$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize;

        static {
            int[] iArr = new int[ThumbnailSize.values().length];
            $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize = iArr;
            try {
                iArr[ThumbnailSize.W32H32.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize[ThumbnailSize.W64H64.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize[ThumbnailSize.W128H128.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize[ThumbnailSize.W256H256.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize[ThumbnailSize.W480H320.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize[ThumbnailSize.W640H480.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize[ThumbnailSize.W960H640.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize[ThumbnailSize.W1024H768.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$ThumbnailSize[ThumbnailSize.W2048H1536.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ThumbnailSize> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ThumbnailSize deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            ThumbnailSize thumbnailSize;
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
                if ("w32h32".equals(readTag)) {
                    thumbnailSize = ThumbnailSize.W32H32;
                } else if ("w64h64".equals(readTag)) {
                    thumbnailSize = ThumbnailSize.W64H64;
                } else if ("w128h128".equals(readTag)) {
                    thumbnailSize = ThumbnailSize.W128H128;
                } else if ("w256h256".equals(readTag)) {
                    thumbnailSize = ThumbnailSize.W256H256;
                } else if ("w480h320".equals(readTag)) {
                    thumbnailSize = ThumbnailSize.W480H320;
                } else if ("w640h480".equals(readTag)) {
                    thumbnailSize = ThumbnailSize.W640H480;
                } else if ("w960h640".equals(readTag)) {
                    thumbnailSize = ThumbnailSize.W960H640;
                } else if ("w1024h768".equals(readTag)) {
                    thumbnailSize = ThumbnailSize.W1024H768;
                } else if ("w2048h1536".equals(readTag)) {
                    thumbnailSize = ThumbnailSize.W2048H1536;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return thumbnailSize;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return thumbnailSize;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ThumbnailSize thumbnailSize, w51 w51Var) {
            String str;
            switch (AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$ThumbnailSize[thumbnailSize.ordinal()]) {
                case 1:
                    str = "w32h32";
                    w51Var.mo5811(str);
                    return;
                case 2:
                    str = "w64h64";
                    w51Var.mo5811(str);
                    return;
                case 3:
                    str = "w128h128";
                    w51Var.mo5811(str);
                    return;
                case 4:
                    str = "w256h256";
                    w51Var.mo5811(str);
                    return;
                case 5:
                    str = "w480h320";
                    w51Var.mo5811(str);
                    return;
                case 6:
                    str = "w640h480";
                    w51Var.mo5811(str);
                    return;
                case 7:
                    str = "w960h640";
                    w51Var.mo5811(str);
                    return;
                case 8:
                    str = "w1024h768";
                    w51Var.mo5811(str);
                    return;
                case 9:
                    str = "w2048h1536";
                    w51Var.mo5811(str);
                    return;
                default:
                    vk0.m9707(thumbnailSize, "Unrecognized tag: ");
                    return;
            }
        }
    }
}
