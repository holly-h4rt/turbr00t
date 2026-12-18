package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class yd2 implements x70 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ae2 f16724;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final long f16725;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final qn f16726;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f16727;

    public yd2(ae2 ae2Var, long j, Object obj, qn qnVar) {
        this.f16724 = ae2Var;
        this.f16725 = j;
        this.f16727 = obj;
        this.f16726 = qnVar;
    }

    @Override // i.x70
    /* renamed from: ۦۖ۬ */
    public final void mo3544() {
        ae2 ae2Var = this.f16724;
        synchronized (ae2Var) {
            if (this.f16725 >= ae2Var.m3453()) {
                Object[] objArr = ae2Var.f2688;
                objArr.getClass();
                long j = this.f16725;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    y21.m9981(objArr, j, y21.f16516);
                    ae2Var.m3455();
                }
            }
        }
    }
}
