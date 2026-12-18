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
public enum DeleteBatchError {
    TOO_MANY_WRITE_OPERATIONS,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.files.DeleteBatchError$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$files$DeleteBatchError;

        static {
            int[] iArr = new int[DeleteBatchError.values().length];
            $SwitchMap$com$dropbox$core$v2$files$DeleteBatchError = iArr;
            try {
                iArr[DeleteBatchError.TOO_MANY_WRITE_OPERATIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<DeleteBatchError> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public DeleteBatchError deserialize(f61 f61Var) {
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
            DeleteBatchError deleteBatchError = "too_many_write_operations".equals(readTag) ? DeleteBatchError.TOO_MANY_WRITE_OPERATIONS : DeleteBatchError.OTHER;
            if (z) {
                return deleteBatchError;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return deleteBatchError;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(DeleteBatchError deleteBatchError, w51 w51Var) {
            w51Var.mo5811(AnonymousClass1.$SwitchMap$com$dropbox$core$v2$files$DeleteBatchError[deleteBatchError.ordinal()] != 1 ? "other" : "too_many_write_operations");
        }
    }
}
