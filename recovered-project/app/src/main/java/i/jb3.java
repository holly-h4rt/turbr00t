package i;

import android.view.animation.Interpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jb3 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final long f7683;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f7684;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f7685;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Interpolator f7686;

    public jb3(int i2, Interpolator interpolator, long j) {
        this.f7685 = i2;
        this.f7686 = interpolator;
        this.f7683 = j;
    }

    /* renamed from: ۦۖ۠ */
    public void mo6101(float f) {
        this.f7684 = f;
    }

    /* renamed from: ۦۖۢ */
    public int mo6102() {
        return this.f7685;
    }

    /* renamed from: ۦۖۨ */
    public long mo6103() {
        return this.f7683;
    }

    /* renamed from: ۦۖ۫ */
    public float mo6104() {
        return 1.0f;
    }

    /* renamed from: ۦۖ۬ */
    public float mo6105() {
        float f = this.f7684;
        Interpolator interpolator = this.f7686;
        return interpolator != null ? interpolator.getInterpolation(f) : f;
    }
}
