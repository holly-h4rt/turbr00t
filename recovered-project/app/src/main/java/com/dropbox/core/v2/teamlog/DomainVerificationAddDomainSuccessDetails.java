package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.vs1;
import i.w51;
import i.zw1;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class DomainVerificationAddDomainSuccessDetails {
    protected final List<String> domainNames;
    protected final String verificationMethod;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<DomainVerificationAddDomainSuccessDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public DomainVerificationAddDomainSuccessDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            DomainVerificationAddDomainSuccessDetails domainVerificationAddDomainSuccessDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                List list = null;
                String str2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("domain_names".equals(mo4081)) {
                        list = (List) vs1.O(f61Var);
                    } else if ("verification_method".equals(mo4081)) {
                        str2 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (list != null) {
                    domainVerificationAddDomainSuccessDetails = new DomainVerificationAddDomainSuccessDetails(list, str2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(domainVerificationAddDomainSuccessDetails, domainVerificationAddDomainSuccessDetails.toStringMultiline());
                    return domainVerificationAddDomainSuccessDetails;
                }
                m5288 = "Required field \"domain_names\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return domainVerificationAddDomainSuccessDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(DomainVerificationAddDomainSuccessDetails domainVerificationAddDomainSuccessDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            vs1.m9753("domain_names", w51Var).serialize((StoneSerializer) domainVerificationAddDomainSuccessDetails.domainNames, w51Var);
            if (domainVerificationAddDomainSuccessDetails.verificationMethod != null) {
                zw1.m10447("verification_method", w51Var).serialize((StoneSerializer) domainVerificationAddDomainSuccessDetails.verificationMethod, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public DomainVerificationAddDomainSuccessDetails(List<String> list) {
        this(list, null);
    }

    public DomainVerificationAddDomainSuccessDetails(List<String> list, String str) {
        if (list == null) {
            jk.m6316("Required value for 'domainNames' is null");
            throw null;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                jk.m6316("An item in list 'domainNames' is null");
                throw null;
            }
        }
        this.domainNames = list;
        this.verificationMethod = str;
    }

    public boolean equals(Object obj) {
        DomainVerificationAddDomainSuccessDetails domainVerificationAddDomainSuccessDetails;
        List<String> list;
        List<String> list2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((list = this.domainNames) == (list2 = (domainVerificationAddDomainSuccessDetails = (DomainVerificationAddDomainSuccessDetails) obj).domainNames) || list.equals(list2))) {
            String str = this.verificationMethod;
            String str2 = domainVerificationAddDomainSuccessDetails.verificationMethod;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public List<String> getDomainNames() {
        return this.domainNames;
    }

    public String getVerificationMethod() {
        return this.verificationMethod;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.domainNames, this.verificationMethod});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
