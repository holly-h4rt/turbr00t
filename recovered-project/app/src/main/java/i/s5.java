package i;

import android.content.Context;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.os.StrictMode;
import android.security.NetworkSecurityPolicy;
import android.util.CloseGuard;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s5 extends lv1 implements yw {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final boolean f13350 = true;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f13351;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Context f13352;

    /* JADX WARN: Multi-variable type inference failed */
    public s5() {
        ArrayList m6227 = ja.m6227(new ag2[]{new Object(), new q20(c6.f3570), new q20(bv.f3438), new q20(hi.f6659)});
        ArrayList arrayList = new ArrayList();
        Iterator it = m6227.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((ag2) next).isSupported()) {
                arrayList.add(next);
            }
        }
        this.f13351 = arrayList;
    }

    @Override // i.yw
    public final void setApplicationContext(Context context) {
        this.f13352 = context;
    }

    @Override // i.lv1
    /* renamed from: ۦۖ۠ */
    public final String mo3667(SSLSocket sSLSocket) {
        Object obj;
        Iterator it = this.f13351.iterator();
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
    /* renamed from: ۦۖۡ */
    public final Object mo6918() {
        if (Build.VERSION.SDK_INT < 30) {
            return super.mo6918();
        }
        CloseGuard closeGuard = new CloseGuard();
        closeGuard.open("response.body().close()");
        return closeGuard;
    }

    @Override // i.lv1
    /* renamed from: ۦۖۤ */
    public final void mo6919(Object obj, String str) {
        if (Build.VERSION.SDK_INT < 30) {
            super.mo6919(obj, str);
        } else {
            obj.getClass();
            ((CloseGuard) obj).warnIfOpen();
        }
    }

    @Override // i.lv1
    /* renamed from: ۦۖۥ */
    public final SSLContext mo3669() {
        StrictMode.noteSlowCall("newSSLContext");
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }

    @Override // i.lv1
    /* renamed from: ۦۖۦ */
    public final boolean mo3670(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // i.lv1
    /* renamed from: ۦۖۧ */
    public final void mo3671(int i2, String str) {
    }

    @Override // i.lv1
    /* renamed from: ۦۖۨ */
    public final b23 mo3672(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        v5 v5Var = x509TrustManagerExtensions != null ? new v5(x509TrustManager, x509TrustManagerExtensions) : null;
        if (v5Var != null) {
            return v5Var;
        }
        StrictMode.noteSlowCall("buildTrustRootIndex");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        return new qg(new tg((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length)));
    }

    @Override // i.yw
    /* renamed from: ۦۖ۫ */
    public final Context mo3673() {
        return this.f13352;
    }

    @Override // i.lv1
    /* renamed from: ۦۖ۬ */
    public final void mo3674(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        list.getClass();
        Iterator it = this.f13351.iterator();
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
