package i;

import android.support.v4.media.session.PlaybackStateCompat;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qr1 {
    public int O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public SocketFactory f12454;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public SSLSocketFactory f12455;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public X509TrustManager f12456;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public d80 f12457;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Proxy f12458;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public hq f12459;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public nm f12460;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public bc f12461;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ProxySelector f12462;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public c53 f12463;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public boolean f12464;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f12466;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f12467;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f12468;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public p12 f12469;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public mz f12470;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public em2 f12473;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public long f12474;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public ed1 f12475;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public lo f12476;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public b23 f12477;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public HostnameVerifier f12478;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public int f12479;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f12480;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f12481;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f12482;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public List f12483;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public List f12484;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public p7 f12471 = new p7(7);

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ArrayList f12472 = new ArrayList();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f12465 = new ArrayList();

    public qr1() {
        String str = ve3.f15212;
        this.f12463 = new c53(22);
        this.f12464 = true;
        this.f12468 = true;
        p12 p12Var = bc.f3121;
        this.f12469 = p12Var;
        this.f12466 = true;
        this.f12467 = true;
        this.f12459 = fx.f5793;
        this.f12457 = d80.f4270;
        this.f12461 = p12Var;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.f12454 = socketFactory;
        this.f12483 = rr1.f13010;
        this.f12484 = rr1.f13009;
        this.f12478 = pr1.f11798;
        this.f12476 = lo.f9062;
        this.f12482 = 10000;
        this.f12479 = 10000;
        this.O = 10000;
        this.f12480 = 60000;
        this.f12474 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8693(bc bcVar) {
        bcVar.getClass();
        if (!bcVar.equals(this.f12461)) {
            this.f12475 = null;
        }
        this.f12461 = bcVar;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8694(Proxy proxy) {
        if (!y21.m9980(proxy, this.f12458)) {
            this.f12475 = null;
        }
        this.f12458 = proxy;
    }
}
