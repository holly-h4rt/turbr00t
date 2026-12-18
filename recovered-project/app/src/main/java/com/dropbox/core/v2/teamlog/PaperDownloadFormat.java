package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.UnionSerializer;
import i.cu1;
import i.f61;
import i.hb1;
import i.o61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public enum PaperDownloadFormat {
    DOCX,
    HTML,
    MARKDOWN,
    PDF,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.PaperDownloadFormat$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$PaperDownloadFormat;

        static {
            int[] iArr = new int[PaperDownloadFormat.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$PaperDownloadFormat = iArr;
            try {
                iArr[PaperDownloadFormat.DOCX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$PaperDownloadFormat[PaperDownloadFormat.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$PaperDownloadFormat[PaperDownloadFormat.MARKDOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$PaperDownloadFormat[PaperDownloadFormat.PDF.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<PaperDownloadFormat> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PaperDownloadFormat deserialize(f61 f61Var) {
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
            PaperDownloadFormat paperDownloadFormat = "docx".equals(readTag) ? PaperDownloadFormat.DOCX : "html".equals(readTag) ? PaperDownloadFormat.HTML : "markdown".equals(readTag) ? PaperDownloadFormat.MARKDOWN : "pdf".equals(readTag) ? PaperDownloadFormat.PDF : PaperDownloadFormat.OTHER;
            if (z) {
                return paperDownloadFormat;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return paperDownloadFormat;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PaperDownloadFormat paperDownloadFormat, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$PaperDownloadFormat[paperDownloadFormat.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "pdf" : "markdown" : "html" : "docx");
        }
    }
}
