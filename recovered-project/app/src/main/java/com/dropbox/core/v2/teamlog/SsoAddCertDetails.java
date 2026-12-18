package com.dropbox.core.v2.teamlog;

import com.dropbox.core.stone.CompositeSerializer;
import com.dropbox.core.stone.StoneDeserializerLogger;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StructSerializer;
import com.dropbox.core.v2.teamlog.Certificate;
import i.cu1;
import i.f30;
import i.f61;
import i.hb1;
import i.jk;
import i.o61;
import i.w51;
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class SsoAddCertDetails {
    protected final Certificate certificateDetails;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<SsoAddCertDetails> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public SsoAddCertDetails deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            SsoAddCertDetails ssoAddCertDetails = null;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                Certificate certificate = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    if (zw1.m10458("certificate_details", f61Var)) {
                        certificate = Certificate.Serializer.INSTANCE.deserialize(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (certificate != null) {
                    ssoAddCertDetails = new SsoAddCertDetails(certificate);
                    if (!z) {
                        StoneSerializer.expectEndObject(f61Var);
                    }
                    StoneDeserializerLogger.log(ssoAddCertDetails, ssoAddCertDetails.toStringMultiline());
                    return ssoAddCertDetails;
                }
                m5288 = "Required field \"certificate_details\" missing.";
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return ssoAddCertDetails;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(SsoAddCertDetails ssoAddCertDetails, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("certificate_details");
            Certificate.Serializer.INSTANCE.serialize((Certificate.Serializer) ssoAddCertDetails.certificateDetails, w51Var);
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public SsoAddCertDetails(Certificate certificate) {
        if (certificate != null) {
            this.certificateDetails = certificate;
        } else {
            jk.m6316("Required value for 'certificateDetails' is null");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        Certificate certificate;
        Certificate certificate2;
        if (obj != this) {
            return obj != null && obj.getClass().equals(getClass()) && ((certificate = this.certificateDetails) == (certificate2 = ((SsoAddCertDetails) obj).certificateDetails) || certificate.equals(certificate2));
        }
        return true;
    }

    public Certificate getCertificateDetails() {
        return this.certificateDetails;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.certificateDetails});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
