package i;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class x4 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final List f16056;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final lo f16057;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final bc f16058;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final HostnameVerifier f16059;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final tw0 f16060;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final List f16061;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final Proxy f16062;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final ProxySelector f16063;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final SocketFactory f16064;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final d80 f16065;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final SSLSocketFactory f16066;

    public x4(String str, int i2, d80 d80Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, lo loVar, bc bcVar, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        d80Var.getClass();
        socketFactory.getClass();
        bcVar.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.f16065 = d80Var;
        this.f16064 = socketFactory;
        this.f16066 = sSLSocketFactory;
        this.f16059 = hostnameVerifier;
        this.f16057 = loVar;
        this.f16058 = bcVar;
        this.f16062 = proxy;
        this.f16063 = proxySelector;
        sw0 sw0Var = new sw0();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            sw0Var.f13644 = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                jk.m6316("unexpected scheme: ".concat(str2));
                throw null;
            }
            sw0Var.f13644 = "https";
        }
        String m8830 = re3.m8830(e10.m5041(0, 0, 7, str));
        if (m8830 == null) {
            jk.m6316("unexpected host: ".concat(str));
            throw null;
        }
        sw0Var.f13640 = m8830;
        if (1 > i2 || i2 >= 65536) {
            jk.m6317(f30.m5276(i2, "unexpected port: "));
            throw null;
        }
        sw0Var.f13638 = i2;
        this.f16060 = sw0Var.m9194();
        this.f16061 = ve3.m9666(list);
        this.f16056 = ve3.m9666(list2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x4) {
            x4 x4Var = (x4) obj;
            if (y21.m9980(this.f16060, x4Var.f16060) && m9874(x4Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f16057) + ((Objects.hashCode(this.f16059) + ((Objects.hashCode(this.f16066) + ((Objects.hashCode(this.f16062) + ((this.f16063.hashCode() + ((this.f16056.hashCode() + ((this.f16061.hashCode() + ((this.f16058.hashCode() + ((this.f16065.hashCode() + vs1.m9747(527, 31, this.f16060.f14281)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        tw0 tw0Var = this.f16060;
        sb.append(tw0Var.f14279);
        sb.append(':');
        sb.append(tw0Var.f14277);
        sb.append(", ");
        Proxy proxy = this.f16062;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.f16063;
        }
        return zw1.m10446(sb, str, '}');
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m9874(x4 x4Var) {
        x4Var.getClass();
        return y21.m9980(this.f16065, x4Var.f16065) && y21.m9980(this.f16058, x4Var.f16058) && y21.m9980(this.f16061, x4Var.f16061) && y21.m9980(this.f16056, x4Var.f16056) && y21.m9980(this.f16063, x4Var.f16063) && y21.m9980(this.f16062, x4Var.f16062) && y21.m9980(this.f16066, x4Var.f16066) && y21.m9980(this.f16059, x4Var.f16059) && y21.m9980(this.f16057, x4Var.f16057) && this.f16060.f14277 == x4Var.f16060.f14277;
    }
}
