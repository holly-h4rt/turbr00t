package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class r92 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f12827;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f12828;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f12829;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float f12830;

    public r92(float f, float f2, float f3, float f4) {
        this.f12830 = 0.0f;
        this.f12827 = 0.0f;
        this.f12829 = f;
        this.f12828 = f2;
        double sqrt = Math.sqrt((f4 * f4) + (f3 * f3));
        if (sqrt != 0.0d) {
            this.f12830 = (float) (f3 / sqrt);
            this.f12827 = (float) (f4 / sqrt);
        }
    }

    public final String toString() {
        return "(" + this.f12829 + "," + this.f12828 + " " + this.f12830 + "," + this.f12827 + ")";
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m8794(r92 r92Var) {
        this.f12830 += r92Var.f12830;
        this.f12827 += r92Var.f12827;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m8795(float f, float f2) {
        float f3 = f - this.f12829;
        float f4 = f2 - this.f12828;
        double sqrt = Math.sqrt((f4 * f4) + (f3 * f3));
        if (sqrt != 0.0d) {
            this.f12830 += (float) (f3 / sqrt);
            this.f12827 += (float) (f4 / sqrt);
        }
    }
}
