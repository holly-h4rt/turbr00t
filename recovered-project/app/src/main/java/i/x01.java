package i;

import android.util.LruCache;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class x01 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static Proxy f15983;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static ux2 f15984;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static p22 f15985;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static ux2 f15986;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static Proxy f15987;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static p22 f15990;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final Object f15989 = new Object();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final LruCache f15988 = new LruCache(4);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m9862(Proxy proxy, Proxy proxy2) {
        SocketAddress address;
        SocketAddress address2;
        if (proxy != proxy2) {
            if (proxy != null && proxy.type() == proxy2.type()) {
                if (proxy.type() != Proxy.Type.DIRECT && (address = proxy.address()) != (address2 = proxy2.address())) {
                    if (address != null && address2 != null) {
                        if (!(address instanceof InetSocketAddress) || !(address2 instanceof InetSocketAddress)) {
                            return address.equals(address2);
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
                        InetSocketAddress inetSocketAddress2 = (InetSocketAddress) address2;
                        if (inetSocketAddress.getPort() == inetSocketAddress2.getPort()) {
                            InetAddress address3 = inetSocketAddress.getAddress();
                            InetAddress address4 = inetSocketAddress2.getAddress();
                            if (address3 != null && address4 != null) {
                                return address3.equals(address4);
                            }
                            String hostString = inetSocketAddress.getHostString();
                            String hostString2 = inetSocketAddress2.getHostString();
                            if (hostString == null || hostString2 == null || !hostString.equalsIgnoreCase(hostString2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static sr1 m9863(Proxy proxy) {
        sr1 sr1Var;
        boolean z = d43.m4567(d43.f4112).f11336;
        synchronized (f15989) {
            w01 w01Var = new w01(z, proxy);
            LruCache lruCache = f15988;
            sr1Var = (sr1) lruCache.get(w01Var);
            if (sr1Var == null) {
                sr1Var = z ? new p22(proxy) : new ux2(proxy);
                lruCache.put(w01Var, sr1Var);
            }
        }
        return sr1Var;
    }
}
