package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zb2 extends ne0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public double f17232;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public double f17233;

    @Override // i.ne0
    /* renamed from: ۦۖۨ */
    public final double mo5150(double d) {
        double d2 = this.f17233;
        double d3 = this.f17232;
        if (d < d2) {
            return (d2 * d) / (((d2 - d) * d3) + d);
        }
        return ((d - 1.0d) * (1.0d - d2)) / ((1.0d - d) - ((d2 - d) * d3));
    }

    @Override // i.ne0
    /* renamed from: ۦۖ۬ */
    public final double mo5151(double d) {
        double d2 = this.f17233;
        double d3 = this.f17232;
        if (d < d2) {
            double d4 = d3 * d2 * d2;
            double d5 = ((d2 - d) * d3) + d;
            return d4 / (d5 * d5);
        }
        double d6 = d2 - 1.0d;
        double d7 = (((d2 - d) * (-d3)) - d) + 1.0d;
        return ((d6 * d3) * d6) / (d7 * d7);
    }
}
