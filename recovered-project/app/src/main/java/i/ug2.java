package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ug2 implements gi2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f14681;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public float f14682;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f14683;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int f14684;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f14685;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f14686;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public double f14687;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public double f14688;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public double f14689;

    @Override // i.gi2
    public final float getInterpolation(float f) {
        double d = f - this.f14683;
        if (d > 0.0d) {
            double d2 = this.f14687;
            double d3 = this.f14688;
            int sqrt = (int) ((9.0d / ((Math.sqrt(d2 / this.f14685) * d) * 4.0d)) + 1.0d);
            double d4 = d / sqrt;
            int i2 = 0;
            while (i2 < sqrt) {
                float f2 = this.f14681;
                double d5 = f2;
                double d6 = this.f14689;
                double d7 = d4;
                float f3 = this.f14682;
                double d8 = f3;
                double d9 = ((-d2) * (d5 - d6)) - (d3 * d8);
                double d10 = this.f14685;
                double d11 = (((d9 / d10) * d7) / 2.0d) + d8;
                double d12 = ((((-((((d7 * d11) / 2.0d) + d5) - d6)) * d2) - (d11 * d3)) / d10) * d7;
                float f4 = f3 + ((float) d12);
                this.f14682 = f4;
                float f5 = f2 + ((float) (((d12 / 2.0d) + d8) * d7));
                this.f14681 = f5;
                int i3 = this.f14684;
                if (i3 > 0) {
                    if (f5 < 0.0f && (i3 & 1) == 1) {
                        f5 = -f5;
                        this.f14681 = f5;
                        f4 = -f4;
                        this.f14682 = f4;
                    }
                    if (f5 > 1.0f && (i3 & 2) == 2) {
                        this.f14681 = 2.0f - f5;
                        this.f14682 = -f4;
                    }
                }
                i2++;
                d4 = d7;
            }
        }
        this.f14683 = f;
        if (mo5638()) {
            this.f14681 = (float) this.f14689;
        }
        return this.f14681;
    }

    @Override // i.gi2
    /* renamed from: ۦۖۨ */
    public final float mo5637() {
        return 0.0f;
    }

    @Override // i.gi2
    /* renamed from: ۦۖ۫ */
    public final boolean mo5638() {
        double d = this.f14681 - this.f14689;
        double d2 = this.f14687;
        double d3 = this.f14682;
        return Math.sqrt((((d2 * d) * d) + ((d3 * d3) * ((double) this.f14685))) / d2) <= ((double) this.f14686);
    }
}
