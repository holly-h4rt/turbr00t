package i;

import android.view.animation.Interpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class sb1 implements Interpolator {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f13423;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float[] f13424;

    public sb1(float[] fArr) {
        this.f13424 = fArr;
        this.f13423 = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f13424;
        int min = Math.min((int) ((r1 - 1) * f), fArr.length - 2);
        float f2 = this.f13423;
        float f3 = (f - (min * f2)) / f2;
        float f4 = fArr[min];
        return f30.m5282(fArr[min + 1], f4, f3, f4);
    }
}
