package i;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ah implements Interpolator {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final PathInterpolator f2719 = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return f2719.getInterpolation(f);
    }
}
