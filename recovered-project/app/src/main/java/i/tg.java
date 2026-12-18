package i;

import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tg implements fu2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final LinkedHashMap f14058;

    public tg(X509Certificate... x509CertificateArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            Object obj = linkedHashMap.get(subjectX500Principal);
            if (obj == null) {
                obj = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, obj);
            }
            ((Set) obj).add(x509Certificate);
        }
        this.f14058 = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof tg) && y21.m9980(((tg) obj).f14058, this.f14058));
    }

    public final int hashCode() {
        return this.f14058.hashCode();
    }

    @Override // i.fu2
    /* renamed from: ۦۖ۫ */
    public final X509Certificate mo3338(X509Certificate x509Certificate) {
        Set set = (Set) this.f14058.get(x509Certificate.getIssuerX500Principal());
        Object obj = null;
        if (set == null) {
            return null;
        }
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            try {
                x509Certificate.verify(((X509Certificate) next).getPublicKey());
                obj = next;
                break;
            } catch (Exception unused) {
            }
        }
        return (X509Certificate) obj;
    }
}
