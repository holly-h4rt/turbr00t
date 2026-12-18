package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g51 extends d51 {

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final Object f5951;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final eq f5952;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final i51 f5953;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final h51 f5954;

    public g51(i51 i51Var, h51 h51Var, eq eqVar, Object obj) {
        this.f5953 = i51Var;
        this.f5954 = h51Var;
        this.f5952 = eqVar;
        this.f5951 = obj;
    }

    @Override // i.d51
    /* renamed from: ۥۡ۬ۗ */
    public final boolean mo4050() {
        return false;
    }

    @Override // i.d51
    /* renamed from: ۦۖۖ */
    public final void mo4051(Throwable th) {
        eq eqVar = this.f5952;
        eq m5987 = i51.m5987(eqVar);
        i51 i51Var = this.f5953;
        h51 h51Var = this.f5954;
        Object obj = this.f5951;
        if (m5987 == null || !i51Var.m6008(h51Var, m5987, obj)) {
            h51Var.f6476.m6508(new ea1(2), 2);
            eq m59872 = i51.m5987(eqVar);
            if (m59872 == null || !i51Var.m6008(h51Var, m59872, obj)) {
                i51Var.mo3438(i51Var.m6004(h51Var, obj));
            }
        }
    }
}
