package i;

import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b6 extends lv1 implements yw {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final boolean f2997 = false;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f2998;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Context f2999;

    public b6() {
        c6 c6Var;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
            Class.forName("com.android.org.conscrypt.OpenSSLSocketFactoryImpl");
            Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            c6Var = new c6(cls);
        } catch (Exception e) {
            Map map = y5.f16561;
            y5.m10046(rr1.class.getName(), "unable to load android socket classes", 5, e);
            c6Var = null;
        }
        ArrayList m6227 = ja.m6227(new ag2[]{c6Var, new q20(c6.f3570), new q20(bv.f3438), new q20(hi.f6659)});
        ArrayList arrayList = new ArrayList();
        Iterator it = m6227.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((ag2) next).isSupported()) {
                arrayList.add(next);
            }
        }
        this.f2998 = arrayList;
    }

    @Override // i.yw
    public final void setApplicationContext(Context context) {
        this.f2999 = context;
    }

    @Override // i.lv1
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String mo3667(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f2998.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((ag2) obj).mo3474(sSLSocket)) {
                break;
            }
        }
        ag2 ag2Var = (ag2) obj;
        if (ag2Var != null) {
            return ag2Var.mo3473(sSLSocket);
        }
        return null;
    }

    @Override // i.lv1
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo3668(Socket socket, InetSocketAddress inetSocketAddress, int i2) {
        inetSocketAddress.getClass();
        socket.connect(inetSocketAddress, i2);
    }

    @Override // i.lv1
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final SSLContext mo3669() {
        StrictMode.noteSlowCall("newSSLContext");
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }

    @Override // i.lv1
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean mo3670(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // i.lv1
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void mo3671(int i2, String str) {
    }

    @Override // i.lv1
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final b23 mo3672(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        fu2 tgVar;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        b23 v5Var = x509TrustManagerExtensions != null ? new v5(x509TrustManager, x509TrustManagerExtensions) : null;
        if (v5Var == null) {
            try {
                StrictMode.noteSlowCall("buildTrustRootIndex");
                Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
                declaredMethod.setAccessible(true);
                tgVar = new a6(x509TrustManager, declaredMethod);
            } catch (NoSuchMethodException unused2) {
                X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
                tgVar = new tg((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
            }
            v5Var = new qg(tgVar);
        }
        return v5Var;
    }

    @Override // i.yw
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Context mo3673() {
        return this.f2999;
    }

    @Override // i.lv1
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo3674(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        list.getClass();
        Iterator it = this.f2998.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((ag2) obj).mo3474(sSLSocket)) {
                    break;
                }
            }
        }
        ag2 ag2Var = (ag2) obj;
        if (ag2Var != null) {
            ag2Var.mo3475(sSLSocket, str, list);
        }
    }
}
