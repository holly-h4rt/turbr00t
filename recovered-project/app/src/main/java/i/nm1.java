package i;

import androidx.constraintlayout.motion.widget.MotionLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nm1 extends km1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ MotionLayout f10303;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float f10306;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float f10305 = 0.0f;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f10304 = 0.0f;

    public nm1(MotionLayout motionLayout) {
        this.f10303 = motionLayout;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f2 = this.f10305;
        float f3 = this.f10306;
        MotionLayout motionLayout = this.f10303;
        if (f2 > 0.0f) {
            float f4 = f2 / f3;
            if (f4 < f) {
                f = f4;
            }
            float f5 = f3 * f;
            motionLayout.f710 = f2 - f5;
            return ((f2 * f) - ((f5 * f) / 2.0f)) + this.f10304;
        }
        float f6 = (-f2) / f3;
        if (f6 < f) {
            f = f6;
        }
        float f7 = f3 * f;
        motionLayout.f710 = f7 + f2;
        return ((f7 * f) / 2.0f) + (f2 * f) + this.f10304;
    }

    @Override // i.km1
    /* renamed from: ۦۖ۫ */
    public final float mo5837() {
        return this.f10303.f710;
    }
}
