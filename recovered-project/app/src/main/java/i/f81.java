package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f81 implements i81, tx {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final e81 f5430;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final kx f5431;

    public f81(e81 e81Var, kx kxVar) {
        kxVar.getClass();
        this.f5430 = e81Var;
        this.f5431 = kxVar;
        if (((n81) e81Var).f10101 == d81.f4273) {
            bd3.m3748(kxVar, null);
        }
    }

    @Override // i.i81
    public final void onStateChanged(k81 k81Var, c81 c81Var) {
        e81 e81Var = this.f5430;
        if (((n81) e81Var).f10101.compareTo(d81.f4273) <= 0) {
            e81Var.mo5098(this);
            bd3.m3748(this.f5431, null);
        }
    }

    @Override // i.tx
    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final kx mo5326() {
        return this.f5431;
    }
}
