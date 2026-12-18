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
public enum SearchMatchType {
    FILENAME,
    CONTENT,
    BOTH;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.SearchMatchType$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$SearchMatchType;

        static {
            int[] iArr = new int[SearchMatchType.values().length];
            $SwitchMap$com$dropbox$core$v2$files$SearchMatchType = iArr;
            try {
                iArr[SearchMatchType.FILENAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchMatchType[SearchMatchType.CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchMatchType[SearchMatchType.BOTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SearchMatchType> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SearchMatchType deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            SearchMatchType searchMatchType;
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
                    searchMatchType = SearchMatchType.FILENAME;
                } else if ("content".equals(readTag)) {
                    searchMatchType = SearchMatchType.CONTENT;
                } else if ("both".equals(readTag)) {
                    searchMatchType = SearchMatchType.BOTH;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return searchMatchType;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return searchMatchType;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SearchMatchType searchMatchType, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SearchMatchType[searchMatchType.ordinal()];
            if (i2 == 1) {
                str = "filename";
            } else if (i2 == 2) {
                str = "content";
            } else {
                if (i2 != 3) {
                    vk0.m9707(searchMatchType, "Unrecognized tag: ");
                    return;
                }
                str = "both";
            }
            w51Var.mo5811(str);
        }
    }
}
