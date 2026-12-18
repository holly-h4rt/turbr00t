package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.EmailIngestPolicy;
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
public class EmailIngestPolicyChangedDetails {
    protected final EmailIngestPolicy newValue;
    protected final EmailIngestPolicy previousValue;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<EmailIngestPolicyChangedDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public EmailIngestPolicyChangedDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            EmailIngestPolicyChangedDetails emailIngestPolicyChangedDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                EmailIngestPolicy emailIngestPolicy = null;
                EmailIngestPolicy emailIngestPolicy2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_value".equals(mo4081)) {
                        emailIngestPolicy = EmailIngestPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_value".equals(mo4081)) {
                        emailIngestPolicy2 = EmailIngestPolicy.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (emailIngestPolicy == null) {
                    m5288 = "Required field \"new_value\" missing.";
                } else {
                    if (emailIngestPolicy2 != null) {
                        emailIngestPolicyChangedDetails = new EmailIngestPolicyChangedDetails(emailIngestPolicy, emailIngestPolicy2);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(emailIngestPolicyChangedDetails, emailIngestPolicyChangedDetails.toStringMultiline());
                        return emailIngestPolicyChangedDetails;
                    }
                    m5288 = "Required field \"previous_value\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return emailIngestPolicyChangedDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(EmailIngestPolicyChangedDetails emailIngestPolicyChangedDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_value");
            EmailIngestPolicy.Serializer serializer = EmailIngestPolicy.Serializer.INSTANCE;
            serializer.serialize(emailIngestPolicyChangedDetails.newValue, w51Var);
            w51Var.mo5803("previous_value");
            serializer.serialize(emailIngestPolicyChangedDetails.previousValue, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public EmailIngestPolicyChangedDetails(EmailIngestPolicy emailIngestPolicy, EmailIngestPolicy emailIngestPolicy2) {
        if (emailIngestPolicy == null) {
            jk.m6316("Required value for 'newValue' is null");
            throw null;
        }
        this.newValue = emailIngestPolicy;
        if (emailIngestPolicy2 != null) {
            this.previousValue = emailIngestPolicy2;
        } else {
            jk.m6316("Required value for 'previousValue' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        EmailIngestPolicyChangedDetails emailIngestPolicyChangedDetails;
        EmailIngestPolicy emailIngestPolicy;
        EmailIngestPolicy emailIngestPolicy2;
        EmailIngestPolicy emailIngestPolicy3;
        EmailIngestPolicy emailIngestPolicy4;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((emailIngestPolicy = this.newValue) == (emailIngestPolicy2 = (emailIngestPolicyChangedDetails = (EmailIngestPolicyChangedDetails) obj).newValue) || emailIngestPolicy.equals(emailIngestPolicy2)) && ((emailIngestPolicy3 = this.previousValue) == (emailIngestPolicy4 = emailIngestPolicyChangedDetails.previousValue) || emailIngestPolicy3.equals(emailIngestPolicy4));
        }
        return true;
    }

    public EmailIngestPolicy getNewValue() {
        return this.newValue;
    }

    public EmailIngestPolicy getPreviousValue() {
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
