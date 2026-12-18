package com.dropbox.core.v2.async;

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
public enum PollEmptyResult {
    IN_PROGRESS,
    COMPLETE;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.async.PollEmptyResult$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$async$PollEmptyResult;

        static {
            int[] iArr = new int[PollEmptyResult.values().length];
            $SwitchMap$com$dropbox$core$v2$async$PollEmptyResult = iArr;
            try {
                iArr[PollEmptyResult.IN_PROGRESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$async$PollEmptyResult[PollEmptyResult.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Serializer extends UnionSerializer<PollEmptyResult> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public PollEmptyResult deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            PollEmptyResult pollEmptyResult;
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
                if ("in_progress".equals(readTag)) {
                    pollEmptyResult = PollEmptyResult.IN_PROGRESS;
                } else if ("complete".equals(readTag)) {
                    pollEmptyResult = PollEmptyResult.COMPLETE;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return pollEmptyResult;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return pollEmptyResult;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(PollEmptyResult pollEmptyResult, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$async$PollEmptyResult[pollEmptyResult.ordinal()];
            if (i2 == 1) {
                str = "in_progress";
            } else {
                if (i2 != 2) {
                    vk0.m9707(pollEmptyResult, "Unrecognized tag: ");
                    return;
                }
                str = "complete";
            }
            w51Var.mo5811(str);
        }
    }
}
