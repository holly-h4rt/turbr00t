package i;

import androidx.fragment.app.Fragment;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ua1 extends va1 implements i81 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final Fragment f14535;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ wa1 f14536;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua1(wa1 wa1Var, Fragment fragment, nr1 nr1Var) {
        super(wa1Var, nr1Var);
        this.f14536 = wa1Var;
        this.f14535 = fragment;
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        Fragment fragment = this.f14535;
        d81 d81Var = ((n81) fragment.getLifecycle()).f10101;
        if (d81Var == d81.f4273) {
            this.f14536.m9782(this.f15100);
            return;
        }
        d81 d81Var2 = null;
        while (d81Var2 != d81Var) {
            m9626(mo9289());
            d81Var2 = d81Var;
            d81Var = ((n81) fragment.getLifecycle()).f10101;
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [int, boolean] */
    @Override // i.va1
    /* renamed from: ۦۖۡ */
    public final boolean mo9289() {
        return (~((n81) this.f14535.getLifecycle()).f10101.compareTo(d81.f4275)) >>> 31;
    }

    @Override // i.va1
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void mo9464() {
        this.f14535.getLifecycle().mo5098(this);
    }

    @Override // i.va1
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean mo9465(Fragment fragment) {
        return this.f14535 == fragment;
    }
}
