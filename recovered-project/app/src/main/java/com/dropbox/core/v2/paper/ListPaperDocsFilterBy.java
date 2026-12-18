package com.dropbox.core.v2.paper;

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
public enum ListPaperDocsFilterBy {
    DOCS_ACCESSED,
    DOCS_CREATED,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.ListPaperDocsFilterBy$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$ListPaperDocsFilterBy;

        static {
            int[] iArr = new int[ListPaperDocsFilterBy.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$ListPaperDocsFilterBy = iArr;
            try {
                iArr[ListPaperDocsFilterBy.DOCS_ACCESSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$ListPaperDocsFilterBy[ListPaperDocsFilterBy.DOCS_CREATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<ListPaperDocsFilterBy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ListPaperDocsFilterBy deserialize(f61 f61Var) {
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
            ListPaperDocsFilterBy listPaperDocsFilterBy = "docs_accessed".equals(readTag) ? ListPaperDocsFilterBy.DOCS_ACCESSED : "docs_created".equals(readTag) ? ListPaperDocsFilterBy.DOCS_CREATED : ListPaperDocsFilterBy.OTHER;
            if (z) {
                return listPaperDocsFilterBy;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return listPaperDocsFilterBy;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ListPaperDocsFilterBy listPaperDocsFilterBy, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$ListPaperDocsFilterBy[listPaperDocsFilterBy.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "docs_created" : "docs_accessed");
        }
    }
}
