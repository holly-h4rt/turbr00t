package i;

import android.view.animation.Interpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class l31 implements Interpolator {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f8786;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        if (this.f8786 == 0) {
            return f * f * f * f * f;
        }
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }
}
