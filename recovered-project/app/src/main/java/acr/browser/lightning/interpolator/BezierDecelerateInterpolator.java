package acr.browser.lightning.interpolator;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class BezierDecelerateInterpolator implements Interpolator {
    private static final Interpolator PATH_INTERPOLATOR = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return PATH_INTERPOLATOR.getInterpolation(f);
    }
}
