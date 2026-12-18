package i;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sq1 extends ProxySelector {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final sq1 f13582 = new ProxySelector();

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return qe3.m8502(Proxy.NO_PROXY);
        }
        jk.m6316("uri must not be null");
        return null;
    }
}
