package i;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class a6 implements fu2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Method f2547;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final X509TrustManager f2548;

    public a6(X509TrustManager x509TrustManager, Method method) {
        this.f2548 = x509TrustManager;
        this.f2547 = method;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a6) {
                a6 a6Var = (a6) obj;
                if (!this.f2548.equals(a6Var.f2548) || !this.f2547.equals(a6Var.f2547)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f2547.hashCode() + (this.f2548.hashCode() * 31);
    }

    public final String toString() {
        return "CustomTrustRootIndex(trustManager=" + this.f2548 + ", findByIssuerAndSignatureMethod=" + this.f2547 + ')';
    }

    @Override // i.fu2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final X509Certificate mo3338(X509Certificate x509Certificate) {
        try {
            Object invoke = this.f2547.invoke(this.f2548, x509Certificate);
            invoke.getClass();
            return ((TrustAnchor) invoke).getTrustedCert();
        } catch (IllegalAccessException e) {
            throw new AssertionError("unable to get issues and signature", e);
        } catch (InvocationTargetException unused) {
            return null;
        }
    }
}
