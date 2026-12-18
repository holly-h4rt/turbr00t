package i;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v5 extends b23 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final X509TrustManager f14986;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final X509TrustManagerExtensions f14987;

    public v5(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        this.f14986 = x509TrustManager;
        this.f14987 = x509TrustManagerExtensions;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof v5) && ((v5) obj).f14986 == this.f14986;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f14986);
    }

    @Override // i.b23
    /* renamed from: ۦۖۡ */
    public final List mo3658(String str, List list) {
        list.getClass();
        str.getClass();
        try {
            List<X509Certificate> checkServerTrusted = this.f14987.checkServerTrusted((X509Certificate[]) list.toArray(new X509Certificate[0]), "RSA", str);
            checkServerTrusted.getClass();
            return checkServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }
}
