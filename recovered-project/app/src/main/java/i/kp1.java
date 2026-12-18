package i;

import android.net.ConnectivityManager;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kp1 implements fv {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ConnectivityManager f8495;

    public kp1(ConnectivityManager connectivityManager) {
        this.f8495 = connectivityManager;
    }

    @Override // i.fv
    /* renamed from: ۦۖۨ */
    public final boolean mo5449(jd3 jd3Var) {
        if (mo5451(jd3Var)) {
            jk.m6318("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
        }
        return false;
    }

    @Override // i.fv
    /* renamed from: ۦۖ۫ */
    public final en mo5450(gw gwVar) {
        gwVar.getClass();
        return new en(new fp(gwVar, this, null, 5), vf0.f15229, -2, al.f2770);
    }

    @Override // i.fv
    /* renamed from: ۦۖ۬ */
    public final boolean mo5451(jd3 jd3Var) {
        jd3Var.getClass();
        return (jd3Var.f7712.m5703() == null && jd3Var.f7712.f6359 == op1.f10838) ? false : true;
    }
}
