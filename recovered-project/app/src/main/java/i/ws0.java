package i;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ws0 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final al2 f15892;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final iq f15893;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final hn2 f15894;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final List f15895;

    public ws0(hn2 hn2Var, iq iqVar, List list, lq0 lq0Var) {
        this.f15894 = hn2Var;
        this.f15893 = iqVar;
        this.f15895 = list;
        this.f15892 = new al2(new vs0(lq0Var, 0));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ws0) {
            ws0 ws0Var = (ws0) obj;
            if (ws0Var.f15894 == this.f15894 && ws0Var.f15893 == this.f15893 && y21.m9980(ws0Var.m9836(), m9836()) && ws0Var.f15895.equals(this.f15895)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f15895.hashCode() + ((m9836().hashCode() + ((this.f15893.hashCode() + ((this.f15894.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String type;
        String type2;
        List<Certificate> m9836 = m9836();
        ArrayList arrayList = new ArrayList(nr.m7566(m9836, 10));
        for (Certificate certificate : m9836) {
            if (certificate instanceof X509Certificate) {
                type2 = ((X509Certificate) certificate).getSubjectDN().toString();
            } else {
                type2 = certificate.getType();
                type2.getClass();
            }
            arrayList.add(type2);
        }
        String obj = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.f15894);
        sb.append(" cipherSuite=");
        sb.append(this.f15893);
        sb.append(" peerCertificates=");
        sb.append(obj);
        sb.append(" localCertificates=");
        List<Certificate> list = this.f15895;
        ArrayList arrayList2 = new ArrayList(nr.m7566(list, 10));
        for (Certificate certificate2 : list) {
            if (certificate2 instanceof X509Certificate) {
                type = ((X509Certificate) certificate2).getSubjectDN().toString();
            } else {
                type = certificate2.getType();
                type.getClass();
            }
            arrayList2.add(type);
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final List m9836() {
        return (List) this.f15892.getValue();
    }
}
