package i;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.widget.ImageView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class d11 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float[] f3969 = new float[20];

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ColorMatrix f3968 = new ColorMatrix();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final ColorMatrix f3970 = new ColorMatrix();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public float f3966 = 1.0f;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public float f3964 = 1.0f;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public float f3965 = 1.0f;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f3967 = 1.0f;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m4170(ImageView imageView) {
        boolean z;
        float f;
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        float f2;
        float log;
        float f3;
        ColorMatrix colorMatrix = this.f3968;
        colorMatrix.reset();
        float f4 = this.f3964;
        float[] fArr = this.f3969;
        boolean z2 = true;
        if (f4 != 1.0f) {
            float f5 = 1.0f - f4;
            float f6 = 0.2999f * f5;
            float f7 = 0.587f * f5;
            float f8 = f5 * 0.114f;
            fArr[0] = f6 + f4;
            fArr[1] = f7;
            fArr[2] = f8;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = f6;
            fArr[6] = f7 + f4;
            fArr[7] = f8;
            fArr[8] = 0.0f;
            fArr[9] = 0.0f;
            fArr[10] = f6;
            fArr[11] = f7;
            fArr[12] = f8 + f4;
            fArr[13] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix.set(fArr);
            z = true;
        } else {
            z = false;
        }
        float f9 = this.f3965;
        ColorMatrix colorMatrix2 = this.f3970;
        if (f9 != 1.0f) {
            colorMatrix2.setScale(f9, f9, f9, 1.0f);
            colorMatrix.postConcat(colorMatrix2);
            z = true;
        }
        float f10 = this.f3967;
        if (f10 != 1.0f) {
            if (f10 <= 0.0f) {
                f10 = 0.01f;
            }
            float f11 = (5000.0f / f10) / 100.0f;
            f = 1.0f;
            if (f11 > 66.0f) {
                f2 = 66.0f;
                c = '\r';
                c2 = '\f';
                double d = f11 - 60.0f;
                c3 = 11;
                c4 = '\n';
                f3 = ((float) Math.pow(d, -0.13320475816726685d)) * 329.69873f;
                c5 = '\t';
                c6 = '\b';
                log = ((float) Math.pow(d, 0.07551485300064087d)) * 288.12216f;
            } else {
                f2 = 66.0f;
                c = '\r';
                c2 = '\f';
                c3 = 11;
                c4 = '\n';
                c5 = '\t';
                c6 = '\b';
                log = (((float) Math.log(f11)) * 99.4708f) - 161.11957f;
                f3 = 255.0f;
            }
            float log2 = f11 < f2 ? f11 > 19.0f ? (((float) Math.log(f11 - 10.0f)) * 138.51773f) - 305.0448f : 0.0f : 255.0f;
            float min = Math.min(255.0f, Math.max(f3, 0.0f));
            float min2 = Math.min(255.0f, Math.max(log, 0.0f));
            float min3 = Math.min(255.0f, Math.max(log2, 0.0f)) / 205.93042f;
            fArr[0] = min / 255.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = min2 / 228.01251f;
            fArr[7] = 0.0f;
            fArr[c6] = 0.0f;
            fArr[c5] = 0.0f;
            fArr[c4] = 0.0f;
            fArr[c3] = 0.0f;
            fArr[c2] = min3;
            fArr[c] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = 1.0f;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
            z = true;
        } else {
            f = 1.0f;
            c = '\r';
            c2 = '\f';
            c3 = 11;
            c4 = '\n';
            c5 = '\t';
            c6 = '\b';
        }
        float f12 = this.f3966;
        if (f12 != f) {
            fArr[0] = f12;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = f12;
            fArr[7] = 0.0f;
            fArr[c6] = 0.0f;
            fArr[c5] = 0.0f;
            fArr[c4] = 0.0f;
            fArr[c3] = 0.0f;
            fArr[c2] = f12;
            fArr[c] = 0.0f;
            fArr[14] = 0.0f;
            fArr[15] = 0.0f;
            fArr[16] = 0.0f;
            fArr[17] = 0.0f;
            fArr[18] = f;
            fArr[19] = 0.0f;
            colorMatrix2.set(fArr);
            colorMatrix.postConcat(colorMatrix2);
        } else {
            z2 = z;
        }
        if (z2) {
            imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        } else {
            imageView.clearColorFilter();
        }
    }
}
