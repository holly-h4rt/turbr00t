package i;

import android.text.TextUtils;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.security.SecureRandom;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class p22 implements sr1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public volatile rr1 f11478;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final fx f11479;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Proxy f11480;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Object f11481;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final rr1 f11482;

    public p22(rr1 rr1Var, Proxy proxy, fx fxVar) {
        this.f11481 = new Object();
        this.f11482 = rr1Var;
        this.f11480 = proxy;
        this.f11479 = fxVar;
    }

    public p22(Proxy proxy) {
        this.f11481 = new Object();
        this.f11482 = null;
        this.f11480 = proxy;
        this.f11479 = null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final rr1 m8059() {
        zm zmVar = zm.f17417;
        rr1 rr1Var = this.f11482;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int i2 = 3;
        if (rr1Var != null) {
            qr1 m8895 = rr1Var.m8895();
            timeUnit.getClass();
            m8895.f12481 = ve3.m9670("timeout", 0L, timeUnit);
            m8895.f12466 = false;
            m8895.f12467 = true;
            m8895.f12465.add(zmVar);
            m8895.f12472.add(new zm(i2));
            Proxy proxy = this.f11480;
            if (proxy != null) {
                m8895.m8694(proxy);
            }
            return new rr1(m8895);
        }
        qr1 qr1Var = new qr1();
        qr1Var.f12470 = new mz(Math.max(5, d43.f4072 << 1));
        qr1Var.f12464 = true;
        qr1Var.f12468 = true;
        timeUnit.getClass();
        qr1Var.f12481 = ve3.m9670("timeout", 0L, timeUnit);
        qr1Var.f12466 = false;
        qr1Var.f12467 = true;
        qr1Var.f12465.add(zmVar);
        qr1Var.m8693(new ao1(this));
        qr1Var.f12472.add(new zm(i2));
        Proxy proxy2 = this.f11480;
        if (proxy2 != null) {
            qr1Var.m8694(proxy2);
        }
        try {
            l22 l22Var = new l22(0);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new X509TrustManager[]{l22Var}, new SecureRandom());
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            StrictHostnameVerifier strictHostnameVerifier = new StrictHostnameVerifier();
            socketFactory.getClass();
            if (!socketFactory.equals(qr1Var.f12455) || l22Var != qr1Var.f12456) {
                qr1Var.f12475 = null;
            }
            qr1Var.f12455 = socketFactory;
            Logger logger = lv1.f9168;
            qr1Var.f12477 = lv1.f9169.mo3672(l22Var);
            qr1Var.f12456 = l22Var;
            k22 k22Var = new k22(strictHostnameVerifier, 0);
            if (k22Var != qr1Var.f12478) {
                qr1Var.f12475 = null;
            }
            qr1Var.f12478 = k22Var;
            return new rr1(qr1Var);
        } catch (Exception e) {
            ab2.m3400("Unable to configure OkHttp SSL context", e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0086, code lost:
    
        if (r6.f7485 == r3.getPort()) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    @Override // i.sr1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xm mo8060(z01 z01Var) {
        n22 n22Var;
        rr1 rr1Var;
        rr1 rr1Var2;
        z01 m10278 = z01.m10278(z01Var);
        int m7904 = d43.m4567(d43.f4112).m7904();
        int i2 = m10278.f17065;
        if (i2 <= 0) {
            i2 = m7904;
        }
        String m10279 = m10278.m10279("CONNECT_TIMEOUT");
        String m102792 = m10278.m10279("READ_TIMEOUT");
        int m4499 = !TextUtils.isEmpty(m10279) ? d43.m4499(i2, m10279) : i2;
        if (!TextUtils.isEmpty(m102792)) {
            i2 = d43.m4499(i2, m102792);
        }
        boolean z = m10278.m10281("Accept-Encoding") == null && m10278.m10281("Range") == null;
        Proxy proxy = this.f11480;
        if (this.f11482 == null) {
            j01 m4596 = d43.m4596();
            if (proxy != null && m4596 != null) {
                String str = m4596.f7480;
                if (m4596.m6181() && !TextUtils.isEmpty(str)) {
                    if (proxy.address() instanceof InetSocketAddress) {
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) proxy.address();
                        if (m4596.f7483.equalsIgnoreCase(inetSocketAddress.getHostString())) {
                        }
                    }
                    String str2 = m4596.f7481;
                    if (str2 == null) {
                        str2 = "";
                    }
                    n22Var = new n22(str, str2);
                    o22 o22Var = new o22(m4499, i2, n22Var, z);
                    rr1Var = this.f11478;
                    if (rr1Var == null) {
                        rr1Var2 = rr1Var;
                    } else {
                        synchronized (this.f11481) {
                            if (this.f11478 == null) {
                                this.f11478 = m8059();
                            }
                            rr1Var2 = this.f11478;
                        }
                    }
                    return new j22(rr1Var2, m10278, this.f11480, m7904, o22Var, this.f11479);
                }
            }
        }
        n22Var = null;
        o22 o22Var2 = new o22(m4499, i2, n22Var, z);
        rr1Var = this.f11478;
        if (rr1Var == null) {
        }
        return new j22(rr1Var2, m10278, this.f11480, m7904, o22Var2, this.f11479);
    }
}
