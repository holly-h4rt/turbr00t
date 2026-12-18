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
public enum PaperDocUpdatePolicy {
    APPEND,
    PREPEND,
    OVERWRITE_ALL,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.paper.PaperDocUpdatePolicy$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdatePolicy;

        static {
            int[] iArr = new int[PaperDocUpdatePolicy.values().length];
            $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdatePolicy = iArr;
            try {
                iArr[PaperDocUpdatePolicy.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdatePolicy[PaperDocUpdatePolicy.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdatePolicy[PaperDocUpdatePolicy.OVERWRITE_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PaperDocUpdatePolicy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PaperDocUpdatePolicy deserialize(f61 f61Var) {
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
            PaperDocUpdatePolicy paperDocUpdatePolicy = "append".equals(readTag) ? PaperDocUpdatePolicy.APPEND : "prepend".equals(readTag) ? PaperDocUpdatePolicy.PREPEND : "overwrite_all".equals(readTag) ? PaperDocUpdatePolicy.OVERWRITE_ALL : PaperDocUpdatePolicy.OTHER;
            if (z) {
                return paperDocUpdatePolicy;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return paperDocUpdatePolicy;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PaperDocUpdatePolicy paperDocUpdatePolicy, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$paper$PaperDocUpdatePolicy[paperDocUpdatePolicy.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? "other" : "overwrite_all" : "prepend" : "append");
        }
    }
}
