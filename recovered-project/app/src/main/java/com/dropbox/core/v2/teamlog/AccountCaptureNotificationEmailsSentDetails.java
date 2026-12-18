package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.AccountCaptureNotificationType;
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
public class AccountCaptureNotificationEmailsSentDetails {
    protected final String domainName;
    protected final AccountCaptureNotificationType notificationType;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<AccountCaptureNotificationEmailsSentDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public AccountCaptureNotificationEmailsSentDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            AccountCaptureNotificationEmailsSentDetails accountCaptureNotificationEmailsSentDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                AccountCaptureNotificationType accountCaptureNotificationType = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("domain_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("notification_type".equals(mo4081)) {
                        accountCaptureNotificationType = (AccountCaptureNotificationType) StoneSerializers.nullable(AccountCaptureNotificationType.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 != null) {
                    accountCaptureNotificationEmailsSentDetails = new AccountCaptureNotificationEmailsSentDetails(str2, accountCaptureNotificationType);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(accountCaptureNotificationEmailsSentDetails, accountCaptureNotificationEmailsSentDetails.toStringMultiline());
                    return accountCaptureNotificationEmailsSentDetails;
                }
                m5288 = "Required field \"domain_name\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return accountCaptureNotificationEmailsSentDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(AccountCaptureNotificationEmailsSentDetails accountCaptureNotificationEmailsSentDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("domain_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) accountCaptureNotificationEmailsSentDetails.domainName, w51Var);
            if (accountCaptureNotificationEmailsSentDetails.notificationType != null) {
                w51Var.mo5803("notification_type");
                StoneSerializers.nullable(AccountCaptureNotificationType.Serializer.INSTANCE).serialize((StoneSerializer) accountCaptureNotificationEmailsSentDetails.notificationType, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public AccountCaptureNotificationEmailsSentDetails(String str) {
        this(str, null);
    }

    public AccountCaptureNotificationEmailsSentDetails(String str, AccountCaptureNotificationType accountCaptureNotificationType) {
        if (str == null) {
            jk.m6316("Required value for 'domainName' is null");
            throw null;
        }
        this.domainName = str;
        this.notificationType = accountCaptureNotificationType;
    }

    public boolean equals(Object obj) {
        AccountCaptureNotificationEmailsSentDetails accountCaptureNotificationEmailsSentDetails;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((str = this.domainName) == (str2 = (accountCaptureNotificationEmailsSentDetails = (AccountCaptureNotificationEmailsSentDetails) obj).domainName) || str.equals(str2))) {
            AccountCaptureNotificationType accountCaptureNotificationType = this.notificationType;
            AccountCaptureNotificationType accountCaptureNotificationType2 = accountCaptureNotificationEmailsSentDetails.notificationType;
            if (accountCaptureNotificationType == accountCaptureNotificationType2) {
                return true;
            }
            if (accountCaptureNotificationType != null && accountCaptureNotificationType.equals(accountCaptureNotificationType2)) {
                return true;
            }
        }
        return false;
    }

    public String getDomainName() {
        return this.domainName;
    }

    public AccountCaptureNotificationType getNotificationType() {
        return this.notificationType;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.domainName, this.notificationType});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
