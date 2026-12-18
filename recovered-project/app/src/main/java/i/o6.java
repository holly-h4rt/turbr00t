package i;

import android.animation.TimeInterpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class o6 implements TimeInterpolator {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f10558;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int[] f10559;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f10560;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        float f2;
        int i2 = (int) ((f * this.f10560) + 0.5f);
        int i3 = this.f10558;
        int[] iArr = this.f10559;
        int i4 = 0;
        while (true) {
            if (i4 < i3) {
                int i5 = iArr[i4];
                if (i2 < i5) {
                    f2 = i2 / this.f10560;
                    break;
                }
                i2 -= i5;
                i4++;
            } else {
                f2 = 0.0f;
                break;
            }
        }
        return (i4 / i3) + f2;
    }
}
