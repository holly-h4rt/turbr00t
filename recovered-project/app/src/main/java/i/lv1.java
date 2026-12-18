package i;

import android.os.Build;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class lv1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Logger f9168;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static volatile lv1 f9169;

    static {
        try {
            for (Map.Entry entry : y5.f16561.entrySet()) {
                y5.m10045((String) entry.getKey(), (String) entry.getValue());
            }
        } catch (RuntimeException | UnsatisfiedLinkError e) {
            System.err.println("Possibly running android unit test without robolectric");
            e.printStackTrace();
        }
        lv1 s5Var = s5.f13350 ? new s5() : null;
        if (s5Var == null) {
            s5Var = b6.f2997 ? new b6() : null;
        }
        if (s5Var == null) {
            ao1.m3533(Build.VERSION.SDK_INT, "Expected Android API level 21+ but was ");
        } else {
            f9169 = s5Var;
            f9168 = Logger.getLogger(rr1.class.getName());
        }
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    /* renamed from: ۦۖ۠ */
    public abstract String mo3667(SSLSocket sSLSocket);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Object mo6918() {
        Level level = Level.FINE;
        return null;
    }

    /* renamed from: ۦۖۢ */
    public void mo3668(Socket socket, InetSocketAddress inetSocketAddress, int i2) {
        inetSocketAddress.getClass();
        socket.connect(inetSocketAddress, i2);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public void mo6919(Object obj, String str) {
        if (obj == null) {
            str = str.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        mo3671(5, str);
    }

    /* renamed from: ۦۖۥ */
    public abstract SSLContext mo3669();

    /* renamed from: ۦۖۦ */
    public abstract boolean mo3670(String str);

    /* renamed from: ۦۖۧ */
    public abstract void mo3671(int i2, String str);

    /* renamed from: ۦۖۨ */
    public abstract b23 mo3672(X509TrustManager x509TrustManager);

    /* renamed from: ۦۖ۬ */
    public abstract void mo3674(SSLSocket sSLSocket, String str, List list);
}
