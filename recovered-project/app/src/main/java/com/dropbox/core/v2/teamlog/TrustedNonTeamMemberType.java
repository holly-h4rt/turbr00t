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
public enum TrustedNonTeamMemberType {
    ENTERPRISE_ADMIN,
    MULTI_INSTANCE_ADMIN,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.TrustedNonTeamMemberType$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$TrustedNonTeamMemberType;

        static {
            int[] iArr = new int[TrustedNonTeamMemberType.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$TrustedNonTeamMemberType = iArr;
            try {
                iArr[TrustedNonTeamMemberType.ENTERPRISE_ADMIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$TrustedNonTeamMemberType[TrustedNonTeamMemberType.MULTI_INSTANCE_ADMIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<TrustedNonTeamMemberType> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public TrustedNonTeamMemberType deserialize(f61 f61Var) {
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
            TrustedNonTeamMemberType trustedNonTeamMemberType = "enterprise_admin".equals(readTag) ? TrustedNonTeamMemberType.ENTERPRISE_ADMIN : "multi_instance_admin".equals(readTag) ? TrustedNonTeamMemberType.MULTI_INSTANCE_ADMIN : TrustedNonTeamMemberType.OTHER;
            if (z) {
                return trustedNonTeamMemberType;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return trustedNonTeamMemberType;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(TrustedNonTeamMemberType trustedNonTeamMemberType, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$TrustedNonTeamMemberType[trustedNonTeamMemberType.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? "other" : "multi_instance_admin" : "enterprise_admin");
        }
    }
}
