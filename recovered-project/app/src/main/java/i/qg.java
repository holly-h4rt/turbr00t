package i;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qg extends b23 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final fu2 f12299;

    public qg(fu2 fu2Var) {
        fu2Var.getClass();
        this.f12299 = fu2Var;
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static boolean m8546(X509Certificate x509Certificate, X509Certificate x509Certificate2, int i2) {
        if (y21.m9980(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN()) && x509Certificate2.getBasicConstraints() >= i2) {
            try {
                x509Certificate.verify(x509Certificate2.getPublicKey());
                return true;
            } catch (GeneralSecurityException unused) {
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof qg) && y21.m9980(((qg) obj).f12299, this.f12299);
        }
        return true;
    }

    public final int hashCode() {
        return this.f12299.hashCode();
    }

    @Override // i.b23
    /* renamed from: ۦۖۡ */
    public final List mo3658(String str, List list) {
        list.getClass();
        str.getClass();
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object removeFirst = arrayDeque.removeFirst();
        removeFirst.getClass();
        arrayList.add(removeFirst);
        boolean z = false;
        for (int i2 = 0; i2 < 9; i2++) {
            Object obj = arrayList.get(arrayList.size() - 1);
            obj.getClass();
            X509Certificate x509Certificate = (X509Certificate) obj;
            X509Certificate mo3338 = this.f12299.mo3338(x509Certificate);
            if (mo3338 == null) {
                Iterator it = arrayDeque.iterator();
                it.getClass();
                while (it.hasNext()) {
                    Object next = it.next();
                    next.getClass();
                    X509Certificate x509Certificate2 = (X509Certificate) next;
                    if (m8546(x509Certificate, x509Certificate2, arrayList.size() - 1)) {
                        it.remove();
                        arrayList.add(x509Certificate2);
                    }
                }
                if (!z) {
                    throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + x509Certificate);
                }
                return arrayList;
            }
            if (arrayList.size() > 1 || !x509Certificate.equals(mo3338)) {
                arrayList.add(mo3338);
            }
            if (m8546(mo3338, mo3338, arrayList.size() - 2)) {
                return arrayList;
            }
            z = true;
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + arrayList);
    }
}
