package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class aj1 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ bj1 f2751;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f2752;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f2753;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final py f2754;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float f2755;

    public aj1(bj1 bj1Var, py pyVar, float f, float f2) {
        pyVar.getClass();
        this.f2751 = bj1Var;
        this.f2754 = pyVar;
        if (f2 < f) {
            jk.m6316("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            throw null;
        }
        this.f2753 = bj1Var.f3299.m5310(pyVar);
        this.f2755 = f;
        this.f2752 = f2;
    }

    public final String toString() {
        return "MeasuredCubic(outlineProgress=[" + this.f2755 + " .. " + this.f2752 + "], size=" + this.f2753 + ", cubic=" + this.f2754 + ')';
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [i.e6] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ut1 m3511(float f) {
        float f2 = this.f2755;
        float f3 = this.f2752;
        if (f2 > f3) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
        }
        if (f < f2) {
            f = f2;
        } else if (f > f3) {
            f = f3;
        }
        float f4 = (f - f2) / (f3 - f2);
        bj1 bj1Var = this.f2751;
        final f6 f6Var = bj1Var.f3299;
        final float f5 = f4 * this.f2753;
        f6Var.getClass();
        final py pyVar = this.f2754;
        pyVar.getClass();
        float[] fArr = pyVar.f11894;
        final float m5305 = f43.m5305(fArr[0] - f6Var.f5408, fArr[1] - f6Var.f5407);
        ?? r5 = new Object() { // from class: i.e6
            /* renamed from: ۦۖ۫, reason: contains not printable characters */
            public final float m5079(float f6) {
                py pyVar2 = py.this;
                pyVar2.getClass();
                f6 f6Var2 = f6Var;
                f6Var2.getClass();
                long m8287 = pyVar2.m8287(f6);
                return Math.abs(f43.m5303(f43.m5305(e10.m5023(m8287) - f6Var2.f5408, e10.m5017(m8287) - f6Var2.f5407) - m5305, f43.f5392) - f5);
            }
        };
        float f6 = 1.0f;
        float f7 = 0.0f;
        while (f6 - f7 > 1.0E-5f) {
            float f8 = ((f7 * 2.0f) + f6) / 3.0f;
            float f9 = ((2.0f * f6) + f7) / 3.0f;
            if (r5.m5079(f8) < r5.m5079(f9)) {
                f6 = f9;
            } else {
                f7 = f8;
            }
        }
        float f10 = (f7 + f6) / 2.0f;
        if (0.0f > f10 || f10 > 1.0f) {
            jk.m6316("Cubic cut point is expected to be between 0 and 1");
            return null;
        }
        ut1 m8284 = pyVar.m8284(f10);
        return new ut1(new aj1(bj1Var, (py) m8284.f14851, this.f2755, f), new aj1(bj1Var, (py) m8284.f14852, f, this.f2752));
    }
}
