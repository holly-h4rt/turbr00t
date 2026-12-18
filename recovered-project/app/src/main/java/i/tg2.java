package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class tg2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public double f14063;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public double f14064;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public double f14065;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public double f14066;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final f6 f14067;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public double f14068;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public double f14069;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public double f14070;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public double f14071;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f14072;

    /* JADX WARN: Type inference failed for: r0v4, types: [i.f6, java.lang.Object] */
    public tg2() {
        this.f14071 = 38.72983346207417d;
        this.f14070 = 0.5d;
        this.f14072 = false;
        this.f14066 = Double.MAX_VALUE;
        this.f14067 = new Object();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [i.f6, java.lang.Object] */
    public tg2(float f) {
        this.f14071 = 38.72983346207417d;
        this.f14070 = 0.5d;
        this.f14072 = false;
        this.f14067 = new Object();
        this.f14066 = f;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9325(float f) {
        if (f <= 0.0f) {
            jk.m6316("Spring stiffness constant must be positive.");
        } else {
            this.f14071 = Math.sqrt(f);
            this.f14072 = false;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9326(float f) {
        if (f < 0.0f) {
            jk.m6316("Damping ratio must be non-negative");
        } else {
            this.f14070 = f;
            this.f14072 = false;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final f6 m9327(double d, double d2, long j) {
        double sin;
        double cos;
        if (!this.f14072) {
            if (this.f14066 == Double.MAX_VALUE) {
                jk.m6318("Error: Final position of the spring must be set before the animation starts");
                return null;
            }
            double d3 = this.f14070;
            if (d3 > 1.0d) {
                double d4 = this.f14071;
                this.f14064 = (Math.sqrt((d3 * d3) - 1.0d) * d4) + ((-d3) * d4);
                double d5 = this.f14070;
                double d6 = this.f14071;
                this.f14068 = ((-d5) * d6) - (Math.sqrt((d5 * d5) - 1.0d) * d6);
            } else if (d3 >= 0.0d && d3 < 1.0d) {
                this.f14069 = Math.sqrt(1.0d - (d3 * d3)) * this.f14071;
            }
            this.f14072 = true;
        }
        double d7 = j / 1000.0d;
        double d8 = d - this.f14066;
        double d9 = this.f14070;
        if (d9 > 1.0d) {
            double d10 = this.f14068;
            double d11 = ((d10 * d8) - d2) / (d10 - this.f14064);
            double d12 = d8 - d11;
            sin = (Math.pow(2.718281828459045d, this.f14064 * d7) * d11) + (Math.pow(2.718281828459045d, d10 * d7) * d12);
            double d13 = this.f14068;
            double pow = Math.pow(2.718281828459045d, d13 * d7) * d12 * d13;
            double d14 = this.f14064;
            cos = (Math.pow(2.718281828459045d, d14 * d7) * d11 * d14) + pow;
        } else if (d9 == 1.0d) {
            double d15 = this.f14071;
            double d16 = (d15 * d8) + d2;
            double d17 = (d16 * d7) + d8;
            double pow2 = Math.pow(2.718281828459045d, (-d15) * d7) * d17;
            double pow3 = Math.pow(2.718281828459045d, (-this.f14071) * d7) * d17;
            double d18 = -this.f14071;
            cos = (Math.pow(2.718281828459045d, d18 * d7) * d16) + (pow3 * d18);
            sin = pow2;
        } else {
            double d19 = 1.0d / this.f14069;
            double d20 = this.f14071;
            double d21 = ((d9 * d20 * d8) + d2) * d19;
            sin = ((Math.sin(this.f14069 * d7) * d21) + (Math.cos(this.f14069 * d7) * d8)) * Math.pow(2.718281828459045d, (-d9) * d20 * d7);
            double d22 = this.f14071;
            double d23 = this.f14070;
            double d24 = (-d22) * sin * d23;
            double pow4 = Math.pow(2.718281828459045d, (-d23) * d22 * d7);
            double d25 = this.f14069;
            double sin2 = Math.sin(d25 * d7) * (-d25) * d8;
            double d26 = this.f14069;
            cos = (((Math.cos(d26 * d7) * d21 * d26) + sin2) * pow4) + d24;
        }
        float f = (float) (sin + this.f14066);
        f6 f6Var = this.f14067;
        f6Var.f5408 = f;
        f6Var.f5407 = (float) cos;
        return f6Var;
    }
}
