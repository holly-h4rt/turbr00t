package i;

import android.net.ConnectivityManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class iu implements lq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7424;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f7425;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f7426;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f7427;

    public /* synthetic */ iu(Object obj, Object obj2, Object obj3, int i2) {
        this.f7424 = i2;
        this.f7425 = obj;
        this.f7427 = obj2;
        this.f7426 = obj3;
    }

    @Override // i.lq0
    public final Object invoke() {
        int i2 = this.f7424;
        Object obj = this.f7426;
        Object obj2 = this.f7427;
        Object obj3 = this.f7425;
        if (i2 == 0) {
            b23 b23Var = ((lo) obj3).f9063;
            b23Var.getClass();
            return b23Var.mo3658(((x4) obj).f16060.f14279, ((ws0) obj2).m9836());
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) obj2;
        w11 w11Var = (w11) obj;
        if (((w32) obj3).f15545) {
            qb1 m8390 = qb1.m8390();
            String str = oc3.f10659;
            m8390.getClass();
            connectivityManager.unregisterNetworkCallback(w11Var);
        }
        return zw2.f17509;
    }
}
