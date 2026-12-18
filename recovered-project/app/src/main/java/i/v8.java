package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class v8 {

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final double[] f15037 = new double[91];

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f15038;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f15039;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public double f15040;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public double f15041;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public double f15042;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public double f15043;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public double f15044;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public double f15045;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public double f15046;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public double f15047;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public double f15048;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public double f15049;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public double f15050;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public double f15051;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public double f15052;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public double f15053;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public double[] f15054;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public double f15055;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final double m9617() {
        return (this.f15050 * this.f15045) + this.f15043;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final double m9618() {
        return (this.f15042 * this.f15044) + this.f15040;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final double m9619(double d) {
        double d2 = (d - this.f15055) * this.f15049;
        double d3 = this.f15051;
        return ((this.f15052 - d3) * d2) + d3;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m9620(double d) {
        double d2 = (this.f15038 ? this.f15048 - d : d - this.f15055) * this.f15049;
        double d3 = 0.0d;
        if (d2 > 0.0d) {
            d3 = 1.0d;
            if (d2 < 1.0d) {
                double[] dArr = this.f15054;
                double length = d2 * (dArr.length - 1);
                int i2 = (int) length;
                double d4 = dArr[i2];
                d3 = ((dArr[i2 + 1] - d4) * (length - i2)) + d4;
            }
        }
        double d5 = d3 * 1.5707963267948966d;
        this.f15045 = Math.sin(d5);
        this.f15044 = Math.cos(d5);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final double m9621() {
        double d = this.f15050 * this.f15044;
        double d2 = (-this.f15042) * this.f15045;
        double hypot = this.f15041 / Math.hypot(d, d2);
        return this.f15038 ? (-d2) * hypot : d2 * hypot;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final double m9622() {
        double d = this.f15050 * this.f15044;
        double hypot = this.f15041 / Math.hypot(d, (-this.f15042) * this.f15045);
        if (this.f15038) {
            d = -d;
        }
        return d * hypot;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final double m9623(double d) {
        double d2 = (d - this.f15055) * this.f15049;
        double d3 = this.f15046;
        return ((this.f15047 - d3) * d2) + d3;
    }
}
