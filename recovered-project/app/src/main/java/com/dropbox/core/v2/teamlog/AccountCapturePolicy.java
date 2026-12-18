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
public enum AccountCapturePolicy {
    ALL_USERS,
    DISABLED,
    INVITED_USERS,
    PREVENT_PERSONAL_CREATION,
    OTHER;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.teamlog.AccountCapturePolicy$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$teamlog$AccountCapturePolicy;

        static {
            int[] iArr = new int[AccountCapturePolicy.values().length];
            $SwitchMap$com$dropbox$core$v2$teamlog$AccountCapturePolicy = iArr;
            try {
                iArr[AccountCapturePolicy.ALL_USERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AccountCapturePolicy[AccountCapturePolicy.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AccountCapturePolicy[AccountCapturePolicy.INVITED_USERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$teamlog$AccountCapturePolicy[AccountCapturePolicy.PREVENT_PERSONAL_CREATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AccountCapturePolicy> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AccountCapturePolicy deserialize(f61 f61Var) {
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
            AccountCapturePolicy accountCapturePolicy = "all_users".equals(readTag) ? AccountCapturePolicy.ALL_USERS : "disabled".equals(readTag) ? AccountCapturePolicy.DISABLED : "invited_users".equals(readTag) ? AccountCapturePolicy.INVITED_USERS : "prevent_personal_creation".equals(readTag) ? AccountCapturePolicy.PREVENT_PERSONAL_CREATION : AccountCapturePolicy.OTHER;
            if (z) {
                return accountCapturePolicy;
            }
            StoneSerializer.skipFields(f61Var);
            StoneSerializer.expectEndObject(f61Var);
            return accountCapturePolicy;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AccountCapturePolicy accountCapturePolicy, w51 w51Var) {
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$teamlog$AccountCapturePolicy[accountCapturePolicy.ordinal()];
            w51Var.mo5811(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "other" : "prevent_personal_creation" : "invited_users" : "disabled" : "all_users");
        }
    }
}
