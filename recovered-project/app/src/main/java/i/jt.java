package i;

import android.window.OnBackInvokedDispatcher;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class jt implements i81 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f7985;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f7986;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f7987;

    public /* synthetic */ jt(int i2, Object obj, Object obj2) {
        this.f7985 = i2;
        this.f7986 = obj;
        this.f7987 = obj2;
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        int i2 = this.f7985;
        Object obj = this.f7987;
        Object obj2 = this.f7986;
        if (i2 != 0) {
            yk1 yk1Var = (yk1) obj2;
            il1 il1Var = (il1) obj;
            yk1Var.getClass();
            if (c81Var == c81.ON_DESTROY) {
                yk1Var.m10144(il1Var);
                return;
            }
            return;
        }
        ds1 ds1Var = (ds1) obj2;
        tt ttVar = (tt) obj;
        ds1Var.getClass();
        if (c81Var == c81.ON_CREATE) {
            OnBackInvokedDispatcher m6626 = kt.f8569.m6626(ttVar);
            m6626.getClass();
            ds1Var.f4589 = m6626;
            ds1Var.m4911(ds1Var.f4592);
        }
    }
}
