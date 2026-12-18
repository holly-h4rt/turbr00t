package i;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pr1 implements HostnameVerifier {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final pr1 f11798 = new Object();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m8240(String str) {
        long j;
        int length = str.length();
        int length2 = str.length();
        if (length2 < 0) {
            jk.m6317(f30.m5269(length2, "endIndex < beginIndex: ", " < 0"));
            return false;
        }
        if (length2 > str.length()) {
            StringBuilder m10439 = zw1.m10439(length2, "endIndex > string.length: ", " > ");
            m10439.append(str.length());
            throw new IllegalArgumentException(m10439.toString().toString());
        }
        long j2 = 0;
        int i2 = 0;
        while (i2 < length2) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                j2++;
            } else {
                if (charAt < 2048) {
                    j = 2;
                } else if (charAt < 55296 || charAt > 57343) {
                    j = 3;
                } else {
                    int i3 = i2 + 1;
                    char charAt2 = i3 < length2 ? str.charAt(i3) : (char) 0;
                    if (charAt > 56319 || charAt2 < 56320 || charAt2 > 57343) {
                        j2++;
                        i2 = i3;
                    } else {
                        j2 += 4;
                        i2 += 2;
                    }
                }
                j2 += j;
            }
            i2++;
        }
        return length == ((int) j2);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static List m8241(X509Certificate x509Certificate, int i2) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames != null) {
                ArrayList arrayList = new ArrayList();
                for (List<?> list : subjectAlternativeNames) {
                    if (list != null && list.size() >= 2 && y21.m9980(list.get(0), Integer.valueOf(i2)) && (obj = list.get(1)) != null) {
                        arrayList.add((String) obj);
                    }
                }
                return arrayList;
            }
        } catch (CertificateParsingException unused) {
        }
        return xf0.f16260;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x010c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[LOOP:1: B:23:0x0058->B:54:?, LOOP_END, SYNTHETIC] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m8242(String str, X509Certificate x509Certificate) {
        boolean z;
        int length;
        str.getClass();
        if (re3.f12900.m7460(str)) {
            String m8830 = re3.m8830(str);
            List m8241 = m8241(x509Certificate, 7);
            if (!m8241.isEmpty()) {
                Iterator it = m8241.iterator();
                while (it.hasNext()) {
                    if (y21.m9980(m8830, re3.m8830((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            if (m8240(str)) {
                Locale locale = Locale.US;
                locale.getClass();
                str = str.toLowerCase(locale);
                str.getClass();
            }
            List<String> m82412 = m8241(x509Certificate, 2);
            if (!m82412.isEmpty()) {
                for (String str2 : m82412) {
                    if (str.length() != 0 && !jj2.m6307(str, ".", false) && !jj2.m6306(str, "..", false) && str2 != null && str2.length() != 0 && !jj2.m6307(str2, ".", false) && !jj2.m6306(str2, "..", false)) {
                        String concat = !jj2.m6306(str, ".", false) ? str.concat(".") : str;
                        if (!jj2.m6306(str2, ".", false)) {
                            str2 = str2.concat(".");
                        }
                        if (m8240(str2)) {
                            Locale locale2 = Locale.US;
                            locale2.getClass();
                            str2 = str2.toLowerCase(locale2);
                            str2.getClass();
                        }
                        if (!cj2.m3985("*", str2)) {
                            z = concat.equals(str2);
                        } else if (jj2.m6307(str2, "*.", false) && cj2.m3990(str2, '*', 1, 4) == -1 && concat.length() >= str2.length() && !"*.".equals(str2)) {
                            String substring = str2.substring(1);
                            if (jj2.m6306(concat, substring, false) && ((length = concat.length() - substring.length()) <= 0 || cj2.m3984(concat, '.', length - 1, 4) == -1)) {
                                z = true;
                            }
                        }
                        if (!z) {
                            return true;
                        }
                    }
                    z = false;
                    if (!z) {
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        str.getClass();
        sSLSession.getClass();
        if (!m8240(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            certificate.getClass();
            return m8242(str, (X509Certificate) certificate);
        } catch (SSLException unused) {
            return false;
        }
    }
}
