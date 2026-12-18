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
public enum ChangeLinkExpirationPolicy {
    ALLOWED,
    NOT_ALLOWED,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.ChangeLinkExpirationPolicy$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$ChangeLinkExpirationPolicy;

        static {
            int[] iArr = new int[ChangeLinkExpirationPolicy.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$ChangeLinkExpirationPolicy = iArr;
            try {
                iArr[ChangeLinkExpirationPolicy.ALLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$ChangeLinkExpirationPolicy[ChangeLinkExpirationPolicy.NOT_ALLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<ChangeLinkExpirationPolicy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public ChangeLinkExpirationPolicy deserialize(f61 f61Var) {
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
            ChangeLinkExpirationPolicy changeLinkExpirationPolicy = "allowed".equals(readTag) ? ChangeLinkExpirationPolicy.ALLOWED : "not_allowed".equals(readTag) ? ChangeLinkExpirationPolicy.NOT_ALLOWED : ChangeLinkExpirationPolicy.OTHER;
            if (z) {
                return changeLinkExpirationPolicy;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return changeLinkExpirationPolicy;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(ChangeLinkExpirationPolicy changeLinkExpirationPolicy, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$ChangeLinkExpirationPolicy[changeLinkExpirationPolicy.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "not_allowed" : "allowed");
        }
    }
}
