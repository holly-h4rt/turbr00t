package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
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
public class DomainInvitesEmailExistingUsersDetails {
    protected final String domainName;
    protected final long numRecipients;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DomainInvitesEmailExistingUsersDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DomainInvitesEmailExistingUsersDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DomainInvitesEmailExistingUsersDetails domainInvitesEmailExistingUsersDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                Long l = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("domain_name".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("num_recipients".equals(mo4081)) {
                        l = StoneSerializers.uInt64().deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"domain_name\" missing.";
                } else {
                    if (l != null) {
                        domainInvitesEmailExistingUsersDetails = new DomainInvitesEmailExistingUsersDetails(str2, l.longValue());
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(domainInvitesEmailExistingUsersDetails, domainInvitesEmailExistingUsersDetails.toStringMultiline());
                        return domainInvitesEmailExistingUsersDetails;
                    }
                    m5288 = "Required field \"num_recipients\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return domainInvitesEmailExistingUsersDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DomainInvitesEmailExistingUsersDetails domainInvitesEmailExistingUsersDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("domain_name");
            StoneSerializers.string().serialize((StoneSerializer<String>) domainInvitesEmailExistingUsersDetails.domainName, w51Var);
            w51Var.mo5803("num_recipients");
            StoneSerializers.uInt64().serialize((StoneSerializer<Long>) Long.valueOf(domainInvitesEmailExistingUsersDetails.numRecipients), w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DomainInvitesEmailExistingUsersDetails(String str, long j) {
        if (str == null) {
            jk.m6316("Required value for 'domainName' is null");
            throw null;
        }
        this.domainName = str;
        this.numRecipients = j;
    }

    public boolean equals(Object obj) {
        DomainInvitesEmailExistingUsersDetails domainInvitesEmailExistingUsersDetails;
        String str;
        String str2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((str = this.domainName) == (str2 = (domainInvitesEmailExistingUsersDetails = (DomainInvitesEmailExistingUsersDetails) obj).domainName) || str.equals(str2)) && this.numRecipients == domainInvitesEmailExistingUsersDetails.numRecipients;
        }
        return true;
    }

    public String getDomainName() {
        return this.domainName;
    }

    public long getNumRecipients() {
        return this.numRecipients;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.domainName, Long.valueOf(this.numRecipients)});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
