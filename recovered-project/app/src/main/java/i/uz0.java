package i;

import android.net.ConnectivityManager;
import android.net.Network;
import idm.internet.download.manager.IDMVpnService;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uz0 extends ConnectivityManager.NetworkCallback {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ CountDownLatch f14928;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ HashSet f14929;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ IDMVpnService f14930;

    public uz0(IDMVpnService iDMVpnService, HashSet hashSet, CountDownLatch countDownLatch) {
        this.f14930 = iDMVpnService;
        this.f14929 = hashSet;
        this.f14928 = countDownLatch;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        if (this.f14929.contains(network)) {
            return;
        }
        this.f14930.f17885 = network;
        this.f14928.countDown();
    }
}
