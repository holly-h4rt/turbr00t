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
public enum DocLookupError {
    INSUFFICIENT_PERMISSIONS,
    OTHER,
    DOC_NOT_FOUND;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.DocLookupError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$DocLookupError;

        static {
            int[] iArr = new int[DocLookupError.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$DocLookupError = iArr;
            try {
                iArr[DocLookupError.INSUFFICIENT_PERMISSIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$DocLookupError[DocLookupError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$DocLookupError[DocLookupError.DOC_NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DocLookupError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DocLookupError deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            DocLookupError docLookupError;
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
                    docLookupError = DocLookupError.INSUFFICIENT_PERMISSIONS;
                } else if ("other".equals(readTag)) {
                    docLookupError = DocLookupError.OTHER;
                } else if ("doc_not_found".equals(readTag)) {
                    docLookupError = DocLookupError.DOC_NOT_FOUND;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return docLookupError;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return docLookupError;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DocLookupError docLookupError, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$DocLookupError[docLookupError.ordinal()];
            if (i2 == 1) {
                str = "insufficient_permissions";
            } else if (i2 == 2) {
                str = "other";
            } else {
                if (i2 != 3) {
                    vk0.m9707(docLookupError, "Unrecognized tag: ");
                    return;
                }
                str = "doc_not_found";
            }
            w51Var.mo5811(str);
        }
    }
}
