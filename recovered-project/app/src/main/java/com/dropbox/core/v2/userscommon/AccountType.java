package com.dropbox.core.v2.userscommon;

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
/* loaded from: classes2.dex */
public enum AccountType {
    BASIC,
    PRO,
    BUSINESS;

    /* compiled from: RBMods */
    /* renamed from: com.dropbox.core.v2.userscommon.AccountType$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dropbox$core$v2$userscommon$AccountType;

        static {
            int[] iArr = new int[AccountType.values().length];
            $SwitchMap$com$dropbox$core$v2$userscommon$AccountType = iArr;
            try {
                iArr[AccountType.BASIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$userscommon$AccountType[AccountType.PRO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dropbox$core$v2$userscommon$AccountType[AccountType.BUSINESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends UnionSerializer<AccountType> {
        public static final Serializer INSTANCE = new Serializer();

        @Override // com.dropbox.core.stone.StoneSerializer
        public AccountType deserialize(f61 f61Var) {
            String readTag;
            boolean z;
            String str;
            AccountType accountType;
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
                if ("basic".equals(readTag)) {
                    accountType = AccountType.BASIC;
                } else if ("pro".equals(readTag)) {
                    accountType = AccountType.PRO;
                } else if ("business".equals(readTag)) {
                    accountType = AccountType.BUSINESS;
                } else {
                    str = "Unknown tag: ".concat(readTag);
                }
                if (z) {
                    return accountType;
                }
                StoneSerializer.skipFields(f61Var);
                StoneSerializer.expectEndObject(f61Var);
                return accountType;
            }
            str = "Required field missing: .tag";
            hb1.m5791(str, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StoneSerializer
        public void serialize(AccountType accountType, w51 w51Var) {
            String str;
            int i2 = AnonymousClass1.$SwitchMap$com$dropbox$core$v2$userscommon$AccountType[accountType.ordinal()];
            if (i2 == 1) {
                str = "basic";
            } else if (i2 == 2) {
                str = "pro";
            } else {
                if (i2 != 3) {
                    vk0.m9707(accountType, "Unrecognized tag: ");
                    return;
                }
                str = "business";
            }
            w51Var.mo5811(str);
        }
    }
}
