package i;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ce2 extends ConnectivityManager.NetworkCallback {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static boolean f3687;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static Boolean f3688;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static NetworkCapabilities f3689;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ce2 f3691 = new ConnectivityManager.NetworkCallback();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Object f3690 = new Object();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final LinkedHashMap f3692 = new LinkedHashMap();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static void m3957() {
        ArrayList arrayList = new ArrayList();
        synchronized (f3690) {
            if (!f3687 || f3688 == null) {
                qb1 m8390 = qb1.m8390();
                String str = oc3.f10659;
                m8390.getClass();
                return;
            }
            for (Map.Entry entry : f3692.entrySet()) {
                mq0 mq0Var = (mq0) entry.getKey();
                NetworkRequest networkRequest = (NetworkRequest) entry.getValue();
                ce2 ce2Var = f3691;
                NetworkCapabilities networkCapabilities = f3689;
                ce2Var.getClass();
                arrayList.add(new ut1(mq0Var, m3958(networkRequest, networkCapabilities) ? iw.f7444 : new jw(7)));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ut1 ut1Var = (ut1) it.next();
                ((mq0) ut1Var.f14851).invoke((kw) ut1Var.f14852);
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m3958(NetworkRequest networkRequest, NetworkCapabilities networkCapabilities) {
        Boolean bool = f3688;
        bool.getClass();
        return !bool.booleanValue() && networkRequest.canBeSatisfiedBy(networkCapabilities);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onBlockedStatusChanged(Network network, boolean z) {
        network.getClass();
        qb1 m8390 = qb1.m8390();
        String str = oc3.f10659;
        m8390.getClass();
        synchronized (f3690) {
            if (y21.m9980(f3688, Boolean.valueOf(z))) {
                return;
            }
            f3688 = Boolean.valueOf(z);
            m3957();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        network.getClass();
        networkCapabilities.getClass();
        qb1 m8390 = qb1.m8390();
        String str = oc3.f10659;
        m8390.getClass();
        synchronized (f3690) {
            f3689 = networkCapabilities;
            f3687 = true;
        }
        m3957();
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        network.getClass();
        qb1 m8390 = qb1.m8390();
        String str = oc3.f10659;
        m8390.getClass();
        synchronized (f3690) {
            f3689 = null;
            Iterator it = f3692.keySet().iterator();
            while (it.hasNext()) {
                ((mq0) it.next()).invoke(new jw(7));
            }
        }
    }
}
