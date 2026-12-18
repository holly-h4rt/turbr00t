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
public enum SearchMatchTypeV2 {
    FILENAME,
    FILE_CONTENT,
    FILENAME_AND_CONTENT,
    IMAGE_CONTENT,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.SearchMatchTypeV2$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$SearchMatchTypeV2;

        static {
            int[] iArr = new int[SearchMatchTypeV2.values().length];
            $SwitchMap$com$dropbox$core$v2$files$SearchMatchTypeV2 = iArr;
            try {
                iArr[SearchMatchTypeV2.FILENAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchMatchTypeV2[SearchMatchTypeV2.FILE_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchMatchTypeV2[SearchMatchTypeV2.FILENAME_AND_CONTENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchMatchTypeV2[SearchMatchTypeV2.IMAGE_CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SearchMatchTypeV2> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SearchMatchTypeV2 deserialize(f61 f61Var) {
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
            SearchMatchTypeV2 searchMatchTypeV2 = "filename".equals(readTag) ? SearchMatchTypeV2.FILENAME : "file_content".equals(readTag) ? SearchMatchTypeV2.FILE_CONTENT : "filename_and_content".equals(readTag) ? SearchMatchTypeV2.FILENAME_AND_CONTENT : "image_content".equals(readTag) ? SearchMatchTypeV2.IMAGE_CONTENT : SearchMatchTypeV2.OTHER;
            if (z) {
                return searchMatchTypeV2;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return searchMatchTypeV2;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SearchMatchTypeV2 searchMatchTypeV2, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SearchMatchTypeV2[searchMatchTypeV2.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "image_content" : "filename_and_content" : "file_content" : "filename");
        }
    }
}
