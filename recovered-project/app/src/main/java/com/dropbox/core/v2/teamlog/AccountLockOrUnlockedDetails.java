package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AccountState;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AccountLockOrUnlockedDetails {
    protected final AccountState newValue;
    protected final AccountState previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<AccountLockOrUnlockedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AccountLockOrUnlockedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AccountLockOrUnlockedDetails accountLockOrUnlockedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccountState accountState = null;
                AccountState accountState2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("previous_value".equals(mo4081)) {
                        accountState = AccountState.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("new_value".equals(mo4081)) {
                        accountState2 = AccountState.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accountState == null) {
                    m5288 = "Required field \"previous_value\" missing.";
                } else {
                    if (accountState2 != null) {
                        accountLockOrUnlockedDetails = new AccountLockOrUnlockedDetails(accountState, accountState2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(accountLockOrUnlockedDetails, accountLockOrUnlockedDetails.toStringMultiline());
                        return accountLockOrUnlockedDetails;
                    }
                    m5288 = "Required field \"new_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return accountLockOrUnlockedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AccountLockOrUnlockedDetails accountLockOrUnlockedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("previous_value");
            AccountState.Serializer serializer = AccountState.Serializer.INSTANCE;
            serializer.serialize(accountLockOrUnlockedDetails.previousValue, w51Var);
            w51Var.mo5803("new_value");
            serializer.serialize(accountLockOrUnlockedDetails.newValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AccountLockOrUnlockedDetails(AccountState accountState, AccountState accountState2) {
        if (accountState == null) {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
        this.previousValue = accountState;
        if (accountState2 != null) {
            this.newValue = accountState2;
        } else {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        AccountLockOrUnlockedDetails accountLockOrUnlockedDetails;
        AccountState accountState;
        AccountState accountState2;
        AccountState accountState3;
        AccountState accountState4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((accountState = this.previousValue) == (accountState2 = (accountLockOrUnlockedDetails = (AccountLockOrUnlockedDetails) obj).previousValue) || accountState.equals(accountState2)) && ((accountState3 = this.newValue) == (accountState4 = accountLockOrUnlockedDetails.newValue) || accountState3.equals(accountState4));
        }
        return true;
    }

    public AccountState getNewValue() {
        return this.newValue;
    }

    public AccountState getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousValue, this.newValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
