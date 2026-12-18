package i;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f72 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Proxy f5425;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final x4 f5426;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final InetSocketAddress f5427;

    public f72(x4 x4Var, Proxy proxy, InetSocketAddress inetSocketAddress) {
        inetSocketAddress.getClass();
        this.f5426 = x4Var;
        this.f5425 = proxy;
        this.f5427 = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f72) {
            f72 f72Var = (f72) obj;
            if (f72Var.f5426.equals(this.f5426) && f72Var.f5425.equals(this.f5425) && y21.m9980(f72Var.f5427, this.f5427)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5427.hashCode() + ((this.f5425.hashCode() + ((this.f5426.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        String hostAddress;
        StringBuilder sb = new StringBuilder();
        tw0 tw0Var = this.f5426.f16060;
        String str = tw0Var.f14279;
        InetSocketAddress inetSocketAddress = this.f5427;
        InetAddress address = inetSocketAddress.getAddress();
        String m8830 = (address == null || (hostAddress = address.getHostAddress()) == null) ? null : re3.m8830(hostAddress);
        if (cj2.m3991(str, ':')) {
            vs1.m9756(sb, "[", str, "]");
        } else {
            sb.append(str);
        }
        if (tw0Var.f14277 != inetSocketAddress.getPort() || str.equals(m8830)) {
            sb.append(":");
            sb.append(tw0Var.f14277);
        }
        if (!str.equals(m8830)) {
            sb.append(this.f5425.equals(Proxy.NO_PROXY) ? " at " : " via proxy ");
            if (m8830 == null) {
                sb.append("<unresolved>");
            } else if (cj2.m3991(m8830, ':')) {
                vs1.m9756(sb, "[", m8830, "]");
            } else {
                sb.append(m8830);
            }
            sb.append(":");
            sb.append(inetSocketAddress.getPort());
        }
        return sb.toString();
    }
}
