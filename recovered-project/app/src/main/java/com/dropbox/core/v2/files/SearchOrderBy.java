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
public enum SearchOrderBy {
    RELEVANCE,
    LAST_MODIFIED_TIME,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.SearchOrderBy$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$SearchOrderBy;

        static {
            int[] iArr = new int[SearchOrderBy.values().length];
            $SwitchMap$com$dropbox$core$v2$files$SearchOrderBy = iArr;
            try {
                iArr[SearchOrderBy.RELEVANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$files$SearchOrderBy[SearchOrderBy.LAST_MODIFIED_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<SearchOrderBy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public SearchOrderBy deserialize(f61 f61Var) {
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
            SearchOrderBy searchOrderBy = "relevance".equals(readTag) ? SearchOrderBy.RELEVANCE : "last_modified_time".equals(readTag) ? SearchOrderBy.LAST_MODIFIED_TIME : SearchOrderBy.OTHER;
            if (z) {
                return searchOrderBy;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return searchOrderBy;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(SearchOrderBy searchOrderBy, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$SearchOrderBy[searchOrderBy.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "last_modified_time" : "relevance");
        }
    }
}
