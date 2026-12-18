package i;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.Locale;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w01 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int f15507;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final SocketAddress f15508;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final InetAddress f15509;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Proxy.Type f15510;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean f15511;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f15512;

    public w01(boolean z, Proxy proxy) {
        this.f15511 = z;
        this.f15510 = proxy.type();
        SocketAddress address = proxy.address();
        if (!(address instanceof InetSocketAddress)) {
            this.f15512 = null;
            this.f15509 = null;
            this.f15507 = -1;
            this.f15508 = address;
            return;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) address;
        InetAddress address2 = inetSocketAddress.getAddress();
        String hostString = inetSocketAddress.getHostString();
        this.f15512 = address2 == null ? hostString == null ? "" : hostString.toLowerCase(Locale.ROOT) : null;
        this.f15509 = address2;
        this.f15507 = inetSocketAddress.getPort();
        this.f15508 = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w01) {
            w01 w01Var = (w01) obj;
            if (this.f15511 == w01Var.f15511 && this.f15507 == w01Var.f15507 && this.f15510 == w01Var.f15510 && Objects.equals(this.f15512, w01Var.f15512) && Objects.equals(this.f15509, w01Var.f15509) && Objects.equals(this.f15508, w01Var.f15508)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f15511), this.f15510, this.f15512, this.f15509, Integer.valueOf(this.f15507), this.f15508);
    }
}
