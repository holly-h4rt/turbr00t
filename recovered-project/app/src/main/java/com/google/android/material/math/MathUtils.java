package com.google.android.material.math;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class MathUtils {
    public static final float DEFAULT_EPSILON = 1.0E-4f;

    private MathUtils() {
    }

    public static boolean areAllElementsEqual(float[] fArr) {
        int length = fArr.length;
        if (length <= 1) {
            return true;
        }
        float f = fArr[0];
        for (int i2 = 1; i2 < length; i2++) {
            if (fArr[i2] != f) {
                return false;
            }
        }
        return true;
    }

    public static float dist(float f, float f2, float f3, float f4) {
        return (float) Math.hypot(f3 - f, f4 - f2);
    }

    public static float distanceToFurthestCorner(float f, float f2, float f3, float f4, float f5, float f6) {
        return max(dist(f, f2, f3, f4), dist(f, f2, f5, f4), dist(f, f2, f5, f6), dist(f, f2, f3, f6));
    }

    public static float floorMod(float f, int i2) {
        float f2 = i2;
        int i3 = (int) (f / f2);
        if (Math.signum(f) * f2 < 0.0f && i3 * i2 != f) {
            i3--;
        }
        return f - (i3 * i2);
    }

    public static int floorMod(int i2, int i3) {
        int i4 = i2 / i3;
        if ((i2 ^ i3) < 0 && i4 * i3 != i2) {
            i4--;
        }
        return i2 - (i4 * i3);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, boolean] */
    public static boolean geq(float f, float f2, float f3) {
        return (~((f + f3) > f2 ? 1 : ((f + f3) == f2 ? 0 : -1))) >>> 31;
    }

    public static float lerp(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    private static float max(float f, float f2, float f3, float f4) {
        return (f <= f2 || f <= f3 || f <= f4) ? (f2 <= f3 || f2 <= f4) ? f3 > f4 ? f3 : f4 : f2 : f;
    }
}
