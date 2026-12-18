package i;

import android.graphics.Color;
import com.google.android.flexbox.FlexItem;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class os {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final ThreadLocal f10867 = new ThreadLocal();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static double m7746(int i2) {
        ThreadLocal threadLocal = f10867;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        if (dArr.length != 3) {
            jk.m6316("outXyz must have a length of 3.");
            return 0.0d;
        }
        double d = red / 255.0d;
        double pow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = green / 255.0d;
        double pow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = blue / 255.0d;
        double pow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
        double d4 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
        dArr[1] = d4;
        dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
        return d4 / 100.0d;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static int m7747(float f, int i2, int i3) {
        int i4 = 255;
        if (Color.alpha(i3) != 255) {
            ab2.m3406(Integer.toHexString(i3), "background can not be translucent: #");
            return 0;
        }
        double d = f;
        if (m7748(m7749(i2, 255), i3) < d) {
            return -1;
        }
        int i5 = 0;
        for (int i6 = 0; i6 <= 10 && i4 - i5 > 1; i6++) {
            int i7 = (i5 + i4) / 2;
            if (m7748(m7749(i2, i7), i3) < d) {
                i5 = i7;
            } else {
                i4 = i7;
            }
        }
        return i4;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static double m7748(int i2, int i3) {
        if (Color.alpha(i3) != 255) {
            ab2.m3406(Integer.toHexString(i3), "background can not be translucent: #");
            return 0.0d;
        }
        if (Color.alpha(i2) < 255) {
            i2 = m7750(i2, i3);
        }
        double m7746 = m7746(i2) + 0.05d;
        double m77462 = m7746(i3) + 0.05d;
        return Math.max(m7746, m77462) / Math.min(m7746, m77462);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static int m7749(int i2, int i3) {
        if (i3 >= 0 && i3 <= 255) {
            return (i2 & FlexItem.MAX_SIZE) | (i3 << 24);
        }
        jk.m6316("alpha must be between 0 and 255.");
        return 0;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m7750(int i2, int i3) {
        int alpha = Color.alpha(i3);
        int alpha2 = Color.alpha(i2);
        int i4 = 255 - (((255 - alpha2) * (255 - alpha)) / 255);
        return Color.argb(i4, m7751(Color.red(i2), alpha2, Color.red(i3), alpha, i4), m7751(Color.green(i2), alpha2, Color.green(i3), alpha, i4), m7751(Color.blue(i2), alpha2, Color.blue(i3), alpha, i4));
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static int m7751(int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        return (((255 - i3) * (i4 * i5)) + ((i2 * 255) * i3)) / (i6 * 255);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m7752(double d, double d2, double d3) {
        double d4 = (((-0.4986d) * d3) + (((-1.5372d) * d2) + (3.2406d * d))) / 100.0d;
        double d5 = ((0.0415d * d3) + ((1.8758d * d2) + ((-0.9689d) * d))) / 100.0d;
        double d6 = ((1.057d * d3) + (((-0.204d) * d2) + (0.0557d * d))) / 100.0d;
        double pow = d4 > 0.0031308d ? (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d : d4 * 12.92d;
        double pow2 = d5 > 0.0031308d ? (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d : d5 * 12.92d;
        double pow3 = d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d;
        int round = (int) Math.round(pow * 255.0d);
        int min = round < 0 ? 0 : Math.min(round, 255);
        int round2 = (int) Math.round(pow2 * 255.0d);
        int min2 = round2 < 0 ? 0 : Math.min(round2, 255);
        int round3 = (int) Math.round(pow3 * 255.0d);
        return Color.rgb(min, min2, round3 >= 0 ? Math.min(round3, 255) : 0);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m7753(int i2, int i3, int i4, float[] fArr) {
        float f;
        float abs;
        float f2 = i2 / 255.0f;
        float f3 = i3 / 255.0f;
        float f4 = i4 / 255.0f;
        float max = Math.max(f2, Math.max(f3, f4));
        float min = Math.min(f2, Math.min(f3, f4));
        float f5 = max - min;
        float f6 = (max + min) / 2.0f;
        if (max == min) {
            f = 0.0f;
            abs = 0.0f;
        } else {
            f = max == f2 ? ((f3 - f4) / f5) % 6.0f : max == f3 ? ((f4 - f2) / f5) + 2.0f : 4.0f + ((f2 - f3) / f5);
            abs = f5 / (1.0f - Math.abs((2.0f * f6) - 1.0f));
        }
        float f7 = (f * 60.0f) % 360.0f;
        if (f7 < 0.0f) {
            f7 += 360.0f;
        }
        fArr[0] = f7 < 0.0f ? 0.0f : Math.min(f7, 360.0f);
        fArr[1] = abs < 0.0f ? 0.0f : Math.min(abs, 1.0f);
        fArr[2] = f6 >= 0.0f ? Math.min(f6, 1.0f) : 0.0f;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static int m7754(int i2, int i3, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i3) * f) + (Color.alpha(i2) * f2)), (int) ((Color.red(i3) * f) + (Color.red(i2) * f2)), (int) ((Color.green(i3) * f) + (Color.green(i2) * f2)), (int) ((Color.blue(i3) * f) + (Color.blue(i2) * f2)));
    }
}
