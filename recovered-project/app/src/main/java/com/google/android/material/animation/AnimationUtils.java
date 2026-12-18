package com.google.android.material.animation;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import i.f30;
import i.ni0;
import i.oi0;
import i.sb1;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class AnimationUtils {
    public static final TimeInterpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    public static final TimeInterpolator FAST_OUT_SLOW_IN_INTERPOLATOR = new oi0();
    public static final TimeInterpolator FAST_OUT_LINEAR_IN_INTERPOLATOR = new ni0();
    public static final TimeInterpolator LINEAR_OUT_SLOW_IN_INTERPOLATOR = new sb1(ni0.f10265);
    public static final TimeInterpolator DECELERATE_INTERPOLATOR = new DecelerateInterpolator();

    public static float lerp(float f, float f2, float f3) {
        return f30.m5282(f2, f, f3, f);
    }

    public static float lerp(float f, float f2, float f3, float f4, float f5) {
        return f5 > f3 ? f5 >= f4 ? f2 : lerp(f, f2, (f5 - f3) / (f4 - f3)) : f;
    }

    public static int lerp(int i2, int i3, float f) {
        return Math.round(f * (i3 - i2)) + i2;
    }
}
