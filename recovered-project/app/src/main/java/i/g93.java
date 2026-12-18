package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g93 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final g93 f6017;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final float f6018;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final float f6019;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final float f6020;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final float f6021;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final float f6022;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final float[] f6023;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final float f6024;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f6025;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f6026;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f6027;

    static {
        float[] fArr = qk0.f12357;
        float m8592 = (float) ((qk0.m8592() * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = qk0.f12356;
        float f = fArr[0];
        float[] fArr3 = fArr2[0];
        float f2 = fArr3[0] * f;
        float f3 = fArr[1];
        float f4 = (fArr3[1] * f3) + f2;
        float f5 = fArr[2];
        float f6 = (fArr3[2] * f5) + f4;
        float[] fArr4 = fArr2[1];
        float f7 = (fArr4[2] * f5) + (fArr4[1] * f3) + (fArr4[0] * f);
        float[] fArr5 = fArr2[2];
        float f8 = (f5 * fArr5[2]) + (f3 * fArr5[1]) + (f * fArr5[0]);
        float exp = (1.0f - (((float) Math.exp(((-m8592) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d = exp;
        if (d > 1.0d) {
            exp = 1.0f;
        } else if (d < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f6) * exp) + 1.0f) - exp, (((100.0f / f7) * exp) + 1.0f) - exp, (((100.0f / f8) * exp) + 1.0f) - exp};
        float f9 = 1.0f / ((5.0f * m8592) + 1.0f);
        float f10 = f9 * f9 * f9 * f9;
        float f11 = 1.0f - f10;
        float cbrt = (0.1f * f11 * f11 * ((float) Math.cbrt(m8592 * 5.0d))) + (f10 * m8592);
        float m85922 = qk0.m8592() / fArr[1];
        double d2 = m85922;
        float sqrt = ((float) Math.sqrt(d2)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d2, 0.2d));
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * cbrt) * f6) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * cbrt) * f7) / 100.0d, 0.42d), (float) Math.pow(((fArr6[2] * cbrt) * f8) / 100.0d, 0.42d)};
        float f12 = fArr7[0];
        float f13 = (f12 * 400.0f) / (f12 + 27.13f);
        float f14 = fArr7[1];
        float f15 = (f14 * 400.0f) / (f14 + 27.13f);
        float f16 = fArr7[2];
        float[] fArr8 = {f13, f15, (400.0f * f16) / (f16 + 27.13f)};
        f6017 = new g93(m85922, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * pow, pow, pow, 0.69f, 1.0f, fArr6, cbrt, (float) Math.pow(cbrt, 0.25d), sqrt);
    }

    public g93(float f, float f2, float f3, float f4, float f5, float f6, float[] fArr, float f7, float f8, float f9) {
        this.f6019 = f;
        this.f6026 = f2;
        this.f6025 = f3;
        this.f6027 = f4;
        this.f6020 = f5;
        this.f6018 = f6;
        this.f6023 = fArr;
        this.f6024 = f7;
        this.f6021 = f8;
        this.f6022 = f9;
    }
}
