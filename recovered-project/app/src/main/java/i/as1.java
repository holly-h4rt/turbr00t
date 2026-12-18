package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class as1 implements i81, nn {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final e81 f2834;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ur1 f2835;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ ds1 f2836;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public bs1 f2837;

    public as1(ds1 ds1Var, e81 e81Var, ur1 ur1Var) {
        ur1Var.getClass();
        this.f2836 = ds1Var;
        this.f2834 = e81Var;
        this.f2835 = ur1Var;
        e81Var.mo5099(this);
    }

    @Override // i.nn
    public final void cancel() {
        this.f2834.mo5098(this);
        ur1 ur1Var = this.f2835;
        ur1Var.getClass();
        ur1Var.f14829.remove(this);
        bs1 bs1Var = this.f2837;
        if (bs1Var != null) {
            bs1Var.cancel();
        }
        this.f2837 = null;
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        if (c81Var != c81.ON_START) {
            if (c81Var != c81.ON_STOP) {
                if (c81Var == c81.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                bs1 bs1Var = this.f2837;
                if (bs1Var != null) {
                    bs1Var.cancel();
                    return;
                }
                return;
            }
        }
        ds1 ds1Var = this.f2836;
        ds1Var.getClass();
        ur1 ur1Var = this.f2835;
        ur1Var.getClass();
        ds1Var.f4593.addLast(ur1Var);
        bs1 bs1Var2 = new bs1(ds1Var, ur1Var);
        ur1Var.f14829.add(bs1Var2);
        ds1Var.m4910();
        ur1Var.f14831 = new cs1(0, ds1Var, ds1.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
        this.f2837 = bs1Var2;
    }
}
