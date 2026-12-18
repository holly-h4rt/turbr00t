package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ii2 implements gi2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f7272;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f7273;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f7274;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public float f7275;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f7276;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public float f7277;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f7278;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f7279;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int f7280;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f7281;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f7282;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f7283;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float f7284;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float f7285;

    @Override // i.gi2
    public final float getInterpolation(float f) {
        float f2;
        float f3 = this.f7278;
        if (f <= f3) {
            float f4 = this.f7284;
            f2 = ((((this.f7283 - f4) * f) * f) / (f3 * 2.0f)) + (f4 * f);
        } else {
            int i2 = this.f7280;
            if (i2 == 1) {
                f2 = this.f7281;
            } else {
                float f5 = f - f3;
                float f6 = this.f7276;
                if (f5 < f6) {
                    float f7 = this.f7281;
                    float f8 = this.f7283;
                    f2 = ((((this.f7285 - f8) * f5) * f5) / (f6 * 2.0f)) + (f8 * f5) + f7;
                } else if (i2 == 2) {
                    f2 = this.f7282;
                } else {
                    float f9 = f5 - f6;
                    float f10 = this.f7277;
                    if (f9 <= f10) {
                        float f11 = this.f7282;
                        float f12 = this.f7285 * f9;
                        f2 = (f11 + f12) - ((f12 * f9) / (f10 * 2.0f));
                    } else {
                        f2 = this.f7279;
                    }
                }
            }
        }
        this.f7272 = f2;
        this.f7273 = f;
        boolean z = this.f7274;
        float f13 = this.f7275;
        return z ? f13 - f2 : f13 + f2;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m6124(float f, float f2, float f3, float f4, float f5) {
        this.f7279 = f2;
        if (f == 0.0f) {
            f = 1.0E-4f;
        }
        float f6 = f / f3;
        float f7 = (f6 * f) / 2.0f;
        if (f < 0.0f) {
            float sqrt = (float) Math.sqrt((f2 - ((((-f) / f3) * f) / 2.0f)) * f3);
            if (sqrt < f4) {
                this.f7280 = 2;
                this.f7284 = f;
                this.f7283 = sqrt;
                this.f7285 = 0.0f;
                float f8 = (sqrt - f) / f3;
                this.f7278 = f8;
                this.f7276 = sqrt / f3;
                this.f7281 = ((f + sqrt) * f8) / 2.0f;
                this.f7282 = f2;
                this.f7279 = f2;
            }
        } else {
            if (f7 >= f2) {
                this.f7280 = 1;
                this.f7284 = f;
                this.f7283 = 0.0f;
                this.f7281 = f2;
                this.f7278 = (2.0f * f2) / f;
                return;
            }
            float f9 = f2 - f7;
            float f10 = f9 / f;
            if (f10 + f6 < f5) {
                this.f7280 = 2;
                this.f7284 = f;
                this.f7283 = f;
                this.f7285 = 0.0f;
                this.f7281 = f9;
                this.f7282 = f2;
                this.f7278 = f10;
                this.f7276 = f6;
                return;
            }
            float sqrt2 = (float) Math.sqrt(((f * f) / 2.0f) + (f3 * f2));
            float f11 = (sqrt2 - f) / f3;
            this.f7278 = f11;
            float f12 = sqrt2 / f3;
            this.f7276 = f12;
            if (sqrt2 < f4) {
                this.f7280 = 2;
                this.f7284 = f;
                this.f7283 = sqrt2;
                this.f7285 = 0.0f;
                this.f7278 = f11;
                this.f7276 = f12;
                this.f7281 = ((f + sqrt2) * f11) / 2.0f;
                this.f7282 = f2;
                return;
            }
        }
        this.f7280 = 3;
        this.f7284 = f;
        this.f7283 = f4;
        this.f7285 = f4;
        float f13 = (f4 - f) / f3;
        this.f7278 = f13;
        float f14 = f4 / f3;
        this.f7277 = f14;
        float f15 = ((f + f4) * f13) / 2.0f;
        float f16 = (f14 * f4) / 2.0f;
        this.f7276 = ((f2 - f15) - f16) / f4;
        this.f7281 = f15;
        this.f7282 = f2 - f16;
        this.f7279 = f2;
    }

    @Override // i.gi2
    /* renamed from: ۦۖۨ */
    public final float mo5637() {
        boolean z = this.f7274;
        float m6125 = m6125(this.f7273);
        return z ? -m6125 : m6125;
    }

    @Override // i.gi2
    /* renamed from: ۦۖ۫ */
    public final boolean mo5638() {
        return mo5637() < 1.0E-5f && Math.abs(this.f7279 - this.f7272) < 1.0E-5f;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float m6125(float f) {
        float f2;
        float f3;
        float f4 = this.f7278;
        if (f > f4) {
            int i2 = this.f7280;
            if (i2 != 1) {
                f -= f4;
                f4 = this.f7276;
                if (f < f4) {
                    f2 = this.f7283;
                    f3 = this.f7285;
                } else if (i2 != 2) {
                    float f5 = f - f4;
                    float f6 = this.f7277;
                    if (f5 < f6) {
                        float f7 = this.f7285;
                        return f7 - ((f5 * f7) / f6);
                    }
                }
            }
            return 0.0f;
        }
        f2 = this.f7284;
        f3 = this.f7283;
        return (((f3 - f2) * f) / f4) + f2;
    }
}
