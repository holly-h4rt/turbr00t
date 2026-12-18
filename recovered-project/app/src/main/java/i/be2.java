package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class be2 extends v0 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public qn f3236;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public long f3237;

    @Override // i.v0
    /* renamed from: ۦۖۨ */
    public final bx[] mo3501(u0 u0Var) {
        long j = this.f3237;
        this.f3237 = -1L;
        this.f3236 = null;
        return ((ae2) u0Var).m3463(j);
    }

    @Override // i.v0
    /* renamed from: ۦۖ۫ */
    public final boolean mo3502(u0 u0Var) {
        ae2 ae2Var = (ae2) u0Var;
        if (this.f3237 >= 0) {
            return false;
        }
        long j = ae2Var.f2689;
        if (j < ae2Var.f2690) {
            ae2Var.f2690 = j;
        }
        this.f3237 = j;
        return true;
    }
}
