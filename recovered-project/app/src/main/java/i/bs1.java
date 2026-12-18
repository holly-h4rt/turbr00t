package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bs1 implements nn {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ur1 f3405;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ds1 f3406;

    public bs1(ds1 ds1Var, ur1 ur1Var) {
        ur1Var.getClass();
        this.f3406 = ds1Var;
        this.f3405 = ur1Var;
    }

    @Override // i.nn
    public final void cancel() {
        ds1 ds1Var = this.f3406;
        t9 t9Var = ds1Var.f4593;
        ur1 ur1Var = this.f3405;
        t9Var.remove(ur1Var);
        if (y21.m9980(ds1Var.f4595, ur1Var)) {
            ur1Var.getClass();
            ds1Var.f4595 = null;
        }
        ur1Var.getClass();
        ur1Var.f14829.remove(this);
        lq0 lq0Var = ur1Var.f14831;
        if (lq0Var != null) {
            lq0Var.invoke();
        }
        ur1Var.f14831 = null;
    }
}
