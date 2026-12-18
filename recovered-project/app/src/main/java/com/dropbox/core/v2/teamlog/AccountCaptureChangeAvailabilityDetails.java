package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AccountCaptureAvailability;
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
public class AccountCaptureChangeAvailabilityDetails {
    protected final AccountCaptureAvailability newValue;
    protected final AccountCaptureAvailability previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<AccountCaptureChangeAvailabilityDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AccountCaptureChangeAvailabilityDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AccountCaptureChangeAvailabilityDetails accountCaptureChangeAvailabilityDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                AccountCaptureAvailability accountCaptureAvailability = null;
                AccountCaptureAvailability accountCaptureAvailability2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        accountCaptureAvailability = AccountCaptureAvailability.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        accountCaptureAvailability2 = (AccountCaptureAvailability) StoneSerializers.nullable(AccountCaptureAvailability.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (accountCaptureAvailability != null) {
                    accountCaptureChangeAvailabilityDetails = new AccountCaptureChangeAvailabilityDetails(accountCaptureAvailability, accountCaptureAvailability2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(accountCaptureChangeAvailabilityDetails, accountCaptureChangeAvailabilityDetails.toStringMultiline());
                    return accountCaptureChangeAvailabilityDetails;
                }
                m5288 = "Required field \"new_value\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return accountCaptureChangeAvailabilityDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AccountCaptureChangeAvailabilityDetails accountCaptureChangeAvailabilityDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            AccountCaptureAvailability.Serializer serializer = AccountCaptureAvailability.Serializer.INSTANCE;
            serializer.serialize(accountCaptureChangeAvailabilityDetails.newValue, w51Var);
            if (accountCaptureChangeAvailabilityDetails.previousValue != null) {
                w51Var.mo5803("previous_value");
                StoneSerializers.nullable(serializer).serialize((StoneSerializer) accountCaptureChangeAvailabilityDetails.previousValue, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AccountCaptureChangeAvailabilityDetails(AccountCaptureAvailability accountCaptureAvailability) {
        this(accountCaptureAvailability, null);
    }

    public AccountCaptureChangeAvailabilityDetails(AccountCaptureAvailability accountCaptureAvailability, AccountCaptureAvailability accountCaptureAvailability2) {
        if (accountCaptureAvailability == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = accountCaptureAvailability;
        this.previousValue = accountCaptureAvailability2;
    }

    public boolean equals(Object obj) {
        AccountCaptureChangeAvailabilityDetails accountCaptureChangeAvailabilityDetails;
        AccountCaptureAvailability accountCaptureAvailability;
        AccountCaptureAvailability accountCaptureAvailability2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((accountCaptureAvailability = this.newValue) == (accountCaptureAvailability2 = (accountCaptureChangeAvailabilityDetails = (AccountCaptureChangeAvailabilityDetails) obj).newValue) || accountCaptureAvailability.equals(accountCaptureAvailability2))) {
            AccountCaptureAvailability accountCaptureAvailability3 = this.previousValue;
            AccountCaptureAvailability accountCaptureAvailability4 = accountCaptureChangeAvailabilityDetails.previousValue;
            if (accountCaptureAvailability3 == accountCaptureAvailability4) {
                return true;
            }
            if (accountCaptureAvailability3 != null && accountCaptureAvailability3.equals(accountCaptureAvailability4)) {
                return true;
            }
        }
        return false;
    }

    public AccountCaptureAvailability getNewValue() {
        return this.newValue;
    }

    public AccountCaptureAvailability getPreviousValue() {
        return this.previousValue;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.newValue, this.previousValue});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
