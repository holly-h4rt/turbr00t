package i;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w11 extends ConnectivityManager.NetworkCallback {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final /* synthetic */ int f15520 = 0;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f15521;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15522 = 1;

    public w11(np1 np1Var) {
        this.f15521 = np1Var;
    }

    public w11(z20 z20Var) {
        this.f15521 = z20Var;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onBlockedStatusChanged(Network network, boolean z) {
        if (this.f15522 != 1) {
            super.onBlockedStatusChanged(network, z);
            return;
        }
        network.getClass();
        if (network.equals(((np1) this.f15521).f10337.getActiveNetwork())) {
            qb1 m8390 = qb1.m8390();
            String str = mp1.f9743;
            m8390.getClass();
            np1 np1Var = (np1) this.f15521;
            Object obj = np1Var.f10893;
            if (obj == null) {
                obj = np1Var.mo7564();
            }
            lp1 lp1Var = (lp1) obj;
            np1 np1Var2 = (np1) this.f15521;
            synchronized (np1Var2.f10339) {
                if (np1Var2.f10340 == z) {
                    return;
                }
                np1Var2.f10340 = z;
                ((np1) this.f15521).m7764(new lp1(lp1Var.f9087, lp1Var.f9086, lp1Var.f9088, lp1Var.f9085, z));
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        int i2 = this.f15522;
        network.getClass();
        networkCapabilities.getClass();
        qb1 m8390 = qb1.m8390();
        if (i2 == 0) {
            String str = oc3.f10659;
            m8390.getClass();
            ((z20) this.f15521).invoke(iw.f7444);
        } else {
            String str2 = mp1.f9743;
            networkCapabilities.toString();
            m8390.getClass();
            np1 np1Var = (np1) this.f15521;
            np1Var.m7764(mp1.m7310(np1Var.f10337, np1Var.f10340));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        int i2 = this.f15522;
        Object obj = this.f15521;
        network.getClass();
        qb1 m8390 = qb1.m8390();
        if (i2 != 0) {
            String str = mp1.f9743;
            m8390.getClass();
            ((np1) obj).m7764(new lp1(false, false, false, false, false));
        } else {
            String str2 = oc3.f10659;
            m8390.getClass();
            ((z20) obj).invoke(new jw(7));
        }
    }
}
