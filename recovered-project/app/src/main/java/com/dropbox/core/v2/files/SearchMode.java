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
public enum SearchMode {
    FILENAME,
    FILENAME_AND_CONTENT,
    DELETED_FILENAME;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.SearchMode$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$SearchMode;

        static {
            int[] iArr = new int[SearchMode.values().length];
            $SwitchMap$com$dropbox$core$v2$files$SearchMode = iArr;
            try {
                iArr[SearchMode.FILENAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchMode[SearchMode.FILENAME_AND_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchMode[SearchMode.DELETED_FILENAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SearchMode> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SearchMode deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            SearchMode searchMode;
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
                if ("filename".equals(readTag)) {
                    searchMode = SearchMode.FILENAME;
                } else if ("filename_and_content".equals(readTag)) {
                    searchMode = SearchMode.FILENAME_AND_CONTENT;
                } else if ("deleted_filename".equals(readTag)) {
                    searchMode = SearchMode.DELETED_FILENAME;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return searchMode;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return searchMode;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SearchMode searchMode, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SearchMode[searchMode.ordinal()];
            if (i2 == 1) {
                str = "filename";
            } else if (i2 == 2) {
                str = "filename_and_content";
            } else {
                if (i2 != 3) {
                    vk0.m9707(searchMode, "Unrecognized tag: ");
                    return;
                }
                str = "deleted_filename";
            }
            w51Var.mo5811(str);
        }
    }
}
