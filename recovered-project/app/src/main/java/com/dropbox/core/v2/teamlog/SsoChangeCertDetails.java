package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.Certificate;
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
public class SsoChangeCertDetails {
    protected final Certificate newCertificateDetails;
    protected final Certificate previousCertificateDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SsoChangeCertDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SsoChangeCertDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SsoChangeCertDetails ssoChangeCertDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Certificate certificate = null;
                Certificate certificate2 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("new_certificate_details".equals(mo4081)) {
                        certificate = Certificate.Serializer.INSTANCE.deserialize(f61Var);
                    } else if ("previous_certificate_details".equals(mo4081)) {
                        certificate2 = (Certificate) StoneSerializers.nullableStruct(Certificate.Serializer.INSTANCE).deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (certificate != null) {
                    ssoChangeCertDetails = new SsoChangeCertDetails(certificate, certificate2);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(ssoChangeCertDetails, ssoChangeCertDetails.toStringMultiline());
                    return ssoChangeCertDetails;
                }
                m5288 = "Required field \"new_certificate_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return ssoChangeCertDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SsoChangeCertDetails ssoChangeCertDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("new_certificate_details");
            Certificate.Serializer serializer = Certificate.Serializer.INSTANCE;
            serializer.serialize((Certificate.Serializer) ssoChangeCertDetails.newCertificateDetails, w51Var);
            if (ssoChangeCertDetails.previousCertificateDetails != null) {
                w51Var.mo5803("previous_certificate_details");
                StoneSerializers.nullableStruct(serializer).serialize((StructSerializer) ssoChangeCertDetails.previousCertificateDetails, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SsoChangeCertDetails(Certificate certificate) {
        this(certificate, null);
    }

    public SsoChangeCertDetails(Certificate certificate, Certificate certificate2) {
        this.previousCertificateDetails = certificate2;
        if (certificate != null) {
            this.newCertificateDetails = certificate;
        } else {
            jk.m6316("Required value for 'newCertificateDetails' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        SsoChangeCertDetails ssoChangeCertDetails;
        Certificate certificate;
        Certificate certificate2;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && ((certificate = this.newCertificateDetails) == (certificate2 = (ssoChangeCertDetails = (SsoChangeCertDetails) obj).newCertificateDetails) || certificate.equals(certificate2))) {
            Certificate certificate3 = this.previousCertificateDetails;
            Certificate certificate4 = ssoChangeCertDetails.previousCertificateDetails;
            if (certificate3 == certificate4) {
                return true;
            }
            if (certificate3 != null && certificate3.equals(certificate4)) {
                return true;
            }
        }
        return false;
    }

    public Certificate getNewCertificateDetails() {
        return this.newCertificateDetails;
    }

    public Certificate getPreviousCertificateDetails() {
        return this.previousCertificateDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.previousCertificateDetails, this.newCertificateDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
