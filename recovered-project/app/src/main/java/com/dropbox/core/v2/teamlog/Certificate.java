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
import i.zw1;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class Certificate {
    protected final String commonName;
    protected final String expirationDate;
    protected final String issueDate;
    protected final String issuer;
    protected final String serialNumber;
    protected final String sha1Fingerprint;
    protected final String subject;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class Serializer extends StructSerializer<Certificate> {
        public static final Serializer INSTANCE = new Serializer();

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.dropbox.core.stone.StructSerializer
        public Certificate deserialize(f61 f61Var, boolean z) {
            String str;
            String m5288;
            if (z) {
                str = null;
            } else {
                StoneSerializer.expectStartObject(f61Var);
                str = CompositeSerializer.readTag(f61Var);
            }
            if (str == null) {
                String str2 = null;
                String str3 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                String str7 = null;
                String str8 = null;
                while (((cu1) f61Var).f3865 == o61.f10578) {
                    String mo4081 = f61Var.mo4081();
                    f61Var.mo5318();
                    if ("subject".equals(mo4081)) {
                        str2 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("issuer".equals(mo4081)) {
                        str3 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("issue_date".equals(mo4081)) {
                        str4 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("expiration_date".equals(mo4081)) {
                        str5 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("serial_number".equals(mo4081)) {
                        str6 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("sha1_fingerprint".equals(mo4081)) {
                        str7 = StoneSerializers.string().deserialize(f61Var);
                    } else if ("common_name".equals(mo4081)) {
                        str8 = (String) zw1.m10448(f61Var);
                    } else {
                        StoneSerializer.skipValue(f61Var);
                    }
                }
                if (str2 == null) {
                    m5288 = "Required field \"subject\" missing.";
                } else if (str3 == null) {
                    m5288 = "Required field \"issuer\" missing.";
                } else if (str4 == null) {
                    m5288 = "Required field \"issue_date\" missing.";
                } else if (str5 == null) {
                    m5288 = "Required field \"expiration_date\" missing.";
                } else if (str6 == null) {
                    m5288 = "Required field \"serial_number\" missing.";
                } else {
                    if (str7 != null) {
                        Certificate certificate = new Certificate(str2, str3, str4, str5, str6, str7, str8);
                        if (!z) {
                            StoneSerializer.expectEndObject(f61Var);
                        }
                        StoneDeserializerLogger.log(certificate, certificate.toStringMultiline());
                        return certificate;
                    }
                    m5288 = "Required field \"sha1_fingerprint\" missing.";
                }
            } else {
                m5288 = f30.m5288("No subtype found that matches tag: \"", str, "\"");
            }
            hb1.m5791(m5288, f61Var);
            return null;
        }

        @Override // com.dropbox.core.stone.StructSerializer
        public void serialize(Certificate certificate, w51 w51Var, boolean z) {
            if (!z) {
                w51Var.mo5816();
            }
            w51Var.mo5803("subject");
            zw1.m10459(zw1.m10459(zw1.m10459(zw1.m10459(zw1.m10459(StoneSerializers.string(), certificate.subject, w51Var, "issuer"), certificate.issuer, w51Var, "issue_date"), certificate.issueDate, w51Var, "expiration_date"), certificate.expirationDate, w51Var, "serial_number"), certificate.serialNumber, w51Var, "sha1_fingerprint").serialize((StoneSerializer) certificate.sha1Fingerprint, w51Var);
            if (certificate.commonName != null) {
                zw1.m10447("common_name", w51Var).serialize((StoneSerializer) certificate.commonName, w51Var);
            }
            if (z) {
                return;
            }
            w51Var.mo5798();
        }
    }

    public Certificate(String str, String str2, String str3, String str4, String str5, String str6) {
        this(str, str2, str3, str4, str5, str6, null);
    }

    public Certificate(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (str == null) {
            jk.m6316("Required value for 'subject' is null");
            throw null;
        }
        this.subject = str;
        if (str2 == null) {
            jk.m6316("Required value for 'issuer' is null");
            throw null;
        }
        this.issuer = str2;
        if (str3 == null) {
            jk.m6316("Required value for 'issueDate' is null");
            throw null;
        }
        this.issueDate = str3;
        if (str4 == null) {
            jk.m6316("Required value for 'expirationDate' is null");
            throw null;
        }
        this.expirationDate = str4;
        if (str5 == null) {
            jk.m6316("Required value for 'serialNumber' is null");
            throw null;
        }
        this.serialNumber = str5;
        if (str6 == null) {
            jk.m6316("Required value for 'sha1Fingerprint' is null");
            throw null;
        }
        this.sha1Fingerprint = str6;
        this.commonName = str7;
    }

    public boolean equals(Object obj) {
        Certificate certificate;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass().equals(getClass()) && (((str = this.subject) == (str2 = (certificate = (Certificate) obj).subject) || str.equals(str2)) && (((str3 = this.issuer) == (str4 = certificate.issuer) || str3.equals(str4)) && (((str5 = this.issueDate) == (str6 = certificate.issueDate) || str5.equals(str6)) && (((str7 = this.expirationDate) == (str8 = certificate.expirationDate) || str7.equals(str8)) && (((str9 = this.serialNumber) == (str10 = certificate.serialNumber) || str9.equals(str10)) && ((str11 = this.sha1Fingerprint) == (str12 = certificate.sha1Fingerprint) || str11.equals(str12)))))))) {
            String str13 = this.commonName;
            String str14 = certificate.commonName;
            if (str13 == str14) {
                return true;
            }
            if (str13 != null && str13.equals(str14)) {
                return true;
            }
        }
        return false;
    }

    public String getCommonName() {
        return this.commonName;
    }

    public String getExpirationDate() {
        return this.expirationDate;
    }

    public String getIssueDate() {
        return this.issueDate;
    }

    public String getIssuer() {
        return this.issuer;
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }

    public String getSha1Fingerprint() {
        return this.sha1Fingerprint;
    }

    public String getSubject() {
        return this.subject;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.subject, this.issuer, this.issueDate, this.expirationDate, this.serialNumber, this.sha1Fingerprint, this.commonName});
    }

    public String toString() {
        return Serializer.INSTANCE.serialize((Serializer) this, false);
    }

    public String toStringMultiline() {
        return Serializer.INSTANCE.serialize((Serializer) this, true);
    }
}
