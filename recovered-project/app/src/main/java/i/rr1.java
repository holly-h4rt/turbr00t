package i;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class rr1 {

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static final List f13009 = ve3.m9667(new qz1[]{qz1.HTTP_2, qz1.HTTP_1_1});

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static final List f13010 = ve3.m9667(new xu[]{xu.f16399, xu.f16400});
    public final int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final SSLSocketFactory f13011;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final X509TrustManager f13012;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final List f13013;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Proxy f13014;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ProxySelector f13015;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final nm f13016;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final d80 f13017;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final SocketFactory f13018;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final bc f13019;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f13020;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f13021;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final c53 f13022;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean f13023;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final hq f13024;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final p12 f13025;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final boolean f13026;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final List f13027;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final p7 f13028;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final List f13029;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final mz f13030;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final ed1 f13031;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final em2 f13032;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final b23 f13033;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final int f13034;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final lo f13035;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final int f13036;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final long f13037;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final int f13038;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final int f13039;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final List f13040;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final HostnameVerifier f13041;

    /* JADX WARN: Removed duplicated region for block: B:23:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rr1(qr1 qr1Var) {
        ProxySelector proxySelector;
        b23 mo3672;
        lo loVar;
        lo loVar2;
        List list;
        this.f13028 = qr1Var.f12471;
        this.f13027 = ve3.m9666(qr1Var.f12472);
        this.f13029 = ve3.m9666(qr1Var.f12465);
        this.f13022 = qr1Var.f12463;
        this.f13020 = qr1Var.f12464;
        this.f13021 = qr1Var.f12468;
        this.f13025 = qr1Var.f12469;
        this.f13026 = qr1Var.f12466;
        this.f13023 = qr1Var.f12467;
        this.f13024 = qr1Var.f12459;
        this.f13016 = qr1Var.f12460;
        this.f13017 = qr1Var.f12457;
        Proxy proxy = qr1Var.f12458;
        this.f13014 = proxy;
        if (proxy != null || ((proxySelector = qr1Var.f12462) == null && (proxySelector = ProxySelector.getDefault()) == null)) {
            proxySelector = sq1.f13582;
        }
        this.f13015 = proxySelector;
        this.f13019 = qr1Var.f12461;
        this.f13018 = qr1Var.f12454;
        List list2 = qr1Var.f12483;
        this.f13013 = list2;
        this.f13040 = qr1Var.f12484;
        this.f13041 = qr1Var.f12478;
        this.f13034 = qr1Var.f12481;
        this.f13038 = qr1Var.f12482;
        this.f13039 = qr1Var.f12479;
        this.f13036 = qr1Var.O;
        this.O = qr1Var.f12480;
        this.f13037 = qr1Var.f12474;
        ed1 ed1Var = qr1Var.f12475;
        this.f13031 = ed1Var == null ? new ed1(14) : ed1Var;
        em2 em2Var = qr1Var.f12473;
        this.f13032 = em2Var == null ? em2.f5136 : em2Var;
        mz mzVar = qr1Var.f12470;
        if (mzVar == null) {
            mzVar = new mz(5);
            qr1Var.f12470 = mzVar;
        }
        this.f13030 = mzVar;
        if (list2 == null || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (((xu) it.next()).f16403) {
                    SSLSocketFactory sSLSocketFactory = qr1Var.f12455;
                    if (sSLSocketFactory == null) {
                        Logger logger = lv1.f9168;
                        lv1.f9169.getClass();
                        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                        trustManagerFactory.init((KeyStore) null);
                        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                        trustManagers.getClass();
                        if (trustManagers.length == 1) {
                            TrustManager trustManager = trustManagers[0];
                            if (trustManager instanceof X509TrustManager) {
                                X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                                this.f13012 = x509TrustManager;
                                lv1 lv1Var = lv1.f9169;
                                lv1Var.getClass();
                                try {
                                    SSLContext mo3669 = lv1Var.mo3669();
                                    mo3669.init(null, new TrustManager[]{x509TrustManager}, null);
                                    SSLSocketFactory socketFactory = mo3669.getSocketFactory();
                                    socketFactory.getClass();
                                    this.f13011 = socketFactory;
                                    mo3672 = lv1.f9169.mo3672(x509TrustManager);
                                    this.f13033 = mo3672;
                                    loVar = qr1Var.f12476;
                                    loVar.getClass();
                                    if (!y21.m9980(loVar.f9063, mo3672)) {
                                        loVar2 = new lo(loVar.f9064, mo3672);
                                        loVar = loVar2;
                                    }
                                    this.f13035 = loVar;
                                } catch (GeneralSecurityException e) {
                                    throw new AssertionError("No System TLS: " + e, e);
                                }
                            }
                        }
                        String arrays = Arrays.toString(trustManagers);
                        arrays.getClass();
                        throw new IllegalStateException("Unexpected default trust managers: ".concat(arrays).toString());
                    }
                    this.f13011 = sSLSocketFactory;
                    mo3672 = qr1Var.f12477;
                    mo3672.getClass();
                    this.f13033 = mo3672;
                    X509TrustManager x509TrustManager2 = qr1Var.f12456;
                    x509TrustManager2.getClass();
                    this.f13012 = x509TrustManager2;
                    loVar = qr1Var.f12476;
                    loVar.getClass();
                    if (!y21.m9980(loVar.f9063, mo3672)) {
                        loVar2 = new lo(loVar.f9064, mo3672);
                        loVar = loVar2;
                    }
                    this.f13035 = loVar;
                    X509TrustManager x509TrustManager3 = this.f13012;
                    SSLSocketFactory sSLSocketFactory2 = this.f13011;
                    List list3 = this.f13029;
                    list = this.f13027;
                    list.getClass();
                    if (!list.contains(null)) {
                        ao1.m3527(list, "Null interceptor: ");
                        throw null;
                    }
                    list3.getClass();
                    if (list3.contains(null)) {
                        ao1.m3527(list3, "Null network interceptor: ");
                        throw null;
                    }
                    List list4 = this.f13013;
                    if (list4 == null || !list4.isEmpty()) {
                        Iterator it2 = list4.iterator();
                        while (it2.hasNext()) {
                            if (((xu) it2.next()).f16403) {
                                if (sSLSocketFactory2 == null) {
                                    jk.m6318("sslSocketFactory == null");
                                    throw null;
                                }
                                if (mo3672 == null) {
                                    jk.m6318("certificateChainCleaner == null");
                                    throw null;
                                }
                                if (x509TrustManager3 == null) {
                                    jk.m6318("x509TrustManager == null");
                                    throw null;
                                }
                                return;
                            }
                        }
                    }
                    if (sSLSocketFactory2 == null && mo3672 == null && x509TrustManager3 == null && y21.m9980(this.f13035, lo.f9062)) {
                        return;
                    }
                    jk.m6318("Check failed.");
                    throw null;
                }
            }
        }
        this.f13011 = null;
        this.f13033 = null;
        this.f13012 = null;
        this.f13035 = lo.f9062;
        mo3672 = null;
        X509TrustManager x509TrustManager32 = this.f13012;
        SSLSocketFactory sSLSocketFactory22 = this.f13011;
        List list32 = this.f13029;
        list = this.f13027;
        list.getClass();
        if (!list.contains(null)) {
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final qr1 m8895() {
        qr1 qr1Var = new qr1();
        qr1Var.f12471 = this.f13028;
        qr1Var.f12470 = this.f13030;
        lr.m6826(this.f13027, qr1Var.f12472);
        lr.m6826(this.f13029, qr1Var.f12465);
        qr1Var.f12463 = this.f13022;
        qr1Var.f12464 = this.f13020;
        qr1Var.f12468 = this.f13021;
        qr1Var.f12469 = this.f13025;
        qr1Var.f12466 = this.f13026;
        qr1Var.f12467 = this.f13023;
        qr1Var.f12459 = this.f13024;
        qr1Var.f12460 = this.f13016;
        qr1Var.f12457 = this.f13017;
        qr1Var.f12458 = this.f13014;
        qr1Var.f12462 = this.f13015;
        qr1Var.f12461 = this.f13019;
        qr1Var.f12454 = this.f13018;
        qr1Var.f12455 = this.f13011;
        qr1Var.f12456 = this.f13012;
        qr1Var.f12483 = this.f13013;
        qr1Var.f12484 = this.f13040;
        qr1Var.f12478 = this.f13041;
        qr1Var.f12476 = this.f13035;
        qr1Var.f12477 = this.f13033;
        qr1Var.f12481 = this.f13034;
        qr1Var.f12482 = this.f13038;
        qr1Var.f12479 = this.f13039;
        qr1Var.O = this.f13036;
        qr1Var.f12480 = this.O;
        qr1Var.f12474 = this.f13037;
        qr1Var.f12475 = this.f13031;
        qr1Var.f12473 = this.f13032;
        return qr1Var;
    }
}
