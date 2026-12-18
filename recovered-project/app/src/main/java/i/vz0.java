package i;

import android.net.ConnectivityManager;
import android.net.Network;
import idm.internet.download.manager.IDMVpnService;
import java.util.concurrent.CountDownLatch;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vz0 extends ConnectivityManager.NetworkCallback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ CountDownLatch f15492;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15493;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f15494;

    public /* synthetic */ vz0(Object obj, CountDownLatch countDownLatch, int i2) {
        this.f15493 = i2;
        this.f15494 = obj;
        this.f15492 = countDownLatch;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        if (this.f15493 != 0) {
            super.onAvailable(network);
        } else {
            m9762(network, false);
            this.f15492.countDown();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        if (this.f15493 == 0) {
            m9762(network, true);
        } else if (network.equals((Network) this.f15494)) {
            this.f15492.countDown();
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m9762(Network network, boolean z) {
        synchronized (((IDMVpnService) this.f15494).f17880) {
            if (((IDMVpnService) this.f15494).O == this) {
                if (z) {
                    if (IDMVpnService.m10738(network, ((IDMVpnService) this.f15494).f17884)) {
                        network = null;
                    }
                }
                if (!IDMVpnService.m10738(network, ((IDMVpnService) this.f15494).f17884)) {
                    ((IDMVpnService) this.f15494).f17884 = network;
                    ((IDMVpnService) this.f15494).f17883.incrementAndGet();
                    IDMVpnService.f17865.evictAll();
                    ((IDMVpnService) this.f15494).m10751();
                    if (((IDMVpnService) this.f15494).f17871 != null) {
                        ((IDMVpnService) this.f15494).setUnderlyingNetworks(network == null ? new Network[0] : new Network[]{network});
                    }
                }
            }
        }
    }
}
